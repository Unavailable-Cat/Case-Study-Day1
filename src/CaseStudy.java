import java.util.Scanner;

class Employe{
    int employeeId;
    String name;
    String Address;
    String mobileNumber;
    String designation;
    int salary;
    int experience;



    public Employe(int employeeId, String name, String address, String mobileNumber, String designation, int salary, int experience) {
        this.employeeId = employeeId;
        this.name = name;
        Address = address;
        this.mobileNumber = mobileNumber;
        this.designation = designation;
        this.salary = salary;
        this.experience = experience;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", name='" + name + '\'' +
                ", Address='" + Address + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", designation='" + designation + '\'' +
                ", salary=" + salary +
                ", experience=" + experience +
                '}';
    }

    public int getSalary() {
        return salary;
    }

    public int getExperience() {
        return experience;
    }

    public double calculateBonus() {
        if(experience>5){
            return 0.2*salary;
        }
        else if(experience>2){
            return 0.1*salary;
        }
        else{
            return 0;
        }
    }
}


class CaseStudy {
    static Employe employee;

    public static void createEmployee(Scanner scanner){
        System.out.print("enter employeeId");
        int id= scanner.nextInt();
        System.out.print("enter name");
        String name= scanner.next();
        System.out.print("enter address");
        String address= scanner.next();
        System.out.print("enter mobile number");
        String mobileNumber= scanner.next();
        while(!(mobileNumber.length()==10 && mobileNumber.matches("\\d+"))){
            System.out.println("Invalid Mobile Number");
            System.out.print("enter mobile number");
            mobileNumber= scanner.next();
        }
        System.out.print("enter designation");
        String designation= scanner.next();
        System.out.print("enter salary");
        int salary= scanner.nextInt();
        while(salary<=0){
            System.out.println("Salary must be greater than 0");
            System.out.print("enter salary");
            salary= scanner.nextInt();
        }
        System.out.print("enter experience");
        int experience= scanner.nextInt();
        while(experience<=0){
            System.out.println("Invalid experience");
            System.out.print("enter Experience");
            experience= scanner.nextInt();
        }
        employee=new Employe(id,name,address,mobileNumber,designation,salary,experience);
    }

    public static void main(String[] args) {
        int choice;
        Scanner scanner=new Scanner(System.in);
        do{
            System.out.println("=========================");
            System.out.println("========Employee========");
            System.out.println("enter 1 to add employee");
            System.out.println("enter 2 to view employee");
            System.out.println("enter 3 to calulate bonus");
            System.out.println("enter 4 to exit");
            System.out.print("enter your choice: ");
            choice= scanner.nextInt();
            switch(choice){
                case 1:
                    CaseStudy.createEmployee(scanner);
                    break;
                case 2:
                    System.out.println(employee);
                    break;
                case 3:
                    double bonus=employee.calculateBonus();
                    System.out.println("Salary: "+employee.getSalary());
                    System.out.println("Experience: "+employee.getExperience());
                    System.out.println("Bonus: "+bonus);
                    System.out.println("Total Salary: "+(employee.getSalary() + bonus));
                    
                    break;
                case 4:
                    System.out.println("exited");
                    break;
                default:
                    System.out.println("invalid input");
                    break;
            }
        }while(choice!=4);
    }
    
}
