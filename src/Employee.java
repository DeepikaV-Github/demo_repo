public class Employee extends Person{
    //private String employeeName = "Deepika V V";
private int empCode;
private String Designation;
private float salary;

    public int getEmpCode() {
        return empCode;
    }

    public String getDesignation() {
        return Designation;
    }

    public float getSalary() {
        return salary;
    }

    public void setEmpCode(int empCode) {
        this.empCode = empCode;
    }

    public void setDesignation(String designation) {
        Designation = designation;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    public void applyForLeave(){
        System.out.println("Leave application...");
    }

    public void displayInfo(){
        System.out.println("Employee ID: "+empCode);
        System.out.println("Designation: "+Designation);
        System.out.println("Salary: "+salary);
        super.displayInfo();
    }

    public Employee(int empCode, String Designation, float salary){
    this.empCode=empCode;
    this.Designation=Designation;
    this.salary=salary;
}






    //instance variables
//    private String employeeDesignation= "GET";
//    private int employeeSalary = 10000;
//    private String employeeDOB = "21-06-2003";
//    private String employeeAddress= "Bangalore";

//    public void displayEmployeeDetails(String employeeName) {
//        System.out.println("Employee Name: " + employeeName);
//        System.out.println("Employee Designation: " + employeeDesignation);
//        System.out.println("Employee Salary: " + employeeSalary);
//        System.out.println("Employee DOB: " + employeeDOB);
//        System.out.println("Employee Address: " + employeeAddress);
//    }
//    public void executeLoop(int noOfEmp){
//        int n=1;
//        while(n<=noOfEmp){
//            System.out.println(employeeDesignation);
//            n++;
//        }
//        for(int i=1;i<=noOfEmp;i++){
//            System.out.println(employeeDOB);
//        }
//    }
}
