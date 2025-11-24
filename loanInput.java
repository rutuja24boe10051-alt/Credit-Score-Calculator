import java.util.Scanner;

public class loanInput {
    private String[] loanTypes;
    private double[] loanAmounts;
    private double[] EmiAmounts;
    private int loanCount;

    
    public void collectLoanInput() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("How many loans do you have? ");
            if (scanner.hasNextInt()) {
                this.loanCount = scanner.nextInt();
                scanner.nextLine(); 
                if (this.loanCount >= 0) {
                    break;
                } else {
                    System.out.println("Please enter a positive number.");
                }
            } else {
                System.out.println("Invalid input! Please enter a whole number (e.g., 0, 1, 2, 3).");
                scanner.nextLine(); 
            }
        }

        if (this.loanCount == 0) {
            System.out.println("No loans detected.");
            this.loanTypes = new String[0];
            this.loanAmounts = new double[0];
            this.EmiAmounts = new double[0];
        }
    
        this.loanTypes = new String[loanCount];
        this.loanAmounts = new double[loanCount];
        this.EmiAmounts = new double[loanCount];

        for (int i = 0; i < loanCount; i++) {
            System.out.print("Enter loan type " + (i + 1) + " (e.g., Car, Home): ");
            this.loanTypes[i] = scanner.nextLine();

            while (true) {
                System.out.print("Enter total loan amount " + (i + 1) + ": ");
                if (scanner.hasNextDouble()) {
                    this.loanAmounts[i] = scanner.nextDouble();
                    scanner.nextLine(); 
                    break;
                } else {
                    System.out.println("Invalid amount! Please enter a number (e.g., 50000.00).");
                    scanner.nextLine(); 
                }
            }

            while (true) {
                System.out.print("Enter monthly EMI for this loan: ");
                if (scanner.hasNextDouble()) {
                    this.EmiAmounts[i] = scanner.nextDouble();
                    scanner.nextLine(); 
                    break;
                } else {
                    System.out.println("Invalid EMI! Please enter a number (e.g., 5000.00).");
                    scanner.nextLine(); 
                }
            }
        }
        
        scanner.close();
    }

     public double[] getEmiAmounts() {
        return EmiAmounts;
    }

    // ✅ 5. OPTIONAL: TOTAL EMI CALCULATION:
    public double getTotalEMI() {
        double total = 0;
        if (EmiAmounts != null) {
            for (double emi : EmiAmounts) {
                total += emi;
            }
        }
        return total;
    }

    // Other getters...
    public String[] getloanTypes() {
        return loanTypes;
    }

    public double[] getloanAmounts() {
        return loanAmounts;
    }

    public int getloanCount() {
        return loanCount;
    }
}
