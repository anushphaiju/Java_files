
class GrandParent {
    public void displayGrant() {
        System.out.println("I am Grandparent");
    }
}

class Parent extends GrandParent {
    public void displayParent() {
        System.out.println("I am Parent");
    }
}

class Child extends Parent {
    public void displayChild() {
        System.out.println("I am Child");
    }
}

public class Task2 {
    public static void main(String[] args) {
        Child C = new Child();
        C.displayGrant();  
        C.displayParent(); 
        C.displayChild(); 
    }
}