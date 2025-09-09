import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DailyGoalReminder {

    static ArrayList<String> goals = new ArrayList<>();
    static ArrayList<Boolean> completed = new ArrayList<>();
    static String[] quotes = {
            "Push yourself, because no one else will do it for you.",
            "Success doesn’t just find you. You have to go out and get it.",
            "Small steps every day lead to big results.",
            "Your limitation—it’s only your imagination.",
            "Dream it. Believe it. Build it."
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Date & Time
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        int hour = now.getHour();

        // Greeting
        String greet = (hour < 12) ? "Good Morning!" : "Good Evening!";
        System.out.println("====================================");
        System.out.println("   Daily Goal Reminder Application  ");
        System.out.println(" " + greet);
        System.out.println(" Today: " + dtf.format(now));
        System.out.println("====================================");

        int choice;
        do {
            showMenu();
            System.out.print("Enter choice: ");
            while (!sc.hasNextInt()) {
                System.out.println("Please enter a number!");
                sc.next();
            }
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1: addGoal(sc); break;
                case 2: viewGoals(); break;
                case 3: markCompleted(sc); break;
                case 4: deleteGoal(sc); break;
                case 5: showProgress(); break;
                case 6: System.out.println("Stay motivated! Goodbye!"); break;
                default: System.out.println("Invalid choice, try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    // Show menu
    static void showMenu() {
        System.out.println("\n-------- MENU --------");
        System.out.println("1. Add a new goal");
        System.out.println("2. View today’s goals");
        System.out.println("3. Mark a goal as completed");
        System.out.println("4. Delete a goal");
        System.out.println("5. Show progress");
        System.out.println("6. Exit");
        System.out.println("----------------------");
    }

    // Add goal
    static void addGoal(Scanner sc) {
        System.out.print("Enter your goal: ");
        String goal = sc.nextLine().trim();
        if (!goal.isEmpty()) {
            goals.add(goal);
            completed.add(false);
            System.out.println("✅ Goal added: " + goal);
        } else {
            System.out.println("⚠️ Goal cannot be empty.");
        }
    }

    // View goals
    static void viewGoals() {
        if (goals.isEmpty()) {
            System.out.println("⚠️ No goals added yet.");
        } else {
            System.out.println("\n📌 Today's Goals:");
            for (int i = 0; i < goals.size(); i++) {
                String status = completed.get(i) ? "✓ Completed" : "❌ Not Done";
                System.out.println((i + 1) + ". " + goals.get(i) + " [" + status + "]");
            }
        }
    }

    // Mark goal as completed
    static void markCompleted(Scanner sc) {
        if (goals.isEmpty()) {
            System.out.println("⚠️ No goals to mark.");
            return;
        }
        viewGoals();
        System.out.print("Enter goal number to mark as completed: ");
        int num = sc.nextInt();
        if (num > 0 && num <= goals.size()) {
            completed.set(num - 1, true);
            System.out.println("🎉 Goal marked as completed: " + goals.get(num - 1));
            showQuote();
        } else {
            System.out.println("⚠️ Invalid goal number.");
        }
    }

    // Delete goal
    static void deleteGoal(Scanner sc) {
        if (goals.isEmpty()) {
            System.out.println("⚠️ No goals to delete.");
            return;
        }
        viewGoals();
        System.out.print("Enter goal number to delete: ");
        int num = sc.nextInt();
        if (num > 0 && num <= goals.size()) {
            System.out.println("🗑️ Deleted: " + goals.get(num - 1));
            goals.remove(num - 1);
            completed.remove(num - 1);
        } else {
            System.out.println("⚠️ Invalid goal number.");
        }
    }

    // Show progress
    static void showProgress() {
        if (goals.isEmpty()) {
            System.out.println("⚠️ No goals to track progress.");
            return;
        }
        int done = 0;
        for (boolean status : completed) {
            if (status) done++;
        }
        int total = goals.size();
        int percent = (done * 100) / total;
        System.out.println("📊 Progress: " + done + "/" + total + " goals completed (" + percent + "%)");
    }

    // Show random motivational quote
    static void showQuote() {
        Random rand = new Random();
        int idx = rand.nextInt(quotes.length);
        System.out.println("💡 Motivation: " + quotes[idx]);
    }
}
