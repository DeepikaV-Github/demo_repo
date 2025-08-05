public class Student extends Person{
    private int rollNo;
    private String grade;

    public int getRollNo() {
        return rollNo;
    }
    public String getGrade() {
        return grade;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }
    public Student(int rollNo, String name,Address address, int age,String grade) {
        super(name,age,address);
        this.rollNo = rollNo;
        this.grade=grade;
    }
    public void displayInfo(){
        System.out.println("Roll No : "+this.rollNo);
        System.out.println("Grade : "+this.grade);
        super.displayInfo();
    }
}
