package com.badlogic.drop;

import com.badlogic.gdx.Gdx;

import com.badlogic.gdx.Screen;
import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Music;
import com.badlogic.gdx.audio.Sound;

import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;

import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.Stage;

import com.badlogic.gdx.utils.ScreenUtils;

import com.badlogic.gdx.utils.viewport.FitViewport;


public class GameScreen implements Screen {
    final Drop game;
    final Stage stage;
    final AssetManager assetManager = new AssetManager();

    BitmapFont font;
    BitmapFont scoreBoldFont;
    Music rainMusic;
    Player player;
    Texture fons;
    Texture heartTexture;
    DropletHandler raindrops;
    Sound collisionSound;
    FreeTypeFontGenerator generator;

    int lives = 3;
    int score = 0;

    public GameScreen(final Drop game) {
        this.game = game;
        font = new BitmapFont();

        OrthographicCamera camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        stage = new Stage(new FitViewport(800, 480, camera)) ;
    }

    @Override
    public void show() {
        loadAssets();

        rainMusic = assetManager.get(AssetDescriptors.rainMusic);
        rainMusic.setLooping(true);

        try {
            generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto-Italic-VariableFont_wdth,wght.ttf"));
            FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
            parameter.size = 50;
            parameter.borderWidth = 2;
            parameter.borderColor = com.badlogic.gdx.graphics.Color.BLACK;
            scoreBoldFont = generator.generateFont(parameter);
        } catch (Exception e) {
            scoreBoldFont = new BitmapFont();
            scoreBoldFont.getData().setScale(1.5f);
        }

        raindrops = new DropletHandler(assetManager);

        player = new Player(assetManager.get(AssetDescriptors.bucketTexture));

        heartTexture = assetManager.get(AssetDescriptors.heartTexture);

        collisionSound = assetManager.get(AssetDescriptors.collisionSound);

        stage.addActor(raindrops);
        stage.addActor(player);

        Gdx.input.setInputProcessor(new InputHandler(this));

        rainMusic.play();
    }

    @Override
    public void render(float delta) {
        while ( !assetManager.update() ) {
            assetManager.getProgress();
        }

        rainMusic = assetManager.get(AssetDescriptors.rainMusic);
        fons = assetManager.get(AssetDescriptors.background);

        ScreenUtils.clear(0, 0, 0.2f, 1);

        if ( raindrops.checkCollisionWithPlayer(player) ) {
            lives--;
            collisionSound.play();
            if (lives <= 0) {
                game.setScreen(new MainMenuScreen(game));
            }
        }

        score += raindrops.getEscapedDrops();

        stage.act(delta);

        stage.getBatch().begin();
        stage.getBatch().draw(fons ,0,0);

        scoreBoldFont.setColor(com.badlogic.gdx.graphics.Color.WHITE);
        scoreBoldFont.draw(stage.getBatch(), "Score: " + score, 10, 460);

        float heartX = 800 - 20 - (lives * 30);
        for (int i = 0; i < lives; i++) {
            stage.getBatch().draw(heartTexture, heartX + (i * 30), 460 - 30, 30, 30);
        }

        stage.getBatch().end();

        stage.draw();
    }

    private void loadAssets() {
        assetManager.load(AssetDescriptors.bucketTexture);
        assetManager.load(AssetDescriptors.dropletTexture);
        assetManager.load(AssetDescriptors.background);
        assetManager.load(AssetDescriptors.dropSound);
        assetManager.load(AssetDescriptors.rainMusic);
        assetManager.load(AssetDescriptors.heartTexture);
        assetManager.load(AssetDescriptors.collisionSound);
        assetManager.finishLoading();
    }

    @Override
    public void resize(int width, int height) {
        game.viewport.update(width, height, true);
    }

    @Override
    public void hide() {
    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void dispose() {
        assetManager.dispose();
        if (scoreBoldFont != null) {
            scoreBoldFont.dispose();
        }
        if (generator != null) {
            generator.dispose();
        }
    }
}
