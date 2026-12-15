class Father {
    void house() {
        System.out.println("Father's house");
    }
}

class Son extends Father {
    void bike() {
        System.out.println("Son's bike");
    }
}

class Daughter extends Father {
    void scooter() {
        System.out.println("Daughter's scooter");
    }
}

public class HierarchicalDemo {
    public static void main(String[] args) {
        Son s = new Son();
        s.house();   // inherited from Father
        s.bike();    // Son's own method

        Daughter d = new Daughter();
        d.house();   // inherited from Father
        d.scooter(); // Daughter's own method
    }
}
