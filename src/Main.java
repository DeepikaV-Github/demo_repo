//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String s0=new String("hello");
        String s1=new String("hello");
        if(s0.equals(s1)){
            System.out.println("Hello");
        }
        if(s0==s1){
            System.out.println("Hello");
        }

//        //employee.employeeSalary=100;
//        employee.displayEmployeeDetails("Deepika ");
//        System.out.println();
//        employee.executeLoop(2);
//
//        SwitchCasee switchCasee = new SwitchCasee();
//        switchCasee.exeswitch();
//
//      Animal a=new Animal();
//      Animal horse=new Animal("Kettle");
//      a.setName("monkey");
//      a.getName();
//      a.sleep();
//      a.eat();;
//      a.roam();
//      a.makeNoise();
//      horse.roam();
      Address addr=new Address("blr","kar",560070);
      Person p=new Person("Deepika",22,addr);
      p.displayInfo();

        System.out.println();

        Employee employee = new Employee(2022,"GET",20000);
        employee.applyForLeave();
        employee.displayInfo();

        System.out.println();
        Student s=new Student(111,"deeps",addr,23,"A");
        s.displayInfo();

    }
}