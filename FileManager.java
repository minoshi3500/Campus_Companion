import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    private ArrayList<Assignment> assignments;
     
    public FileManager(ArrayList<Assignment> assignments) {
        this.assignments = assignments;
    }

    public void saveAssignments() {

        try {
            PrintWriter writer = new PrintWriter(new FileWriter("assignments.txt"));
            for (int i = 0; i < assignments.size(); i++) {
            Assignment assignment = assignments.get(i);
            writer.println(
                assignment.getName() + "," + 
                assignment.getModule() + "," + 
                assignment.getDueDate() + "," +
                assignment.isCompleted()
            );
        }
        writer.close();

        } catch (IOException e) {
            System.out.println("Error saving assignments.");
        }
    }

    public void loadAssignments() {
        try {
            File file = new File("assignments.txt");
            Scanner fileReader = new Scanner(file);
            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String name = parts[0];
                    String module = parts[1];
                    String dueDate = parts[2];
                    boolean completed = Boolean.parseBoolean(parts[3]);
                    Assignment assignment = new Assignment(name, module, dueDate, completed);
                    assignments.add(assignment);
                } 
            }
            fileReader.close();    
        } catch (FileNotFoundException e) {
            System.out.println("No saved assignments found.");
        }
    }

    
}
