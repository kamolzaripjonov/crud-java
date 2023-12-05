import java.util.ArrayList;
import java.util.Scanner;

public class SimpleCRUD {
    static class User {
        String username;
        String password;

        User(String u, String p) {
            username = u;
            password = p;
        }

        @Override
        public String toString() {
            return "Username: " + username + ", Password: " + password;
        }
    }

    static ArrayList<User> users = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void create() {
        System.out.print("Username: ");
        String u = scanner.nextLine();
        System.out.print("Password: ");
        String p = scanner.nextLine();
        users.add(new User(u, p));
        System.out.println("User qo'shildi.");
    }

    public static void read() {
        if (users.isEmpty()) {
            System.out.println("Hech qanday user mavjud emas.");
            return;
        }
        for (int i = 0; i < users.size(); i++) {
            System.out.println(i + ": " + users.get(i));
        }
    }

    public static void update() {
        read();
        System.out.print("Qaysi user indeksini o'zgartirmoqchisiz? ");
        int i = Integer.parseInt(scanner.nextLine());
        if (i < 0 || i >= users.size()) {
            System.out.println("Noto'g'ri indeks.");
            return;
        }
        System.out.print("Yangi username: ");
        String u = scanner.nextLine();
        System.out.print("Yangi parol: ");
        String p = scanner.nextLine();
        users.set(i, new User(u, p));
        System.out.println("User yangilandi.");
    }

    public static void delete() {
        read();
        System.out.print("Qaysi user indeksini o'chirmoqchisiz? ");
        int i = Integer.parseInt(scanner.nextLine());
        if (i < 0 || i >= users.size()) {
            System.out.println("Noto'g'ri indeks.");
            return;
        }
        users.remove(i);
        System.out.println("User o'chirildi.");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Create\n2. Read\n3. Update\n4. Delete\n5. Exit");
            System.out.print("Tanlov: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1": create(); break;
                case "2": read(); break;
                case "3": update(); break;
                case "4": delete(); break;
                case "5":
                    System.out.println("Dasturdan chiqish.");
                    scanner.close();
                    return;

