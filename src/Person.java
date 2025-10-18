import java.util.Random;

public class Person {
    private int x, y;
    private String image = "\uD83E\uDDD9\u200D";
    private int live = 3;
    Random r = new Random();

    Person() {
        x = 1;
        y = 1;
    }

    Person(int size) {
        this.y = size;
        int n = r.nextInt(size);
        this.x = n == 0 ? 1 : n;
    }

    Person(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return x;
    }
    public int getY() {
        return y;
    }
    public int getLive() {
        return live;
    }
    public String getImage(){
        return image;
    }

    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public boolean isMoveCorrect(int x, int y) {
        return this.x == x && Math.abs(this.y - y) == 1 || this.y == y && Math.abs(this.x - x) == 1;
    }

    public void decrementLives(){
        if (this.live < 0) {
            live = 0;
        }
        else{
            this.live--;
        }
    }

    public void setImage(String image) {
        this.image = image;
    }
}