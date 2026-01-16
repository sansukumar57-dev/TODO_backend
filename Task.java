package TodoBackend;

public class Task {

    private int taskId;
    private String description;
    private boolean isCompleated;

    public Task(int taskId,String description){
        this.taskId = taskId;
        this.description = description;
        this.isCompleated=false;
    }
    public int  getTaskId(){
        return this.taskId;
    }
    public String getDescription(){
        return this.description;
    }

public void markAscompleted(){
        this.isCompleated=true;
}
    public boolean isCompleated() {
        return isCompleated;
    }

    public void setCompleated(boolean compleated) {
        isCompleated = compleated;
    }
}
