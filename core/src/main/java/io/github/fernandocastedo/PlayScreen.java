package io.github.fernandocastedo;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.Game;

import io.github.fernandocastedo.Bike;

public class PlayScreen extends ScreenAdapter {
    private final SpriteBatch batch;
    private final Bike bike;
    private final Game game; // opcional, por si la pantalla necesita acceder al game

    // Constructor que acepta un Game (funciona con cualquier MyGdxGame que extienda Game)
    public PlayScreen(Game game) {
        this.game = game;
        batch = new SpriteBatch();
        bike = new Bike();
    }

    @Override
    public void render(float delta) {
        update(delta);

        Gdx.gl.glClearColor(0.1f, 0.1f, 0.1f, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        bike.render(batch);
        batch.end();
    }

    private void update(float dt) {
        float tiltInput = 0f;

        // Intentar leer acelerómetro (Android)
        float ax = Gdx.input.getAccelerometerX();
        float ay = Gdx.input.getAccelerometerY();
        boolean hasAccel = !(ax == 0f && ay == 0f);

        if (hasAccel) {
            // ajusta signo según orientación del dispositivo
            tiltInput = -ax;
        } else {
            // Fallback para PC
            if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) tiltInput = -1f;
            else if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) tiltInput = 1f;
            else tiltInput = 0f;
        }

        bike.update(dt, tiltInput);
    }

    @Override
    public void dispose() {
        batch.dispose();
        bike.dispose();
    }
}
