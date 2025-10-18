package io.github.fernandocastedo;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;

public class Bike {
    private Texture texture;
    private float x, y;
    private float angle; // inclinación visual
    private float smooth = 0.1f; // suavizado de rotación
    private float sensitivity = 40f; // cuánto se inclina según el sensor
    private float maxAngle = 25f; // ángulo máximo de inclinación

    public Bike() {
        texture = new Texture("bike.png"); // asegúrate de poner esta imagen en core/assets
        x = 400;
        y = 150;
        angle = 0;
    }

    public void update(float dt, float tiltInput) {
        // Calcular ángulo objetivo
        float targetAngle = MathUtils.clamp(tiltInput * sensitivity, -maxAngle, maxAngle);

        // Suavizado (lerp)
        angle += (targetAngle - angle) * smooth;

        // Movimiento horizontal
        float speed = 150f;
        x += MathUtils.sinDeg(angle) * speed * dt;

        // Limitar dentro de la pantalla (ajusta 800 según tu viewport)
        x = MathUtils.clamp(x, 0, 800 - texture.getWidth());
    }

    public void render(SpriteBatch batch) {
        float originX = texture.getWidth() / 2f;
        float originY = texture.getHeight() / 2f;

        batch.draw(
            texture,
            x, y,
            originX, originY,
            texture.getWidth(), texture.getHeight(),
            1, 1,
            angle,
            0, 0,
            texture.getWidth(), texture.getHeight(),
            false, false
        );
    }

    public void dispose() {
        texture.dispose();
    }
}
