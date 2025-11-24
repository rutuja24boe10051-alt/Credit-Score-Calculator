public class CreditScoreCalculator {
    public static void main(String[] args) {
        System.out.println("=== CREDIT SCORE CALCULATOR ===");
        
        // Collect user input
        userInput userInput = new userInput();
        userInput.collectInput();
        
        // Calculate credit score
        ScoreCalculator calculator = new ScoreCalculator();
        double score = calculator.calculateCreditScore(userInput);
        String rating = calculator.getRating(score);
        
        // Comprehensive results display
        System.out.println("\n=== CREDIT SCORE REPORT ===");
        System.out.println("Personal Information:");
        System.out.println("  Name: " + userInput.getName());
        System.out.println("  Account Number: " + userInput.getAccountNumber());
        System.out.println("  Monthly Salary: ₹" + userInput.getMonthlySalary());
        System.out.println("  Bank Balance: ₹" + userInput.getBankBalance());
        
        //Display loan summary
        System.out.println("\nLoan Summary:");
        loanInput loanInput = userInput.getloanInput();
        if (loanInput.getloanCount() > 0) {
            for (int i = 0; i < loanInput.getloanCount(); i++) {
                System.out.println("  " + (i+1) + ". " + loanInput.getloanTypes()[i] + 
                                 " - Amount: ₹" + loanInput.getloanAmounts()[i] + 
                                 ", EMI: ₹" + loanInput.getEmiAmounts()[i]);
            }
            System.out.println("  Total Monthly EMI: ₹" + loanInput.getTotalEMI());
        } else {
            System.out.println("  No active loans");
        }
       
        // Display credit score result
        System.out.println("\n=== CREDIT SCORE RESULT ===");
        System.out.println("Your Credit Score: " + score + "/10");
        System.out.println("Rating: " + rating);
    }

}