public class Assignment {

    private String name;
    private String module;
    private String dueDate;
    private String priority;

    private int marks;
    private int weight;

    private boolean groupwork;
    private boolean completed;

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

    public Assignment(String name, String module, String dueDate,boolean completed){
        this.name = name;
        this.module = module;
        this.dueDate = dueDate;
        this.completed = completed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public boolean isGroupwork() {
        return groupwork;
    }

    public void setGroupwork(boolean groupwork) {
        this.groupwork = groupwork;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}