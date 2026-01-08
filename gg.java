abstract class student {
    int rollno;
    long regno;

    // Method to take input
    void getinput(int r, long reg) {
        rollno = r;
        regno = reg;
    }

    // Abstract method
    abstract void course();
}

// Subclass
class Kiitian extends Student {

    // Implementation of abstract method
    void course() {
        System.out.println("Course - B.Tech. (Computer Science & Engg)");
    }

    // Method to display details
    void display() {
        System.out.println("Rollno - " + rollno);
        System.out.println("Registration no - " + regno);
        course();
    }
}

// Driver class
public class gg {
    public static void main(String[] args) {

        Kiitian k = new Kiitian();
        k.getinput(2205180, 1234567890L);
        k.display();
    }
}
