class student {
    int rollNo;
    String name;

    // Constructor
    student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    // Overriding equals() method
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Student))
            return false;

        Student s = (Student) obj;

        return this.rollNo == s.rollNo && this.name.equals(s.name);
    }
}

public class equal {
    public static void main(String[] args) {

        Student s1 = new Student(1, "Amit");
        Student s2 = new Student(1, "Amit");

        if (s1.equals(s2))
            System.out.println("Both students are equal");
        else
            System.out.println("Students are not equal");
    }
}