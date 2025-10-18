import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int step = 0;
        int sizeBoard = 5;
        Person person = new Person(sizeBoard);
        String castle = "\uD83C\uDFF0";
        int castleY = 1;
        Random random = new Random();
        int castleX = 1 + random.nextInt(sizeBoard);
        String[][] board = new String[sizeBoard][sizeBoard];
        for (int y = 1; y <= sizeBoard; y++) {
            for (int x = 1; x <= sizeBoard; x++) {
                board[y - 1][x - 1] = "  ";
            }
        }
        board[castleY - 1][castleX - 1] = castle;
        board[person.getY() - 1][person.getX() - 1] = person.getImage();
        int count_monster = sizeBoard * (sizeBoard - 3);
        Monster[] arrMonster = new Monster[count_monster];
        int count = 0;
        Monster monster;
        while (count < count_monster) {
            if (random.nextBoolean()) {
                monster = new Monster(sizeBoard);
            } else {
                monster = new BigMonster(sizeBoard);
            }
            if (board[monster.getY() - 1][monster.getX() - 1].equals("  ")){
                board[monster.getY() - 1][monster.getX() - 1] = monster.getImage();
                arrMonster[count] = monster;
                count++;
            }
        }
        System.out.println("Привет! Ты готов начать играть в игру? (Напиши: ДА или НЕТ)");
        Scanner scanner = new Scanner(System.in);
        String answer = scanner.nextLine();
        System.out.println("Ваш ответ:\t" + answer);
        switch (answer) {
            case "ДА":

                System.out.println("Выбери сложность игры (от 1 до 5):");
                int  difficultGame = scanner.nextInt();
                System.out.println("Выбранная сложность:\t" + difficultGame);
                System.out.println("Количество жизней:\t" + person.getLive());
                outputBoard(board, sizeBoard);
                while ((person.getLive() > 0) && !(castleX == person.getX() && castleY == person.getY())) {
                    System.out.println("Введите куда будет ходить персонаж (ход возможен только по вертикали и горизонтали на одну клетку;" +
                            "\nКоординаты персонажа - (x: " + person.getX() + ", y: " + person.getY() + "))");
                    int x = scanner.nextInt();
                    int y = scanner.nextInt();
                    if (person.isMoveCorrect(x, y)) {
                        String next = board[y - 1][x - 1];
                        if (next.equals("  ")) {
                            board[person.getY() - 1][person.getX() - 1] = "  ";
                            person.move(x, y);
                            board[person.getY() - 1][person.getX() - 1] = person.getImage();
                            step++;
                            System.out.println("Ход корректный; Новые координаты: " + person.getX() + ", " + person.getY() +
                                    "\nХод номер: " + step);
                            outputBoard(board, sizeBoard);
                        } else if (next.equals(castle)) {
                            System.out.println("Вы прошли игру!");
                            break;
                        } else {
                            for (Monster iMonster : arrMonster) {
                                if (iMonster.conflictPerson(x, y)) {
                                    if (iMonster.taskMonster(difficultGame)) {
                                        board[person.getY() - 1][person.getX() - 1] = "  ";
                                        person.move(x, y);
                                        board[person.getY() - 1][person.getX() - 1] = person.getImage();
                                        step++;
                                        System.out.println("Ход номер: " + step);
                                        outputBoard(board, sizeBoard);
                                    } else {
                                        person.decrementLives();}
                                }
                            }
                        }
                    } else {
                        System.out.println("Некорректный ход");
                    }
                    if (person.getLive() <= 0) {
                        System.out.println("Закончились жизни. Итог: вы проиграли :(");
                        break;
                    }
                }
                break;
            case "НЕТ":
                System.out.println("Жаль, приходи еще!");
                break;
            default:
                System.out.println("Данные введены некорректно");
        }
    }

    static void outputBoard(String[][] board, int sizeBoard) {
        String leftBlock = " | ";
        String rightBlock = " |";
        String leftWall = " + ——";
        String rightWall = " + ";
        for (String[] raw : board) {
            for (int i = 0; i < sizeBoard; i++) {
                System.out.print(leftWall);
            }
            System.out.println(rightWall);
            for (String col : raw) {
                System.out.print(leftBlock);
                System.out.print(col);
            }
            System.out.println(rightBlock);
        }
        for (int i = 0; i < sizeBoard; i++) {
            System.out.print(leftWall);
        }
        System.out.println(rightWall);
    }
}