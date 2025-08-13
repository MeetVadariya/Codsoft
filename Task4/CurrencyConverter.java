import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class CurrencyConverter {

    
    private static final Map<String, Double> exchangeRates = new HashMap<>();

    
    static {
        
        exchangeRates.put("USD_TO_INR", 83.50); // US Dollar to Indian Rupee
        exchangeRates.put("USD_TO_EUR", 0.92);  // US Dollar to Euro
        exchangeRates.put("USD_TO_GBP", 0.79);  // US Dollar to British Pound
        exchangeRates.put("USD_TO_JPY", 157.50); // US Dollar to Japanese Yen
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Currency Converter (Offline Mode) ---");
        System.out.println("⚠️ Note: Exchange rates are fixed and not real-time.");
        System.out.println("Supported currencies: USD, INR, EUR, GBP, JPY");

        try {
          
            System.out.print("\nEnter the base currency (e.g., USD): ");
            String baseCurrency = scanner.nextLine().toUpperCase();

            System.out.print("Enter the target currency (e.g., INR): ");
            String targetCurrency = scanner.nextLine().toUpperCase();

            System.out.print("Enter the amount to convert: ");
            double amount = scanner.nextDouble();
            
        
            double convertedAmount = convertCurrency(baseCurrency, targetCurrency, amount);
            
           
            System.out.println("\n--- Conversion Result ---");
            System.out.printf("✅ %.2f %s = %.2f %s\n", amount, baseCurrency, convertedAmount, targetCurrency);

        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ An error occurred. Please enter valid inputs.");
        } finally {
            scanner.close();
        }
    }

    public static double convertCurrency(String base, String target, double amount) {
        if (base.equals(target)) {
            return amount;
        }

        double amountInUSD;
        if (base.equals("USD")) {
            amountInUSD = amount;
        } else {
            String rateKey = "USD_TO_" + base;
            if (!exchangeRates.containsKey(rateKey)) {
                throw new IllegalArgumentException("Conversion for base currency '" + base + "' is not supported.");
            }
            amountInUSD = amount / exchangeRates.get(rateKey);
        }

    
        double result;
        if (target.equals("USD")) {
            result = amountInUSD;
        } else {
            String rateKey = "USD_TO_" + target;
            if (!exchangeRates.containsKey(rateKey)) {
                throw new IllegalArgumentException("Conversion for target currency '" + target + "' is not supported.");
            }
            result = amountInUSD * exchangeRates.get(rateKey);
        }
        
        return result;
    }
}











