//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee();
        //employee.employeeSalary=100;
        employee.displayEmployeeDetails("Deepika ");
        System.out.println();
        employee.executeLoop(2);

        SwitchCasee switchCasee = new SwitchCasee();
        switchCasee.exeswitch();
    }
}