class Student {
    String name;
    int id;
    String branch;

    Student(String n, int i, String b) {
        name = n;
        id = i;
        branch = b;
    }

    void display() {
        System.out.println("student name:" + name);
        System.out.println("student id=" + id);
        System.out.println("student branch=" + branch);
        System.out.println("----------------------");
    }

    public static void main(String[] args) {
        Student s1 = new Student("Lavanya", 544, "cse");
        Student s2 = new Student("Harshitha", 475, "DS");
        Student s3 = new Student("keerthi", 455, "aiml");
        s1.display();
        s2.display();
        s3.display();
    }
}
