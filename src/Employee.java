public class Employee {
    //private String employeeName = "Deepika V V";

    //instance variables
    private String employeeDesignation= "GET";
    private int employeeSalary = 10000;
    private String employeeDOB = "21-06-2003";
    private String employeeAddress= "Bangalore";

    public void displayEmployeeDetails(String employeeName) {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Designation: " + employeeDesignation);
        System.out.println("Employee Salary: " + employeeSalary);
        System.out.println("Employee DOB: " + employeeDOB);
        System.out.println("Employee Address: " + employeeAddress);
    }
    public void executeLoop(int noOfEmp){
        int n=1;
        while(n<=noOfEmp){
            System.out.println(employeeDesignation);
            n++;
        }
        for(int i=1;i<=noOfEmp;i++){
            System.out.println(employeeDOB);    
        }
    }
}
