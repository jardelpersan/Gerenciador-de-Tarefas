package taskmanager;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskList taskList = new TaskList();
        FileHandler.loadTasks(taskList);

        int choice;
        do {
            System.out.println("\n=== Gerenciador de Tarefas ===");
            System.out.println("1. Adicionar Tarefa");
            System.out.println("2. Listar Tarefas");
            System.out.println("3. Marcar tarefa como concluída");
            System.out.println("4. Remover tarefa");
            System.out.println("0. Sair");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Descrição da tarefa: ");
                    String desc = scanner.nextLine();
                    taskList.addTask(new Task(desc));
                    break;
                case 2:
                    taskList.listTasks();
                    break;
                case 3:
                    System.out.println("Número da tarefa para marcar como concluída");
                    int doneIndex = scanner.nextInt();
                    taskList.markTaskAsDone(doneIndex -1);
                    break;
                case 4:
                    System.out.println("Número da tarefa para remover");
                    int removeIndex = scanner.nextInt();
                    break;
                case 0:
                    FileHandler.saveTasks(taskList);
                    System.out.println("Saindo e salvando tarefas...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        } while (choice != 0);
        scanner.close();
    }
}
