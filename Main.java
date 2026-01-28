import package1.Demo;
import package2.ChildDemo;

public class Main {

    public static void main(String[] args) {

        Demo demo = new Demo();

        demo.showInsideClass();//accessing with same class

        System.out.println("\nFrom Main (non-subclass, different package):");
        System.out.println(demo.publicMsg);        
        // System.out.println(demo.protectedMsg);  
        // System.out.println(demo.defaultMsg);    
        // System.out.println(demo.privateMsg);    

        
        ChildDemo child = new ChildDemo();
        child.showFromSubclass();
    }
}
