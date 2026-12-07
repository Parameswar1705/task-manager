import java.util.Scanner;

public class App {
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add  2. View  3. Complete  4. Delete  5. Exit");
            int choice = readInt(sc, "Choose: "); //readInt keeps asking until you type a valid number, using try/catch (exception handling).

            switch (choice) {
                case 1:
                    System.out.print("Task title: ");
                    manager.addTask(sc.nextLine());
                    break;
                case 2:
                    manager.viewTasks();
                    break;
                case 3:
                    int doneId = readInt(sc, "Task id: ");
                    if (!manager.completeTask(doneId)) System.out.println("Not found.");
                    break;
                case 4:
                    int delId = readInt(sc, "Task id: ");
                    if (!manager.deleteTask(delId)) System.out.println("Not found.");
                    break;
                case 5:
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}