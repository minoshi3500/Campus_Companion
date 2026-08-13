import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    
    public static void showMenu() {
        System.out.println("==== Campus Companion ====");
        System.out.println("1. Add Assignment");
        System.out.println("2. View Assignments");
        System.out.println("3. Mark Assignment Completed");
        System.out.println("4. Delete Assignment");
        System.out.println("5. Edit Assignment");
        System.out.println("6. Search Assignment");
        System.out.println("7. Statistics");
        System.out.println("8. Sort Assignments");
        System.out.println("9. Exit");
        System.out.print("Choice: ");
    }



    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Assignment> assignments = new ArrayList<>();

        FileManager fileManager = new FileManager(assignments);
        fileManager.loadAssignments();

        AssignmentManager manager = new AssignmentManager(assignments, scanner);

        while (true) {
            showMenu();

            int choice = manager.getIntInput(); 

            if (choice == 1) {
                manager.addAssignment();
            }else if (choice == 2) {
                manager.viewAssignments();
            }else if (choice == 3) {
                manager.markCompleted();
            } else if (choice == 4) {
                manager.deleteAssignment();
            } else if (choice == 5) {
                manager.editAssignment();    
            } else if (choice == 6) {
                manager.searchAssignment(); 
            }else if (choice == 7) {
                manager.showStatistics(); 
            }else if (choice == 8) {
                manager.sortAssignments();   
            } else if (choice == 9) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. ");
            }
        }

    }
}

        