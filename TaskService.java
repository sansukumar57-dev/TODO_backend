package TodoBackend;

public interface TaskService {
    void createTask(String description);
    void showTask();
    void completedTask(int taskId);

}
