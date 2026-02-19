class student {
    int rollNo;
    String name;
    student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        student s = (student) obj;
        return this.rollNo == s.rollNo &&
                this.name.equals(s.name);
    }
}
public class EqualsDemo {
    public static void main(String[] args) {
        student s1 = new student(101, "Amit");
        student s2 = new student(101, "Amit");
        student s3 = new student(102, "Riya");
        System.out.println("s1 equals s2 : " + s1.equals(s2));
        System.out.println("s1 equals s3 : " + s1.equals(s3));
    }
}