class Student {
    String name;
    int rollNo;
    int semester;

    public void setData(String n, int r, int s) {
        name = n;
        rollNo = r;
        semester = s;
    }

    public void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Semester: " + semester);
        System.out.println("-------------------------");
    }
}