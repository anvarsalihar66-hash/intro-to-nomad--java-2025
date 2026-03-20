import processing.core.PApplet;

public class SnowSketch2 extends PApplet {

    // снежинка 1
    float x1, y1;
    float angle1 = 0;
    float rotationSpeed1;

    // снежинка 2
    float x2, y2;
    float angle2 = 0;
    float rotationSpeed2;

    @Override
    public void settings() {
        size(1000, 800);
    }

    @Override
    public void setup() {
        stroke(255);

        x1 = width * 0.3f;
        y1 = height / 2;
        rotationSpeed1 = 0.03f;

        x2 = width * 0.7f;
        y2 = height / 2;
        rotationSpeed2 = -0.05f;
    }

    @Override
    public void draw() {
        background(0);

        // вращение
        angle1 += rotationSpeed1;
        angle2 += rotationSpeed2;

        drawSnowflake(x1, y1, angle1);
        drawSnowflake(x2, y2, angle2);
    }

    void drawSnowflake(float x, float y, float angle) {
        pushMatrix();
        translate(x, y);
        rotate(angle);

        for (int i = 0; i < 6; i++) {
            line(0, 0, 20, 0);
            rotate(PI / 3);
        }

        popMatrix();
    }

    public static void main(String[] args) {
        PApplet.main("SnowSketch2");
    }
}
