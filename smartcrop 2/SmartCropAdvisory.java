import pandas as pd

# Load dataset
data = pd.read_csv("crop_dataset_100.csv")

print("=== Smart Crop Advisory System ===")

soil = input("Enter Soil Type (loamy/clay/sandy/black): ").lower()
season = input("Enter Season (kharif/rabi/summer): ").lower()
water = input("Enter Water Availability (low/medium/high): ").lower()

result = data[
    (data["soil"] == soil) &
    (data["season"] == season) &
    (data["water"] == water)
]

if not result.empty:
    print("\nRecommended Crops:")
    for crop in result["crop"].unique():
        print("-", crop)
else:
    print("\nNo crop found for given conditions.")