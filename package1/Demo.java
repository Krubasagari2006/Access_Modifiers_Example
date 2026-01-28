package package1;

public class Demo {

    // default access
    String defaultMsg = "DEFAULT: same package only";

    // public access
    public String publicMsg = "PUBLIC: accessible everywhere";

    // private access
    private final String privateMsg = "PRIVATE: same class only";

    // protected access
    protected String protectedMsg = "PROTECTED: accessible in subclass";

    // method to access private variable
    public String getPrivateMsg() {
        return privateMsg;
    }

    // method to show all inside same class
    public void showInsideClass() {
        System.out.println("Inside Demo class:");
        System.out.println(defaultMsg);
        System.out.println(publicMsg);
        System.out.println(protectedMsg);
        System.out.println(privateMsg);
    }
}
