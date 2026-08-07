public class Assignment {

    String name;
    String module;
    String dueDate;
    String priority;

    int marks;
    int weight;

    boolean groupwork;
    boolean completed;

    public Assignment(String name, String module, 
        String dueDate, String priority, int marks, 
        int weight, boolean groupwork, boolean completed) {
        this.name = name;
        this.module = module;
        this.dueDate = dueDate;
        this.priority = priority;
        this.marks = marks;
        this.weight = weight;
        this.groupwork = groupwork;
        this.completed = completed;
    }
}