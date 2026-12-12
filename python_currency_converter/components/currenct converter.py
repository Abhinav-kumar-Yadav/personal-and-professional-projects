import requests
import os
from dotenv import load_dotenv

load_dotenv()

def convert_currency():
    api_key = os.getenv("API_KEY") # 🔑 Replace with your actual ExchangeRate-API key

    from_currency = input("Enter source currency code (e.g., INR, USD, EUR): ").upper()
    to_currency = input("Enter target currency code (e.g., USD, INR, GBP): ").upper()
    amount = float(input(f"Enter amount in {from_currency}: "))

    url = f"https://v6.exchangerate-api.com/v6/{api_key}/pair/{from_currency}/{to_currency}/{amount}"
    
    try:
        response = requests.get(url)
        data = response.json()

        if data['result'] == 'success':
            converted = data['conversion_result']
            print(f"\n✅ {amount} {from_currency} = {converted:.2f} {to_currency}")
        else:
            print("❌ Error: Invalid currency code or API issue.")
    except Exception as e:
        print(f"❌ Error: {e}")

# Run the function
if __name__ == "__main__":
    convert_currency()
