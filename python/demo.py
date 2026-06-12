import requests
import json

# root of api, does nothing
response = requests.get("https://cis-data-service.socs.uoguelph.ca/", headers={"Apikey": "wmj5HkDGPjSKjubVH4pJ8CGYWD9FBTPywQuv1WRCbZFNz0joJB6AFg"})
print("GET https://cis-data-service.socs.uoguelph.ca/")
print(response.json())
print("")

# Get the list of available tables.  Will be more useful later on in the
# semester
response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/", headers={"Apikey": "wmj5HkDGPjSKjubVH4pJ8CGYWD9FBTPywQuv1WRCbZFNz0joJB6AFg"})
print("GET https://cis-data-service.socs.uoguelph.ca/data/")
print(response.json())
print("")

# Get data from a specific table.  This is all you need for Sprint 3
response = requests.get("https://cis-data-service.socs.uoguelph.ca/data/todolist", headers={"Apikey": "wmj5HkDGPjSKjubVH4pJ8CGYWD9FBTPywQuv1WRCbZFNz0joJB6AFg"})
# Only show 5 results for simplicity
print("GET https://cis-data-service.socs.uoguelph.ca/data/todolist (Top 5 results ONLY)")
print(response.json()[0:5])
print("")

