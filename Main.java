import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    
    static Scanner scanner = new Scanner(System.in);
    static ArrayList<Assignment> assignments = new ArrayList<>();

    public static void addAssignment() {
        Assignment assignment = new Assignment();
        System.out.println("Enter assignment name: ");
        assignment.name = scanner.nextLine();
        System.out.println("Enter module: ");
        assignment.module = scanner.nextLine();
        System.out.println("Enter due date (YYYY-MM-DD): ");
        assignment.dueDate = scanner.nextLine();
        assignment.completed = false;
        assignments.add(assignment);
        saveAssignments();
    }

    public static void viewAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments found.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
        Assignment assignment = assignments.get(i);

        displayAssignment(assignment, i + 1);
        }
        
    }

    public static void markCompleted() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to mark as completed.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
                    System.out.println((i + 1) + ". " + assignments.get(i).name);
                }
                System.out.println("Enter assignment number: ");
                int index = scanner.nextInt();
                scanner.nextLine();
                if (index >= 1 && index <= assignments.size()) {
                    System.out.println("mark the assignment as completed? (yes/no): ");
                    String response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        assignments.get(index - 1).completed = true;
                        saveAssignments();
                        System.out.println("Assignment marked as completed.");
                        
                    } else {
                        System.out.println("Assignment not marked as completed.");
                    }
                }else {
                    System.out.println("Invalid assignment number.");
                }
    }

    public static void showMenu() {
        System.out.println("==== Campus Companion ====");
        System.out.println("1. Add Assignment");
        System.out.println("2. View Assignments");
        System.out.println("3. Mark Assignment Completed");
        System.out.println("4. Delete Assignment");
        System.out.println("5. Edit Assignment");
        System.out.println("6. Search Assignment");
        System.out.println("7. Exit");
        System.out.print("Choice: ");
    }

    public static void deleteAssignment() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to delete.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i).name);
        }
        System.out.println("Enter assignment number to delete: ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index >= 1 && index <= assignments.size()) {
            System.out.println("Are you sure you want to delete this assignment? (yes/no): ");
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("yes")) {
                String deletedName = assignments.get(index - 1).name;
                assignments.remove(index - 1);
                saveAssignments();
                System.out.println(deletedName + " has been deleted.");
            } else {
                String deletedName = assignments.get(index - 1).name;
                System.out.println(deletedName + " was not deleted.");
            }
        }else {
            System.out.println("Invalid assignment number.");
        }   
    }
      
    public static void editAssignment() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to edit.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i).name);
        }
        System.out.println("Enter assignment number : ");
        int index = scanner.nextInt();
        scanner.nextLine();
        if (index < 1 || index > assignments.size()) {
            System.out.println("Invalid assignment number.");
            return;
        }
        System.out.println("Enter new assignment name: ");
        String newName = scanner.nextLine();
        System.out.println("Enter new module: ");
        String newModule = scanner.nextLine();
        System.out.println("Enter new due date (YYYY-MM-DD): ");
        String newDueDate = scanner.nextLine();

        Assignment assignment = assignments.get(index - 1);
        assignment.name = newName;
        assignment.module = newModule;
        assignment.dueDate = newDueDate;

        saveAssignments();

        System.out.println("Assignment updated successfully.");
    }

    public static void searchAssignment() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to search.");
            return;
        }
        System.out.println("Search by: ");
        System.out.println("1. Module");
        System.out.println("2. Assignment Name");
        System.out.print("Choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        if (choice == 1) {
            System.out.println("Enter module to search: ");
            String module = scanner.nextLine();
            boolean found = false;
            for (int i = 0; i < assignments.size(); i++) {
                Assignment assignment = assignments.get(i);
                if (assignment.module.equalsIgnoreCase(module)) {
                    found = true;
                    displayAssignment(assignment, i + 1);
                }
            }
            if (!found) {
                System.out.println("No assignments found for module: " + module);
            }
        } else if (choice == 2) {
            System.out.println("Enter assignment name to search: ");
            String name = scanner.nextLine();
            boolean found = false;
            for (int i = 0; i < assignments.size(); i++) {
                Assignment assignment = assignments.get(i);
                if (assignment.name.equalsIgnoreCase(name)) {
                    found = true;
                    displayAssignment(assignment, i + 1);
                }
            }
            if (!found) {
                System.out.println("No assignments found with name: " + name);
            }
        } else {
            System.out.println("Invalid choice.");
        }
    }

    public static void displayAssignment(Assignment assignment, int number) {
        System.out.println("===============================");
        System.out.println(number + ". " + assignment.name);
        System.out.println("Module: " + assignment.module);
        System.out.println("Due Date: " + assignment.dueDate);
        if (assignment.completed) {
            System.out.println("Status: Completed");
        } else {
            System.out.println("Status: Not Completed");
        }
        System.out.println("===============================");
    }

    public static void saveAssignments() {

        try {
            PrintWriter writer = new PrintWriter(new FileWriter("assignments.txt"));
            for (int i = 0; i < assignments.size(); i++) {
            Assignment assignment = assignments.get(i);
            writer.println(
                assignment.name + "," + 
                assignment.module + "," + 
                assignment.dueDate + "," +
                assignment.completed
            );
        }
        writer.close();

        } catch (IOException e) {
            System.out.println("Error saving assignments.");
        }
    }

    public static void loadAssignments() {
        try {
            File file = new File("assignments.txt");
            Scanner fileReader = new Scanner(file);
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(",");
                Assignment assignment = new Assignment();
                assignment.name = parts[0];
                assignment.module = parts[1];
                assignment.dueDate = parts[2];
                assignment.completed = Boolean.parseBoolean(parts[3]);
                assignments.add(assignment);
            }
            fileReader.close();    
        } catch (FileNotFoundException e) {
            System.out.println("No saved assignments found.");
        }
    }

    public static void main(String[] args) {

        loadAssignments();

        while (true) {
            showMenu();

            int choice = scanner.nextInt();
            scanner.nextLine(); 

            if (choice == 1) {
                addAssignment();
            }else if (choice == 2) {
                viewAssignments();
            }else if (choice == 3) {
                markCompleted();
            } else if (choice == 4) {
                deleteAssignment();
            } else if (choice == 5) {
                editAssignment();    
            } else if (choice == 6) {
                searchAssignment(); 
            } else if (choice == 7) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice. ");
            }
        }


                


    }
}

        
       
