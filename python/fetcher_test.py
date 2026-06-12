import pytest
from unittest.mock import patch, MagicMock
from fastapi import HTTPException
from fetcher import DatabaseHandler
from fetcher import DataFetcher
from fetcher import DataParser

ID = 1
LAKE = 'Lake A'
FACILITY = 'Facility A'
STATION = 'Station A'
DATE = '2023-01-01'
ANALYTIC_METHOD = 'Method A'
TEST_CODE = 'Code A'
PARAMETER = 'pH'
VALUE = 7.2
UNIT = 'mg/L'
QUALIFIER = 'Qualifier A'
DESCRIPTION = 'Description A'

class TestDatabaseHandler:
    @patch('fetcher.requests.post')
    # set up the mock
    def test_add_inland_water_quality_to_database(self, mock_post):
        mock_post.return_value.status_code = 200
        data = [{'id': ID, 'lake': LAKE, 'parameter': PARAMETER, 'value': VALUE}]

        #call testing method / Act
        result = DatabaseHandler.add_inland_water_quality_to_database(data)

        #Assert

        assert result is True
        mock_post.assert_called_once_with('http://backend:8080/api/waterwise/add/inland-water-quality', json=data[0])
    
    @patch('fetcher.requests.post')
    # set up the mock
    def test_add_lake_coordinates_to_database(self, mock_post):
        mock_post.return_value.status_code = 200
        data = {
            "lake": "Dickie Lake",
            "latitude": "45.147634",
            "longitude": "-79.08774842186921",
        }

        #call testing method / Act
        result = DatabaseHandler.add_lake_coordinates_to_database(data)

        #Assert

        assert result is True
        mock_post.assert_called_once_with('http://backend:8080/api/waterwise/add/coords', json=data)


class TestDataFetcher:

    #check if we sucessfully fetch the data from the API
    @patch('fetcher.requests.get')
    def test_get_water_quality_data(self, mock_get):

        mock_get.return_value.status_code = 200
        mock_get.return_value.json.return_value = [
            {
                'id': ID,
                'LAKE': LAKE,
                'FACILITY_NAME': FACILITY,
                'STATION': STATION,
                'DATE_YYYYMMDD': DATE,
                'ANALYTIC_METHOD': ANALYTIC_METHOD,
                'TEST_CODE': TEST_CODE,
                'PARAMETER': PARAMETER,
                'VALUE': VALUE,
                'UNIT': UNIT,
                'VALUE_QUALIFIER': QUALIFIER,
                'VALQUAL_DESCRIPTION': DESCRIPTION
            }
        ]

        res = DataFetcher.get_water_quality_data()

        #assertion 
        assert res == [
             {
                'id': ID,
                'LAKE': LAKE,
                'FACILITY_NAME': FACILITY,
                'STATION': STATION,
                'DATE_YYYYMMDD': DATE,
                'ANALYTIC_METHOD': ANALYTIC_METHOD,
                'TEST_CODE': TEST_CODE,
                'PARAMETER': PARAMETER,
                'VALUE': VALUE,
                'UNIT': UNIT,
                'VALUE_QUALIFIER': QUALIFIER,
                'VALQUAL_DESCRIPTION': DESCRIPTION
            }
        ]

        mock_get.assert_called_once_with('https://cis-data-service.socs.uoguelph.ca/data/Lake_Drinking_Water_Quality',
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
    
    @patch('fetcher.requests.get')
    def test_get_inland_water_quality_data(self, mock_get):

        mock_get.return_value.status_code = 200

        DataFetcher.get_inland_water_quality_data()

        mock_get.assert_called_once_with('https://cis-data-service.socs.uoguelph.ca/data/Inland_Lake_Drinking_Water_Quality',
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
    
    @patch('fetcher.requests.get')
    def test_get_industrial_sewage_data(self, mock_get):

        mock_get.return_value.status_code = 200

        DataFetcher.get_industrial_sewage_data()

        mock_get.assert_called_once_with('https://cis-data-service.socs.uoguelph.ca/data/Industrial_Sewage_By_Site',
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
    
    @patch('fetcher.requests.get')
    def test_get_municipal_sewage_data(self, mock_get):

        mock_get.return_value.status_code = 200

        DataFetcher.get_municipal_sewage_data()

        mock_get.assert_called_once_with('https://cis-data-service.socs.uoguelph.ca/data/Municipal_Sewage_By_Site',
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})
        
    @patch('fetcher.requests.get')
    def test_get_industrial_wastewater_data(self, mock_get):

        mock_get.return_value.status_code = 200

        DataFetcher.get_industrial_wastewater_data()

        mock_get.assert_called_once_with('https://cis-data-service.socs.uoguelph.ca/data/Industrial_Wastewater_By_Facility',
                            headers={"Apikey": "fktgTZSxVUQ62KW5dQ8RbRSssmfo1fx34rgLCiXhfj0enZHE06FzNg"})

    #check if we sucessfully fetch the data from the API
    @patch('fetcher.requests.get')
    def test_get_lake_coordinates(self, mock_get):
        expected = [
            {
                "place_id": 327284601,
                "lat": "45.189960799999994",
                "lon": "-78.94929606514907",
                "display_name":"Red Chalk Lake, District Municipality of Muskoka, " \
                "Muskoka District, Central Ontario, Ontario, Canada",
            }
        ]
        mock_get.return_value.status_code = 200
        mock_get.return_value.json.return_value = expected

        res = DataFetcher.get_lake_coordinates("Red Chalk Lake (Main Basin)")

        assert res == expected

        mock_get.assert_called_once_with("https://geocode.maps.co/search?q=Red%20Chalk%20Lake&api_key=66abd1c7a119c750665978pkae1e334")
        
class TestDataParser:
    #check the parser data is in the proper format

    def test_parse_water_quality_data(self):
        data = [
            {
                'id': ID,
                'LAKE': LAKE,
                'FACILITY_NAME': FACILITY,
                'STATION': STATION,
                'DATE_YYYYMMDD': DATE,
                'ANALYTIC_METHOD': ANALYTIC_METHOD,
                'TEST_CODE': TEST_CODE,
                'PARAMETER': PARAMETER,
                'VALUE': VALUE,
                'UNIT': UNIT,
                'VALUE_QUALIFIER': QUALIFIER,
                'VALQUAL_DESCRIPTION': DESCRIPTION
            }
        ]

        res = DataParser.parse_water_quality_data(data)

        assert res == [
            {
                'id': ID,
                'lake': LAKE,
                'facility': FACILITY,
                'station': STATION,
                'dateSampled': DATE,
                'analyticMethod': ANALYTIC_METHOD,
                'testCode': TEST_CODE,
                'parameter': PARAMETER,
                'result': VALUE,
                'unit': UNIT,
                'qualifier': QUALIFIER,
                'description': DESCRIPTION
            }
        ]

    def test_parse_lake_name(self):
        lake = "Red Chalk Lake (Main Basin)"
        res = DataParser.parse_lake_name(lake)
        assert res == "Red Chalk Lake"
    
    def test_parse_lake_coordinates(self):
        data = [
            {
                "place_id": 123456789,
                "lat": "36.4509739",
                "lon": "-79.0025112",
                "display_name": "Chub Lake, Elliot Lake, Algoma District, " \
                "Northeastern Ontario, Ontario, Canada",
            }
        ]
        lake = "Chub Lake"
        res = DataParser.parse_lake_coordinates(data, lake)
        assert res == {
            "lake": lake,
            "latitude": "36.4509739",
            "longitude": "-79.0025112",
        }


if __name__ == '__main__':
    pytest.main()
