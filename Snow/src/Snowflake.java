import processing.core.PApplet;

public class Snowflake {
    PApplet app;

    float x;
    float y;
    float speed;
    float angle;
    float rotationSpeed;
    String text;
    boolean touchedFloor = false;
    int r, g, b;

    public Snowflake(PApplet app, float x, float y, float speed, float rotationSpeed, String text) {
        this.app = app;
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.rotationSpeed = rotationSpeed;
        this.text = text;

        this.angle = 0;

        this.r = 255;
        this.g = 255;
        this.b = 255;
    }

    public void update(float floorY) {
        if (!touchedFloor) {
            y += speed;
            angle += rotationSpeed;

            if (y >= floorY) {
                touchedFloor = true;

                // Случайный новый цвет при касании
                r = (int) app.random(255);
                g = (int) app.random(255);
                b = (int) app.random(255);
            }
//        } else {
//            reset();  // после изменения цвета — создать новую снежинку
//        }
        }

//    public void reset() {
//        y = app.random(-400, -50);
//        x = app.random(app.width);
//        speed = app.random(1.5f, 3.5f);
//        rotationSpeed = app.random(-0.05f, 0.05f);
//        angle = 0;
//        touchedFloor = false;
//
//
//        r = 255;
//        g = 255;
//        b = 255;
//    }
    }
}
