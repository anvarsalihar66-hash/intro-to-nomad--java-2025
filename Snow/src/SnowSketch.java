import processing.core.PApplet;
import java.util.ArrayList;

public class SnowSketch extends PApplet {

    ArrayList<Snowflake> snowflakes = new ArrayList<>();

    @Override
    public void settings() {
        size(1000, 800);
    }

    @Override
    public void setup() {
        textAlign(CENTER, CENTER);
        textSize(60);

        for (int i = 0; i < 40; i++) {
            snowflakes.add(new Snowflake(
                    this,
                    random(width),
                    random(-600, 0),
                    random(1.5f, 3.5f),
                    random(-0.05f, 0.05f),
                    "*"
            ));
        }
    }

    @Override
    public void draw() {
        background(0);

        float floorY = height - 20;

        stroke(255);
        line(0, floorY, width, floorY);

        for (Snowflake s : snowflakes) {
            s.update(floorY);

            pushMatrix();
            translate(s.x, s.y);
            rotate(s.angle);

            fill(s.r, s.g, s.b);
            stroke(s.r, s.g, s.b);
            for (int i = 0; i < 6; i++) {
                line(0, 0, 15, 0);
                rotate(PI / 3);
            }


            popMatrix();
        }
    }

    public static void main(String[] args) {
        PApplet.main("SnowSketch");
    }
}
