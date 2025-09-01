public class AccountTest {

    public class Bond{
        public String name;
        public double balance, rate;
        public int term, monthsRemaining;
        
        public void setTerAndRate(int t){
            if (t>=0 && t<12){
                rate = 0.005;
            } else if (t>=12 && t<24) {
                rate = 0.010;
            } else if (t>=24 && t<36) {
                rate = 0.015;
            } else if (t>=36 && t<48) {
                rate = 0.020;
            } else if (t>=48 && t<80) {
                rate = 0.025;
            }else{
                System.out.println("Invalid Term");
                t = 0;
            }
            term = t;
            monthsRemaining = t;
        }

        public void earnInterest(){
            if (monthsRemaining > 0) {
                balance += balance * rate / 12;
                monthsRemaining--;
                System.out.println("Balance: $" + balance);
                System.out.println("Rate: " + rate);
                System.out.println("Month Remaining: " + monthsRemaining);
            }
            else{
                System.out.println("Bond Matured");
            }
        }
    }
        
    public static void main(String[] args) {
        SavingsAccount account1 = new SavingsAccount();
        account1.name = "Atha";
        account1.balance = 1000;
        account1.interestRate += account1.calcInterest();

        SavingsAccount account2 = new SavingsAccount();
        account2.name = "Mapeng";
        account2.balance = 90100;
        account2.interestRate += account2.calcInterest();

        SavingsAccount account3 = new SavingsAccount();
        account3.name = "Hutaoo";
        account3.balance = 10000000;
        account3.interestRate += account3.calcInterest();

        account1.displayCustomer();
        account2.displayCustomer();
        account3.displayCustomer();
    }
}
