package TodoBackend;

public class TaskRepository {
    private Task[] tasks=new Task[10];
    private int count=0;
    public void addTask(Task task){
        tasks[count++]=task;
    }
    public Task[] getAllTasks(){
        return tasks;
    }
    public Task findById(int id){
        for (int i = 0; i < count; i++) {
            if (tasks[i].getTaskId()==id){
                return tasks[i];
            }
        }return null;
    }

}
