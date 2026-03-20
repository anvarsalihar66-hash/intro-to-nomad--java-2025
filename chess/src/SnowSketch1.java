import processing.core.PApplet;

public class SnowSketch1 extends PApplet {

    Snowflake snow1;
    Snowflake snow2;

    @Override
    public void settings() {
        size(1000, 800);
    }

    @Override
    public void setup() {
        textAlign(CENTER, CENTER);
        textSize(60);

        snow1 = new Snowflake(
                this,
                random(width),
                random(-400, 0),
                random(1.5f, 3.5f),
                random(-0.05f, 0.05f),
                "*"
        );

        snow2 = new Snowflake(
                this,
                random(width),
                random(-400, 0),
                random(1.5f, 3.5f),
                random(-0.05f, 0.05f),
                "*"
        );
    }

    @Override
    public void draw() {
        background(0);

        float floorY = height - 20;

        stroke(255);
        line(0, floorY, width, floorY);

        drawSnowflake(snow1, floorY);
        drawSnowflake(snow2, floorY);
    }

    void drawSnowflake(Snowflake s, float floorY) {
        s.update(floorY);

        pushMatrix();
        translate(s.x, s.y);
        rotate(s.angle);

        stroke(s.r, s.g, s.b);
        for (int i = 0; i < 6; i++) {
            line(0, 0, 15, 0);
            rotate(PI / 3);
        }

        popMatrix();
    }

    public static void main(String[] args) {
        PApplet.main("SnowSketch1");
    }
}
