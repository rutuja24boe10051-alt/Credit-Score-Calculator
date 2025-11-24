public class ScoreCalculator {
    
    public double calculateCreditScore(userInput userInput) {
        // Alternative: Calculate total EMI manually
        double totalEMI = 0;
        loanInput loanInput = userInput.getloanInput();
        
        if (loanInput != null && loanInput.getEmiAmounts() != null) {
            for (double emi : loanInput.getEmiAmounts()) {
                totalEMI += emi;
            }
        }
        
        double monthlySalary = userInput.getMonthlySalary();
        double bankBalance = userInput.getBankBalance();
      
        double emiRatio = (totalEMI / monthlySalary) * 100;
       
        double score = 5.0; 
        
        if (bankBalance > 20000 && totalEMI < (bankBalance * 0.5)) {
            score += 3; 
        }
        
        if (emiRatio <= 30) {
            score += 2; 
        } else if (emiRatio <= 50) {
            score += 1;
        } else {
            score -= 1; 
        }
      
        return Math.max(1, Math.min(10, score));
    }
    
    public String getRating(double score) {
        if (score >= 8) return "EXCELLENT";
        else if (score >= 6) return "GOOD";
        else if (score >= 4) return "FAIR";
        else return "POOR";
    }
}