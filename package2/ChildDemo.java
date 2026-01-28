package package2;

import package1.Demo;

public class ChildDemo extends Demo {

    public void showFromSubclass() {
        System.out.println("\nInside ChildDemo (subclass in different package and extended from Demo):");

        System.out.println(publicMsg);       // ✔ accessible
        System.out.println(protectedMsg);    // ✔ accessible due to inheritance

        // System.out.println(defaultMsg);   ❌ not accessible
        // System.out.println(privateMsg);   ❌ not accessible

    }
}
