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

    int lives = 3; // Sistema de vides
    int score = 0; // Puntuació

    public GameScreen(final Drop game) {
        this.game = game;
        font = new BitmapFont();

        OrthographicCamera camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 480);
        // Creem l'escena amb un viewport equivalent a la càmera sencera
        stage = new Stage(new FitViewport(800, 480, camera)) ;
    }

    @Override
    public void show() {
        // Carreguem els assets
        loadAssets();

        // load the drop sound effect and the rain background "music"

        rainMusic = assetManager.get(AssetDescriptors.rainMusic);
        rainMusic.setLooping(true);

        // Generar font bold per a la puntuació
        try {
            generator = new FreeTypeFontGenerator(Gdx.files.internal("Roboto-Italic-VariableFont_wdth,wght.ttf"));
            FreeTypeFontGenerator.FreeTypeFontParameter parameter = new FreeTypeFontGenerator.FreeTypeFontParameter();
            parameter.size = 50;
            parameter.borderWidth = 2;
            parameter.borderColor = com.badlogic.gdx.graphics.Color.BLACK;
            scoreBoldFont = generator.generateFont(parameter);
        } catch (Exception e) {
            // Si no encontra la font, usar la default escalada
            scoreBoldFont = new BitmapFont();
            scoreBoldFont.getData().setScale(1.5f);
        }

        // Creem el grup d'actors que gestionarà les gotes
        raindrops = new DropletHandler(assetManager);

        // Creem el jugador (personatge que esquiva)
        player = new Player(assetManager.get(AssetDescriptors.bucketTexture));

        // Carregam la textura del corazón
        heartTexture = assetManager.get(AssetDescriptors.heartTexture);

        // Carregam el so de col·lisió
        collisionSound = assetManager.get(AssetDescriptors.collisionSound);

        // Afegim els actors a l'escena
        stage.addActor(raindrops);
        stage.addActor(player);

        //Assignem com a gestor d'entrada una instància de la classe InputHandler
        Gdx.input.setInputProcessor(new InputHandler(this));

        // start the playback of the background music
        // when the screen is shown
        rainMusic.play();
    }

    @Override
    public void render(float delta) {
        // Esperem a que estiguin carregats els assets
        while ( !assetManager.update() ) {
            assetManager.getProgress();
        }

        rainMusic = assetManager.get(AssetDescriptors.rainMusic);
        fons = assetManager.get(AssetDescriptors.background);

        ScreenUtils.clear(0, 0, 0.2f, 1);

        // Comprovem si alguna gota ha col·lisionat amb el jugador
        if ( raindrops.checkCollisionWithPlayer(player) ) {
            lives--;
            // Reproduim el so de col·lisió
            collisionSound.play();
            // Si no queden vides, finalitzem la partida
            if (lives <= 0) {
                game.setScreen(new MainMenuScreen(game));
            }
        }
        
        // Sumem la puntuació per les gotas esquivades
        score += raindrops.getEscapedDrops();

        stage.act(delta);
        
        // Mostrem el fons i els efectes de text
        stage.getBatch().begin();
        stage.getBatch().draw(fons ,0,0);

        // Mostram la puntuació amb la font bold
        scoreBoldFont.setColor(com.badlogic.gdx.graphics.Color.WHITE);
        scoreBoldFont.draw(stage.getBatch(), "Score: " + score, 10, 460);

        // Mostrem les vides amb els corazons
        float heartX = 800 - 20 - (lives * 30);
        for (int i = 0; i < lives; i++) {
            stage.getBatch().draw(heartTexture, heartX + (i * 30), 460 - 30, 30, 30);
        }

        stage.getBatch().end();

        // A continuació dibuixem l'escena, el mètode draw cridarà als mètodes draw de tots els actors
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
