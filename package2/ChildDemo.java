package package2;

import package1.Demo;

public class ChildDemo extends Demo {

    public void showFromSubclass() {
        System.out.println("\nInside ChildDemo (subclass in different package and extended from Demo):");

        System.out.println(publicMsg);       
        System.out.println(protectedMsg);    
        // System.out.println(defaultMsg);  
        // System.out.println(privateMsg);  

    }
}
