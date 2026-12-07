public abstract class Employee {
    public int ssNo;
    public String name;
    public String email;
    public static int counter = 0;

    public Employee(int ssNo, String name, String email) {
        this.ssNo = ssNo;
        this.name = name;
        this.email = email;
        counter++;
    }
}