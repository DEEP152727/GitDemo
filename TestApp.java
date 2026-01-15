class Account {
    // data security
    private  double balance;

    // method :: public
    public void setBalance(double balance) {
        // perform authentication
        boolean result =  validate("Deepak", "Deep123");

        // depositing the money
        if(result == true) {
            this.balance = this.balance + balance ;
            System.out.println("Credited to account");
        } 
        else {
            // Error
            System.out.println("Invalid username OR password....");
        }
    }
    
    // method :: public 
    public double getBalance(double balance) {
        // perform authentication
        boolean result = validate("Deepak","Deep123");

        // withdrawing the money
        if (result == true) {
            this.balance = this.balance - balance;
            return balance;
        }
        else {
            // Error
            System.out.println("Invalid password/username....");
            return 0.0;
        }
    }

    // method : private
    private boolean validate(String userName, String password) {
        // logic for authentication
        return userName.equalsIgnoreCase("Deepak") && password.equals("Deep123");
    }
}




class TestApp {
    public static void main(String [] args) {
        Account acc  = new Account();
        // set balance
        acc.setBalance(1000);
        // withdraw money
        double balance = acc.getBalance(500);
        System.out.println("Withdrawing :" + balance + "Rupee");
    }
}