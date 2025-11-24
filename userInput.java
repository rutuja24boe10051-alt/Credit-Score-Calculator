import java.util.Scanner;

public class userInput {
    private String name;
    private String accountNumber;
    private double monthlySalary;
    private double bankBalance; // ✅ ADD THIS FIELD DECLARATION
    private loanInput loanInput;

    public void collectInput() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your name: ");
        this.name = scanner.nextLine();

        System.out.print("Enter your Account Number: ");
        this.accountNumber = scanner.nextLine();

        System.out.print("Enter your monthly salary: ");
        this.monthlySalary = scanner.nextDouble();
        scanner.nextLine();
        
        System.out.print("Enter your bank balance: "); 
        this.bankBalance = scanner.nextDouble(); // ✅ Now this works!
        scanner.nextLine();
       
        this.loanInput = new loanInput();
        this.loanInput.collectLoanInput();
        
        scanner.close();
    }

    public String getName() {
        return name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    public loanInput getloanInput() {
        return loanInput;
    }

    public double getBankBalance() { // ✅ This getter now works!
        return bankBalance;
    }
}