import java.io.File;
import java.io.IOException;
import javax.swing.SwingUtilities;

/** Loads saved course data when available and launches the LEA workload GUI. */
public class Main {
    public static void main(String[] args) {
        CollegeEmployeeSystem employees = new CollegeEmployeeSystem();
        FullTimeFaculty f1 = new FullTimeFaculty("E101", "Alex Morgan", "CST", 82000, 1800);
        PartTimeFaculty f2 = new PartTimeFaculty("E102", "Jamie Lee", "CST", 42000, 9);
        DepartmentManager m1 = new DepartmentManager("E201", "Taylor Smith", "CST", 95000, 0.08, 8);
        ProjectManager m2 = new ProjectManager("E202", "Jordan Patel", "CST", 95000, 0.06, "Student Success");

        employees.addEmployee(f1);
        employees.addEmployee(f2);
        employees.addEmployee(m1);
        employees.addEmployee(m2);

        CollegeCourseSystem system = new CollegeCourseSystem(employees);
        CourseFileManager files = new CourseFileManager();
        boolean savedDataExists = new File("courses.csv").exists()
                || new File("assignments.csv").exists()
                || new File("availability.csv").exists();

        if (savedDataExists) {
            try {
                for (Course course : files.loadCourses("courses.csv")) system.addCourse(course);
                files.loadAssignments("assignments.csv", system, employees);
                files.loadAvailability("availability.csv", system, employees);
            } catch (IOException ex) {
                System.err.println("Could not load saved data: " + ex.getMessage());
            }
        } else {
            Course c1 = new LectureCourse("420-SN1-RE", "Programming in Science", "CST", 3, 30);
            c1.setMeetingTime("Monday", 540, 660);
            Course c2 = new LabCourse("420-PR2-RE", "Programming Lab", "CST", 2, 24);
            c2.setMeetingTime("Wednesday", 600, 720);
            system.addCourse(c1);
            system.addCourse(c2);
            system.assignFaculty(f1, c1, 3, "Fall 2026");
            system.assignFaculty(f2, c2, 2, "Fall 2026");
        }

        SwingUtilities.invokeLater(() -> new CollegeGUI(system));
    }
}
