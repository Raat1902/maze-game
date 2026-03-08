import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
        int width = 21;
        int height = 11;

        Maze maze = new Maze(width, height);
        maze.generate();

        Solver solver = new Solver();
        solver.solve(maze);

        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        while (true) {
            System.out.println("\n--- Maze Game ---");
            maze.display();
            System.out.print("\n[S]olve again | [Q]uit : ");

            String line = readLine(in);
            if (line == null) {
                System.out.println("\nGoodbye!");
                return;
            }

            String choice = line.trim().toLowerCase();

            if (choice.equals("q")) {
                System.out.println("Goodbye!");
                return;
            }

            if (choice.equals("s")) {
                solver.solve(maze);
            }
        }
    }

    private static String readLine(BufferedReader in) {
        try {
            return in.readLine();
        } catch (Exception e) {
            return null;
        }
    }
}
