 class Employee {
     
    private String name;
    private int salary;
    private String department;
    private int age;

     
    public Employee(String name, int salary, String department, int age) {
        this.name = name;
        setSalary(salary);      // Use setter to validate salary
        this.department = department;
        setAge(age);             // Use setter to validate age
    }

    
    public String getName() {
        return name;
    }

     
    public void setName(String name) {
        if(name != null && !name.isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Invalid name");
        }
    }

     
    public int getSalary() {
        return salary;
    }

     
    public void setSalary(int salary) {
        if(salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Salary cannot be negative");
        }
    }

     
    public String getDepartment() {
        return department;
    }

     
    public void setDepartment(String department) {
        if(department != null && !department.isEmpty()) {
            this.department = department;
        } else {
            System.out.println("Invalid department");
        }
    }

     
    public int getAge() {
        return age;
    }

    
    public void setAge(int age) {
        if(age > 18 && age < 65) {
            this.age = age;
        } else {
            System.out.println("Age must be between 18 and 65");
        }
    }

     
    public void giveRaise(int amount) {
        if(amount > 0) {
            salary += amount;
            System.out.println(name + "'s new salary after raise: " + salary);
        } else {
            System.out.println("Raise must be positive");
        }
    }

     
    @Override
    public String toString() {
        return "Employee [Name: " + name +
               ", Salary: " + salary +
               ", Department: " + department +
               ", Age: " + age + "]";
    }
}

// Main class to test Employee
public class Encapsulation {
    public static void main(String[] args) {
        Employee emp = new Employee("Akshat", 50000, "Engineering", 25);

         
        System.out.println(emp);

        
        emp.setSalary(-1000); // Invalid salary

         
        emp.giveRaise(5000);

         
        emp.setDepartment("HR");

         
        System.out.println(emp);
    }
}

