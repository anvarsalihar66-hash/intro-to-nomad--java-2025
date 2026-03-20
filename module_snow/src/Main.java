import processing.core.PApplet;
public class Main extends PApplet{

    float x, y;
    float speed;
    float angle;
    float rotationSpeed;

    public static void main(String[] args) {
        PApplet.main("Main");
    }

    @Override
    public void settings(){
        size(800, 800);
    }

    @Override
    public void setup(){
        x = 800/2f;
        y = 0;
        speed = 1.5f;
        angle = PI/4;
        rotationSpeed = PI/16;

    }

    @Override
    public void draw(){
        background(0);
        stroke(255);
        pushMatrix();
        translate(x, y);
        rotate(angle);
        line(-20,0,20,0);
        line(0,-20, 0, 20);
        popMatrix();

        angle+=rotationSpeed;

        y+=speed;

    }
}