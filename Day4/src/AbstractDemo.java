abstract class Student {
    protected int rollNo;
    protected long regNo;
    void setInput(int rollNo, long regNo) {
        this.rollNo = rollNo;
        this.regNo = regNo;
    }
    abstract void course();
}
class Kiitian extends Student {
    @Override
    void course() {
        System.out.println("Course - B.Tech. (Computer Science & Engg)");
    }
    void display() {
        System.out.println("Rollno - " + rollNo);
        System.out.println("Registration no - " + regNo);
        course();
    }
}
public class AbstractDemo{
    public static void main(String[] args) {
        Kiitian k = new Kiitian();
        k.setInput(22051, 123456);
        k.display();
    }
}