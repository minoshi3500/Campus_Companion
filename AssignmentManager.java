import java.util.ArrayList;
import java.util.Scanner;

public class AssignmentManager {

    private FileManager fileManager;

    private ArrayList<Assignment> assignments;
    private Scanner scanner;

    public AssignmentManager(ArrayList<Assignment> assignments, Scanner scanner) {
        this.assignments = assignments;
        this.scanner = scanner;
        this.fileManager = new FileManager(assignments);
    } 

    public void addAssignment() {
        
        System.out.println("Enter assignment name: ");
        String name = scanner.nextLine();
        System.out.println("Enter module: ");
        String module = scanner.nextLine();
        System.out.println("Enter due date (YYYY-MM-DD): ");
        String dueDate = scanner.nextLine();
        boolean completed = false;
        Assignment assignment = new Assignment(name, module, dueDate, completed);
        assignments.add(assignment);
        fileManager.saveAssignments();
    }

    public void viewAssignments() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments found.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
        displayAssignment(assignments.get(i), i + 1);
        }
        
    }

    public void markCompleted() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to mark as completed.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
                    System.out.println((i + 1) + ". " + assignments.get(i).getName());
                }
                System.out.println("Enter assignment number: ");
                int index = getIntInput();
                if (index >= 1 && index <= assignments.size()) {
                    System.out.println("mark the assignment as completed? (yes/no): ");
                    String response = scanner.nextLine();
                    if (response.equalsIgnoreCase("yes")) {
                        assignments.get(index - 1).setCompleted(true);
                        fileManager.saveAssignments();
                        System.out.println("Assignment marked as completed.");
                        
                    } else {
                        System.out.println("Assignment not marked as completed.");
                    }
                }else {
                    System.out.println("Invalid assignment number.");
                }
    }

    public void deleteAssignment() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to delete.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i).getName());
        }
        System.out.println("Enter assignment number to delete: ");
        int index = getIntInput();
        if (index >= 1 && index <= assignments.size()) {
            System.out.println("Are you sure you want to delete this assignment? (yes/no): ");
            String response = scanner.nextLine();
            if (response.equalsIgnoreCase("yes")) {
                String deletedName = assignments.get(index - 1).getName();
                assignments.remove(index - 1);
                fileManager.saveAssignments();
                System.out.println(deletedName + " has been deleted.");
            } else {
                String deletedName = assignments.get(index - 1).getName();
                System.out.println(deletedName + " was not deleted.");
            }
        }else {
            System.out.println("Invalid assignment number.");
        }   
    }

    public void editAssignment() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to edit.");
            return;
        }
        for (int i = 0; i < assignments.size(); i++) {
            System.out.println((i + 1) + ". " + assignments.get(i).getName());
        }
        System.out.println("Enter assignment number : ");
        int index = getIntInput();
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
        assignment.setName(newName);
        assignment.setModule(newModule);
        assignment.setDueDate(newDueDate);

        fileManager.saveAssignments();

        System.out.println("Assignment updated successfully.");
    }

    public void searchAssignment() {
        if (assignments.isEmpty()) {
            System.out.println("No assignments to search.");
            return;
        }
        System.out.println("Search by: ");
        System.out.println("1. Module");
        System.out.println("2. Assignment Name");
        System.out.print("Choice: ");
        int choice = getIntInput();
        if (choice == 1) {
            System.out.println("Enter module to search: ");
            String module = scanner.nextLine();
            boolean found = false;
            for (int i = 0; i < assignments.size(); i++) {
                Assignment assignment = assignments.get(i);
                if (assignment.getModule().equalsIgnoreCase(module)) {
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
                if (assignment.getName().equalsIgnoreCase(name)) {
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

    private void displayAssignment(Assignment assignment, int number) {
        System.out.println("===============================");
        System.out.println(number + ". " + assignment.getName());
        System.out.println("Module: " + assignment.getModule());
        System.out.println("Due Date: " + assignment.getDueDate());
        if (assignment.isCompleted()) {
            System.out.println("Status: Completed");
        } else {
            System.out.println("Status: Not Completed");
        }
        System.out.println("===============================");
    }

    public void showStatistics() {
        int total = assignments.size();
        int completed = 0;
        for (Assignment assignment : assignments) {
            if (assignment.isCompleted()) {
                completed++;
            }
        }
        int pending = total - completed;

        double percentage = 0;

        if(total > 0) {
            percentage = (completed * 100.0) / total;
        }
        System.out.println("==== Statistics ====");
        System.out.println("Total Assignments: " + total);
        System.out.println("Completed: " + completed);
        System.out.println("Pending: " + pending);
        System.out.printf("Completion : %.2f%%\n" , percentage);
        System.out.println("=====================");
    }

    public void sortAssignments() {
        System.out.println("Sort By");
        System.out.println("1. Assignment Name");
        System.out.println("2. Due Date");
        System.out.print("Choice: ");

        int choice = getIntInput();

        if (choice == 1) {
            for (int i = 0; i < assignments.size() - 1; i++) {
                for (int j = 0; j <assignments.size() - i - 1; j++){
                    if (assignments.get(j).getName().compareToIgnoreCase(assignments.get(j + 1).getName()) > 0) {
                        Assignment temp = assignments.get(j);
                        assignments.set(j, assignments.get(j + 1));
                        assignments.set(j + 1, temp);
                    }
                }
            }
            System.out.println("Assignments sorted by name.");
            fileManager.saveAssignments();
            viewAssignments();
        }else if (choice == 2) {
            for (int i = 0; i < assignments.size() - 1; i++) {
                for (int j = 0; j < assignments.size() - i - 1; j++) {
                    if (assignments.get(j).getDueDate().compareTo(assignments.get(j + 1).getDueDate()) > 0) {
                        Assignment temp = assignments.get(j);
                        assignments.set(j, assignments.get(j + 1));
                        assignments.set(j + 1, temp);
                    }
                }
            }
            System.out.println("Assignments sorted by due date.");
            fileManager.saveAssignments();
            viewAssignments();
        }else {
            System.out.println("Invalid choice.");
        }
        
    }

    public int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.nextLine();
        }
        
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
}