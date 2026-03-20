import java.util.Scanner;

public class Turtle {

    // Поле 5x5
    private static char[][] board = new char[5][5];

    private static final int UP = 0;
    private static final int RIGHT = 1;
    private static final int DOWN = 2;
    private static final int LEFT = 3;

    private static int direction = UP;

    private static final char UP_DIR = '^';
    private static final char DOWN_DIR = 'v';
    private static final char LEFT_DIR = '<';
    private static final char RIGHT_DIR = '>';

    private static int xCoord = 0;
    private static int yCoord = 0;

    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);

        initialize();
        System.out.println("Игра 'Черепашка' началась! Команды: move, turn left, turn right, print, quit.");
        printBoard();

        while (inp.hasNextLine()) {
            String command = inp.nextLine().toLowerCase();

            switch (command) {
                case "print":
                    printBoard();
                    break;
                case "move":
                    move();
                    printBoard();
                    break;
                case "turn left":
                    turnLeft();
                    updateTurtleIcon();
                    printBoard();
                    break;
                case "turn right":
                    turnRight();
                    updateTurtleIcon();
                    printBoard();
                    break;
                case "quit":
                    System.out.println("Пока!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Неизвестная команда. Попробуйте: move, turn left, turn right, print, quit.");
            }
        }
    }

    private static void printBoard() {
        System.out.println("---------");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static void updateTurtleIcon() {
        board[yCoord][xCoord] = getDirectionChar();
    }

    private static char getDirectionChar() {
        switch (direction) {
            case UP: return UP_DIR;
            case DOWN: return DOWN_DIR;
            case LEFT: return LEFT_DIR;
            case RIGHT: return RIGHT_DIR;
            default: return UP_DIR;
        }
    }

    private static void turnRight() {
        direction = (direction + 1) % 4;
    }

    private static void turnLeft() {
        direction = (direction + 3) % 4;
    }

    private static void move() {
        board[yCoord][xCoord] = '.';

        if (direction == UP && yCoord > 0) {
            yCoord -= 1;
        } else if (direction == DOWN && yCoord < 4) {
            yCoord += 1;
        } else if (direction == LEFT && xCoord > 0) {
            xCoord -= 1;
        } else if (direction == RIGHT && xCoord < 4) {
            xCoord += 1;
        } else {
            System.out.println("Ой! Там стена!");
        }

        updateTurtleIcon();
    }

    private static void initialize() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '.';
            }
        }

        xCoord = (int) (Math.random() * 5);
        yCoord = (int) (Math.random() * 5);
        direction = UP;
        board[yCoord][xCoord] = UP_DIR;
    }
}