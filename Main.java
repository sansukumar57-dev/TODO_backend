package TodoBackend;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        TaskService taskService=new TaskServiceImpl();
        Integer choice=0;
        while (true){
            System.out.println("\n1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Complete Task");
            System.out.println("4. Exit");
            System.out.print("Choice: ");
            choice=new Integer(scanner.nextLine());

if (choice==1){
    System.out.print("Enter the Task Description ");
    taskService.createTask(scanner.nextLine());
    System.out.print("task is created");
}
if(choice==2){
    taskService.showTask();
} else if (choice==3){
    System.out.print("Enter the task Id: ");
    taskService.createTask(scanner.nextLine());
}
        }
    }
}
