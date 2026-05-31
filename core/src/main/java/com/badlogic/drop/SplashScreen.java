package com.badlogic.drop;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;

public class SplashScreen implements Screen {

    final Drop game;
    private AssetManager assetManager;
    private Texture bmwTexture;
    private float elapsedTime = 0;
    private static final float SPLASH_DURATION = 3f;

    public SplashScreen(final Drop game) {
        this.game = game;
        assetManager = new AssetManager();
    }

    @Override
    public void show() {
        assetManager.load(AssetDescriptors.bmwTexture);
        assetManager.finishLoading();
        bmwTexture = assetManager.get(AssetDescriptors.bmwTexture);
    }

    @Override
    public void render(float delta) {
        elapsedTime += delta;

        ScreenUtils.clear(0, 0, 0, 1);

        game.viewport.apply();
        game.batch.setProjectionMatrix(game.viewport.getCamera().combined);

        game.batch.begin();
        float worldWidth = game.viewport.getWorldWidth();
        float worldHeight = game.viewport.getWorldHeight();
        float imageWidth = 3f;
        float imageHeight = 3f;
        float x = (worldWidth - imageWidth) / 2;
        float y = (worldHeight - imageHeight) / 2;
        game.batch.draw(bmwTexture, x, y, imageWidth, imageHeight);
        game.batch.end();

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
