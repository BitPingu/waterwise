from fastapi import FastAPI, HTTPException, APIRouter, Query
from fastapi.middleware.cors import CORSMiddleware
from datetime import datetime
import re
import requests
import urllib.parse

API_URL = 'http://backend:8080/api/waterwise/'

class DatabaseHandler:
    @staticmethod
    def add_inland_water_quality_to_database(data):
        try:
            for n in data:
                print("adding")
                response = requests.post(API_URL + "add/inland-water-quality", json=n)
                # Check response status
                if response.status_code != 200:
                    return {"error": "Error adding notes to database"}
            return True
        except Exception as e:
            return {"error": str(e)}
    
    @staticmethod
    def add_lake_coordinates_to_database(data):
        try:
            print(f"adding {data}")
            response = requests.post(API_URL + "add/coords", json=data)
            # Check response status
            if response.status_code != 200:
                return {"error": "Error adding coords to database"}
            return True
        except Exception as e:
            return {"error": str(e)}

# Fetches raw data from the socs server
class DataFetcher:
    @staticmethod
    def get_water_quality_data():
        try:
            response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/Lake_Drinking_Water_Quality",
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
            
            return response.json()
        except Exception as e:
            return {"error": str(e)}
    
    @staticmethod
    def get_inland_water_quality_data():
        try:
            response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/Inland_Lake_Drinking_Water_Quality",
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
            
            return response.json()
        except Exception as e:
            return {"error": str(e)}
    
    @staticmethod
    def get_industrial_sewage_data():
        try:
            response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/Industrial_Sewage_By_Site",
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
            
            return response.json()
        except Exception as e:
            return {"error": str(e)}
    
    @staticmethod
    def get_municipal_sewage_data():
        try:
            response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/Municipal_Sewage_By_Site",
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
            
            return response.json()
        except Exception as e:
            return {"error": str(e)}
    
    @staticmethod
    def get_industrial_wastewater_data():
        try:
            response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/Industrial_Wastewater_By_Facility",
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
            
            return response.json()
        except Exception as e:
            return {"error": str(e)}
        
    @staticmethod
    def get_lake_coordinates(lake):
        try:
            response = requests.get(f"https://geocode.maps.co/search?q={urllib.parse.quote(DataParser.parse_lake_name(lake))}&api_key=66abd1c7a119c750665978pkae1e334")
            print(response.json())
            return response.json()
        except Exception as e:
            return {"error": str(e)}

# Parses raw data into expected data struct
class DataParser:
    @staticmethod
    def parse_lake_name(lake):
        # Removes parenthesis and content within
        return lake.split('(')[0].strip()
    
    @staticmethod
    def parse_water_quality_data(data):
        clean_data = []
        for i in data:
            clean_note = {
                'id': i['id'],
                'lake': i['LAKE'],
                'facility': i['FACILITY_NAME'],
                'station': i['STATION'],
                'dateSampled': i['DATE_YYYYMMDD'],
                'analyticMethod': i['ANALYTIC_METHOD'],
                'testCode': i['TEST_CODE'],
                'parameter': i['PARAMETER'],
                'result': i['VALUE'],
                'unit': i['UNIT'],
                'qualifier': i['VALUE_QUALIFIER'],
                'description': i['VALQUAL_DESCRIPTION'],
            }
            clean_data.append(clean_note)
        
        return clean_data

    @staticmethod
    def parse_inland_water_quality_data(data):
        clean_data = []
        for i in data:
            clean_sample = {
                'id': i['id'],
                'lake': i['LAKE'],
                'stationCode': i['STN'],
                'station': i['STATION'],
                'sampleDate': datetime.strptime(i['SDATE'], '%d-%b-%y').strftime('%Y-%m-%d'),
                'granAlkalinity': i['Gran Alkalinity (mg/L)'],
                'ca': i['Ca (mg/L)'],
                'cl': i['Cl (mg/L)'],
                'specificConductance': i['Specific conductance (mcS/cm at 25C)'],
                'dic': i['DIC (mg/L)'],
                'doc': i['DOC (mg/L)'],
                'fe': i['Fe (mcg/L)'],
                'potassium': i['K (mg/L)'],
                'mg': i['Mg (mg/L)'],
                'na': i['Na (mg/L)'],
                'nh4Nh3': i['NH4/NH3 (mcg/L)'],
                'no3No2': i['NO3/NO2 (mcg/L)'],
                'tkn': i['TKN (mcg/L)'],
                'tn': i['TN (mcg/L)'],
                'ph': i['pH'],
                'tp': i['TP (mcg/L)'],
                'sio3': i['SiO3 (mg/L)'],
                'so4': i['SO4 (mg/L)'],
            }
            clean_data.append(clean_sample)
        
        return clean_data
    
    @staticmethod
    def parse_lake_coordinates(data, lake):
        clean_data = {}
        if (len(data) > 0):
            clean_data = {
                'lake': lake,
                'latitude': data[0]['lat'],
                'longitude': data[0]['lon']
            }
        
        return clean_data

class WaterQualityService:
    def __init__(self):
        self.router = APIRouter()
        self.router.add_api_route("/fetch-inland-water-quality", self.fetch_inland_water_quality_data, methods=["POST"])

    # fetches and parses the inland water quality data
    def fetch_inland_water_quality_data(self):
        print('fetching data...')
        raw_data = DataFetcher.get_inland_water_quality_data()
        if "error" in raw_data:
            print("failure with raw data")
            raise HTTPException(status_code=500, detail=raw_data["error"])
        
        parsed_data = (DataParser.parse_inland_water_quality_data(raw_data))
        result = DatabaseHandler.add_inland_water_quality_to_database(parsed_data)

        lake_names = []
        for i in parsed_data:
            if i['lake'] not in lake_names:
                lake_names.append(i['lake'])

        self.fetch_lake_coordinates_data(lake_names)
        
        if result is True:
            print("success!")
            return {"message": "Inland water quality successfully fetched and added to the database."}
        else:
            print("failure")
            raise HTTPException(status_code=500, detail=result["error"])
    
    def fetch_lake_coordinates_data(self, lakes):
        print('fetching coords...')
        for lake in lakes:
            raw_data = DataFetcher.get_lake_coordinates(lake)
            if "error" in raw_data:
                print("failure with raw data")
                raise HTTPException(status_code=500, detail=raw_data["error"])
            
            parsed_data = (DataParser.parse_lake_coordinates(raw_data, lake))
            result = DatabaseHandler.add_lake_coordinates_to_database(parsed_data)
            
            if result is not True:
                print("failure")
                raise HTTPException(status_code=500, detail=result["error"])
        
        print("success!")
        return {"message": "Lake coords successfully fetched and added to the database."}

app = FastAPI()

# Allow requests from the frontend
app.add_middleware(
    CORSMiddleware,
        allow_origins=[
        "http://localhost:3000",
        "localhost:3000"
    ], 
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"]
)

waterQualityService = WaterQualityService()
app.include_router(waterQualityService.router)

if __name__ == "__main__":
    waterQualityService.fetch_inland_water_quality_data()