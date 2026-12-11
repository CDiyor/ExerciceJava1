// StudentRegistry class to test the Student class
public class StudentRegistry {
    public static String compareGrade(Student stu1, Student stu2) {
        if (stu1.getGrade() > stu2.getGrade()) {
            return stu1.getName();
        } else {
            return stu2.getName();
        }
    }

    public static Student studentHigherGrade(Student stu1, Student stu2) {
        if (stu1.getGrade() > stu2.getGrade()) {
            return stu1;
        } else {
            return stu2;
        }
    }

    public static void main(String[] args) {
        // Step 1: Create two instances of the Student class
        Student student1 = new Student();
        Student student2 = new Student();

        // Step 2: Use setter methods to set values for all attributes of first student
        // Example values: ID "S001", name "John Doe", grade 85.5, active true
        student1.setStudentId("S001");
        student1.setName("Chris");
        student1.setGrade(86);
        student1.setActive(true);

        // Step 3: Set values for second student
        // Example values: ID "S002", name "Jane Smith", grade 92.0, active true
        student2.setStudentId("S002");
        student2.setName("John");
        student2.setGrade(50);
        student2.setActive(false);

        // Step 4: Display details of both students
        System.out.println(student1);
        System.out.println(student2);

        // Step 5: Compare the grades of the two students and print who has the higher
        // grade
        // Hint: Create a separate method for this comparison
        System.out.println(compareGrade(student1, student2));
        // Step 6: Test the letter grade method for both students
        System.out.println(student1.getGradeInNumber());
        System.out.println(student2.getGradeInNumber());
        // Step 7: Test the passing status method for both students
        System.out.println(student1.isStudentPassing());
        System.out.println(student2.isStudentPassing());
        // Step 8: Change one student to inactive and display the updated information

        student2.setActive(true);
        System.out.println(student2);
        System.out.println(studentHigherGrade(student1, student2));
    }

    // Step 9: Create a static method to compare two students' grades and return the
    // student with the higher grade
    // Hint: Take two Student objects as parameters

}
