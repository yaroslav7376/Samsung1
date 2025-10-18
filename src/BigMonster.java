import java.util.Scanner;

public class BigMonster extends Monster {
    private String image = "\uD83D\uDC79";

    BigMonster(int sizeBoard) {
        super(sizeBoard);
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    @Override
    public boolean taskMonster(int key) {
        if (key == 1) {
            return taskMonster();
        } else {
            if (key == 2) {
                System.out.println("Решите задачу:");
                int x = r.nextInt(15);
                int y = r.nextInt(10);
                int z = r.nextInt(20);


                int trueAnswer = x * y - z;
                System.out.println("Реши уравнение: " + "x" + " * " + y + " - " + z + " = " + trueAnswer);
                Scanner sc = new Scanner(System.in);
                int ans = sc.nextInt();
                if (x == ans) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                }
                System.out.println("Ты проиграл эту битву!");
                return false;
            }
            else if (key == 3) {
                System.out.println("Решите задачу:");
                int x = r.nextInt(15);
                int y = r.nextInt(15);
                int z = r.nextInt(40);


                int trueAnswer = x * y - z;
                System.out.println("Реши уравнение: " + "x" + " * " + y + " - " + z + " = " + trueAnswer);
                Scanner sc = new Scanner(System.in);
                int ans = sc.nextInt();
                if (x == ans) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                }
                System.out.println("Ты проиграл эту битву!");
                return false;
            }
            else if (key == 4) {
                System.out.println("Решите задачу:");
                int x = r.nextInt(15);
                int y = r.nextInt(10);
                int z = r.nextInt(20);


                int trueAnswer = x * x * y - z;
                System.out.println("Реши уравнение: " + "x**2" + " * " + y + " - " + z + " = " + trueAnswer);
                Scanner sc = new Scanner(System.in);
                int ans = sc.nextInt();
                if (x == ans) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                }
                System.out.println("Ты проиграл эту битву!");
                return false;
            }
            else {
                System.out.println("Решите задачу:");
                int x = r.nextInt(15);
                int y = r.nextInt(10);
                int z = r.nextInt(50);


                int trueAnswer = x * x + y * x - z;
                System.out.println("Реши уравнение: " + "x**2" + " + " + y + " * x" + " - " + z + " = " + trueAnswer);
                Scanner sc = new Scanner(System.in);
                int ans = sc.nextInt();
                if (x == ans) {
                    System.out.println("Верно! Ты победил монстра");
                    return true;
                }
                System.out.println("Ты проиграл эту битву!");
                return false;
            }
        }
    }

    public boolean taskMonster() {
        return super.taskMonster(0);
    }
}