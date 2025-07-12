package taskmanager;
import java.io.*;

public class FileHandler {
    public static final String FILE_NAME = "tarefas.txt";

    public static void saveTasks(TaskList taskList) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : taskList.getTasks()) {
                writer.write(task.isDone() + ";" + task.getDescription());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar tarefas.");
        }
    }
    public static void loadTasks(TaskList taskList) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";", 2);
                Task task = new Task(parts[1]);
                if (Boolean.parseBoolean(parts[0])) {
                    task.markAsDone();
                }
                taskList.addTask(task);
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar tarefas.");
        }
    }
}
