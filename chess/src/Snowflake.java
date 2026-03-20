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
        }
    }
}