package Service;
import Model.*;

import java.util.Scanner;
import java.util.ArrayList;

public class Platform {

    UserManager u = new UserManager();
    CourseManager c = new CourseManager();

    public void logInPage(Scanner sc) {
        System.out.println("-----------------------------");
        System.out.println("######LOGIN######");

        System.out.println("Enter Username/Email: ");
        String user = sc.nextLine();
        System.out.println("Enter Password: ");
        String pass = sc.nextLine();

        boolean isLogged = u.login(user, pass);

        if(isLogged){
            User currentUser = u.getCurrentUser();
            if(currentUser.getRole().equals("Student")){
                System.out.println("Welcome Student: " + currentUser.getEmail());
                // Redirect to student homepage
                studentHomePage(sc);
            }
            else if(currentUser.getRole().equals("Professor")){
                System.out.println("Welcome Professor: " + currentUser.getEmail());
                // Redirect to professor homepage
                professorHomePage(sc);
            }
            
        }
        else{
            System.out.println("Invalid!");
        }

        System.out.println("-----------------------------\n");
    }

    public void signUpPage(Scanner sc) {
        System.out.println("-----------------------------");
        System.out.println("######SIGN UP######");

        System.out.println("Enter Username/Email: ");
        String user = sc.nextLine();

        System.out.println("Enter Password: ");
        String pass = sc.nextLine();

        System.out.println("Select your role:");
        System.out.println("1) Student");
        System.out.println("2) Professor");
        System.out.print("Choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        String type = null;
        switch (choice){
            case 1: type = "Student"; break;
            case 2: type = "Professor"; break;
            default: System.out.println("Invalid");
        }

        if (type == null) {
            System.out.println("Invalid role choice. Signup cancelled.");
            return;
        }

        boolean success = u.register(user, pass, type);

        if(success){
            System.out.println("Account Created Successfully");
            System.out.println("Going back to Login Page...");

            logInPage(sc);
        } else {
            System.out.println("User already exists! Returning to main menu...");
            // return to main menu (Main loop will display options again)
            return;
        }

        System.out.println("-----------------------------\n");

    }

    public void studentHomePage(Scanner sc){

        while (true) {
            System.out.println("--- Student Home Page ---");
            System.out.println("Welcome " + UserManager.getCurrentUser().getEmail() + "!");
            System.out.println("1) View All Courses");
            System.out.println("2) View Enrolled Courses");
            System.out.println("3) Logout");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice){
                case 1:
                    coursesPage(sc);
                    break;
                case 2:
                    // display enrolled courses via UserManager
                    u.getEnrolledCourses();
                    break;
                case 3:
                    // logout -> return to main menu
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    public void coursesPage(Scanner sc){
        while (true) {
            System.out.println("--- All Courses ---");
            // Display all courses logic here
            CourseManager.displayAllCourses();
            System.out.println("-------------------");

            System.out.println("1) Enroll in a Course");
            System.out.println("2) Back to Home Page");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice){
                case 1:
                    System.out.print("Enter Course Name to Enroll: ");
                    String courseName = sc.nextLine();

                    // Enrollment logic here
                    Student currentStudent = (Student) UserManager.getCurrentUser();
                    if (currentStudent != null) {
                        // persist enrollment in users list
                        ArrayList<User> allUsers = FileHandling.read("users");
                        if (allUsers == null) allUsers = new ArrayList<>();
                        boolean found = false;
                        for (int i = 0; i < allUsers.size(); i++) {
                            User u = allUsers.get(i);
                            if (u.getEmail() != null && u.getEmail().equalsIgnoreCase(currentStudent.getEmail())) {
                                allUsers.set(i, currentStudent);
                                found = true;
                                break;
                            }
                        }
                        if (!found) allUsers.add(currentStudent);
                        FileHandling.write("users", allUsers);
                        currentStudent.enrollCourse(courseName);
                        System.out.println("Enrolled in " + courseName + " successfully!");
                    } else {
                        System.out.println("No student logged in.");
                    }

                    break;
                case 2:
                    return; // back to home page
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

    }

    private void professorHomePage(Scanner sc) {
    }


}
