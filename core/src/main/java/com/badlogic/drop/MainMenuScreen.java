package com.badlogic.drop;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.ScreenUtils;

public class MainMenuScreen implements Screen {

    final Drop game;
    private ShapeRenderer shapeRenderer;
    private Rectangle playButton;
    private Rectangle exitButton;

    public MainMenuScreen(final Drop game) {
        this.game = game;
        shapeRenderer = new ShapeRenderer();
        
        // Definir áreas de los botones (coordenadas en el sistema de viewport 8x5)
        playButton = new Rectangle(2, 2.5f, 4, 1);
        exitButton = new Rectangle(2, 1, 4, 1);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float delta) {
        ScreenUtils.clear(0, 0, 0.2f, 1);

        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        // Dibujar título
        game.batch.begin();
        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "DROP", 2.5f, 4.5f);
        game.batch.end();

        // Dibujar botones con ShapeRenderer
        shapeRenderer.setProjectionMatrix(game.viewport.getCamera().combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        
        // Botón Iniciar
        shapeRenderer.setColor(0.2f, 0.6f, 1f, 1f);
        shapeRenderer.rect(playButton.x, playButton.y, playButton.width, playButton.height);
        
        // Botón Salir
        shapeRenderer.setColor(1f, 0.3f, 0.3f, 1f);
        shapeRenderer.rect(exitButton.x, exitButton.y, exitButton.width, exitButton.height);
        
        shapeRenderer.end();

        // Dibujar texto de los botones (centrado y más grande)
        game.batch.begin();
        
        // Guardar escala actual
        float scaleX = game.font.getData().scaleX;
        float scaleY = game.font.getData().scaleY;
        
        // Aumentar escala del font
        game.font.getData().setScale(scaleX * 1.5f, scaleY * 1.5f);
        
        // Botón Iniciar Juego
        GlyphLayout layoutPlay = new GlyphLayout(game.font, "Iniciar Juego");
        float playX = playButton.x + (playButton.width - layoutPlay.width) / 2;
        float playY = playButton.y + (playButton.height + layoutPlay.height) / 2;
        game.font.setColor(Color.WHITE);
        game.font.draw(game.batch, "Iniciar Juego", playX, playY);
        
        // Botón Salir
        GlyphLayout layoutExit = new GlyphLayout(game.font, "Salir");
        float exitX = exitButton.x + (exitButton.width - layoutExit.width) / 2;
        float exitY = exitButton.y + (exitButton.height + layoutExit.height) / 2;
        game.font.draw(game.batch, "Salir", exitX, exitY);
        
        // Restaurar escala original
        game.font.getData().setScale(scaleX, scaleY);
        
        game.batch.end();

        // Detectar clics
        if (Gdx.input.isTouched()) {
            // Convertir coordenadas de pantalla a coordenadas del mundo
            Vector3 touchPos = new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0);
            game.viewport.unproject(touchPos);

            if (playButton.contains(touchPos.x, touchPos.y)) {
                game.setScreen(new GameScreen(game));
                dispose();
            } else if (exitButton.contains(touchPos.x, touchPos.y)) {
                Gdx.app.exit();
            }
        }
    }

    @Override
    public void resize(int width, int height) {
        game.viewport.update(width, height, true);
    }

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        shapeRenderer.dispose();
    }

}
