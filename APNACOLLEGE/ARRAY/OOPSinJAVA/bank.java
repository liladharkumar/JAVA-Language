class Account{
    public String name;
    protected String email;
    private String password;

    public String getpassword(){
        return this.password;
    }

    public void setpassword(String pass){
        this.password = pass;
    }
}


public class bank {
    public static void main(String[] args) {
        Account account1 = new Account();
        account1.name = "liladhar kumar";
        account1.email = "liladharkumar45465@gmail.com";
        account1.setpassword("asdffd");
        System.out.println(account1.name);
        System.out.println(account1.email);
        System.out.println(account1.getpassword());
    }

    
}
