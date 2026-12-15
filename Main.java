public class Main {
    public static void main(String[] args) {

        Student student1 = new Student();
        Student student2 = new Student();
        Student student3 = new Student();

        student1.setData("Ali", 101, 2);
        student2.setData("Ahmed", 102, 3);
        student3.setData("Hassan", 103, 4);

        System.out.println("UNIVERSITY STUDENT RECORD");
        System.out.println("==========================");

        student1.display();
        student2.display();
        student3.display();
    }
}