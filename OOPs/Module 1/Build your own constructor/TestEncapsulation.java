// TestEncapsulation class to test the Employee class
public class TestEncapsulation {

    public static String compareSalary(Employee emp1, Employee emp2) {
        if (emp1.getSalary() > emp2.getSalary()) {
            return emp1.getName();
        } else if (emp1.getSalary() < emp2.getSalary()) {
            return emp2.getName();
        } else {
            return "Equal salaries";
        }
    }

    public static void main(String[] args) throws CloneNotSupportedException {
        // Step 1: Create two instances of the Employee class
        // One using the parameterized constructor and one using default constructor
        // with setters
        Employee emp1 = new Employee();
        Employee emp2 = new Employee("Chris", 26, 2200.0);
        // Step 2: Print details of both employees
        System.out.println(emp1);
        System.out.println(emp2);
        // Step 3: Try setting invalid values (null name, age outside range, negative
        // salary)
        // and see if your validation works
        emp1.setAge(90);
        emp1.setName(null);
        emp1.setSalary(-2300.0);
        System.out.println(emp1);
        // Step 4: Give both employees a 10% raise and display their details again
        emp1.giveRaise(10);
        emp2.giveRaise(10);
        System.out.println(emp1);
        System.out.println(emp2);
        // Step 5: Clone the first employee and display the cloned employee details
        // Hint: Use try-catch block to handle CloneNotSupportedException
        // Employee clonedEmployee = (Employee) employee1.clone();

        // Step 6: Modify the original employee and verify that the clone remains
        // unchanged
        // This demonstrates that cloning creates a separate object

        // Step 7: Create a method that compares the salaries of two employees
        // and returns the name of the employee with the higher salary
        // If salaries are equal, return "Equal salaries"
        System.out.println(compareSalary(emp1, emp2));

    }
}
