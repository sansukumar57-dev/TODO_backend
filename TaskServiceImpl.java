package TodoBackend;

public class TaskServiceImpl implements TaskService{
    private  TaskRepository taskRepository=new TaskRepository();
    private int taskIdCounter=1;

    @Override
    public void createTask(String description){
        Task task=new Task(taskIdCounter++,description);
        taskRepository.addTask(task);
        System.out.println("Task is added successfully");
    }
    @Override
    public  void showTask(){
        for (Task task: taskRepository.getAllTasks()){
            if(task!=null){
                System.out.print(task.getTaskId());
                System.out.print("  .  ");
                System.out.print(task.getDescription());
                System.out.print(" "+task.isCompleated());
            }
        }
    }

    @Override
    public void completedTask(int taskId) {
        Task task = taskRepository.findById(taskId);
        if (task != null) {
            task.markAscompleted();
            System.out.println("Task marked as completed!");
        } else {
            System.out.println("Task not found!");
        }
    }

    public void completeTask(int taskId){

    }
}
