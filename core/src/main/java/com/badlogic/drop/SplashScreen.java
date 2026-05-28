package com.badlogic.drop;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;

public class SplashScreen implements Screen {

    final Drop game;
    private AssetManager assetManager;
    private Texture bmwTexture;
    private float elapsedTime = 0;
    private static final float SPLASH_DURATION = 3f; // 3 segundos

    public SplashScreen(final Drop game) {
        this.game = game;
        assetManager = new AssetManager();
    }

    @Override
    public void show() {
        // Cargar la textura de BMW
        assetManager.load(AssetDescriptors.bmwTexture);
        assetManager.finishLoading();
        bmwTexture = assetManager.get(AssetDescriptors.bmwTexture);
    }

    @Override
    public void render(float delta) {
        elapsedTime += delta;

        // Pantalla negra de fondo
        ScreenUtils.clear(0, 0, 0, 1);

        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        // Dibujar imagen de BMW centrada
        game.batch.begin();
        float worldWidth = game.viewport.getWorldWidth();
        float worldHeight = game.viewport.getWorldHeight();
        float imageWidth = 3f; // Ancho aproximado de la imagen en coordenadas del mundo
        float imageHeight = 3f; // Alto aproximado de la imagen
        float x = (worldWidth - imageWidth) / 2;
        float y = (worldHeight - imageHeight) / 2;
        game.batch.draw(bmwTexture, x, y, imageWidth, imageHeight);
        game.batch.end();

        // Si han pasado 3 segundos, ir al menú
        if (elapsedTime >= SPLASH_DURATION) {
            game.setScreen(new MainMenuScreen(game));
            dispose();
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
        assetManager.dispose();
    }
}
