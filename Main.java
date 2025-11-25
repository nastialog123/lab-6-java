import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Translator tr = new Translator();
        System.out.println("Translator ready. Commands: add, show, tr, exit");

        while (true) {
            System.out.print("> ");
            String cmd = in.nextLine().trim();

            if (cmd.equalsIgnoreCase("add")) {
                System.out.print("english: ");
                String e = in.nextLine();
                System.out.print("ukrainian: ");
                String u = in.nextLine();
                tr.put(e, u);
                System.out.println("added.");

            } else if (cmd.equalsIgnoreCase("show")) {
                tr.list();

            } else if (cmd.equalsIgnoreCase("tr")) {
                System.out.print("phrase: ");
                String p = in.nextLine();
                System.out.println("→ " + tr.convert(p));

            } else if (cmd.equalsIgnoreCase("exit")) {
                break;

            } else {
                System.out.println("unknown command");
            }
        }

        System.out.println("program finished");
    }
}
