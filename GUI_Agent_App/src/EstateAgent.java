
public class EstateAgent implements IEstateAgent {

    @Override
    public double CalculateCommission(String propertyPrice, String agentCommission) {
        try{
           // Convert Strings to doubles for calculation
            double price = Double.parseDouble(propertyPrice);
            double commissionRate = Double.parseDouble(agentCommission);

            // Calculate commission: price * (commissionRate / 100)
            double commission = price * (commissionRate / 100);
            return commission;
            
        } catch (NumberFormatException e) {
            // If user enters invalid numbers
            return 0;
        }
    }

    @Override
    public boolean ValidateData(Data dataToValidate) {
        // Check for empty fields
        if (dataToValidate.getAgentLocation() == null || dataToValidate.getAgentLocation().trim().isEmpty()) {
            return false;
        }
        if (dataToValidate.getPropertyPrice() == null || dataToValidate.getPropertyPrice().trim().isEmpty()) {
            return false;
        }
        if (dataToValidate.getAgentCommission() == null || dataToValidate.getAgentCommission().trim().isEmpty()) {
            return false;
        }
        
        // Validate that property price and commission are valid numbers
        try {
            double price = Double.parseDouble(dataToValidate.getPropertyPrice());
            double commission = Double.parseDouble(dataToValidate.getAgentCommission());
            
            // Validate positive values
            if (price <= 0 || commission <= 0) {
                return false;
            }
        } catch (NumberFormatException e) {
            return false;
        }
        
        return true;
    }
}