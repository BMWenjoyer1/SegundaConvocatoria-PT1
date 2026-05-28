package com.badlogic.drop;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.TimeUtils;

import java.util.Iterator;

/**
 * Gestiona les gotes que van apareixent, caient i desapareixent. És un grup d'actors que
 * contindrà les gotes com a actors
 */
public class DropletHandler extends Group {
    private long lastDropletTime; // Temps en què s'h generat la darrera gota
    private final long DROPLET_TIME_INTERVAL = 1000000000; // Interval que transcorre entre gotes
    // La imatge de la gota
    private final Texture texture;
    // El so que fa quan es recull una gota amb la galleda
    private final Sound dropSound;
    private int dropsEscaped = 0; // Contador de gotas esquivadas

    /**
     * El constructor genera la primera gota i guarda l'instant de temps
     */
    public DropletHandler(AssetManager assetManager) {
        texture = assetManager.get(AssetDescriptors.dropletTexture);
        dropSound = assetManager.get(AssetDescriptors.dropSound);
        lastDropletTime = TimeUtils.nanoTime();
        spawnDroplet();

    }

    /**
     * Crea una gota si és necessari i compta les gotas esquivades
     * @param delta
     */
    @Override
    public void act(float delta) {
        super.act(delta);
        
        // Contar gotas que han arribat al fons (esquivadas)
        Iterator<Actor> it = getChildren().iterator();
        while (it.hasNext()) {
            Droplet droplet = (Droplet) it.next();
            if (droplet.getY() <= 0) {
                dropsEscaped++;
                removeActor(droplet);
            }
        }
        
        spawnDroplet();
    }

    /**
     * Comprova el tems transcorregut des de la darrera gota generada i si supera l'interval estblert
     * se'n genera una altra
     */
    private void spawnDroplet() {
        if ( TimeUtils.nanoTime() - lastDropletTime > DROPLET_TIME_INTERVAL ){
            lastDropletTime = TimeUtils.nanoTime();
            Droplet droplet = new Droplet(texture);
            // Afegim a la gota l'acció de desplaçar-se fins la part inferior de la pantalla
            // en dos segons
            droplet.addAction(Actions.moveTo(droplet.getX(), 0,2));
            //Afegim la gota  la llista d'actors del grup
            addActor(droplet);
        }
    }

    /**
     * Obté el nombre de gotas esquivades i reseteja el contador
     * @return nombre de gotas esquivades
     */
    public int getEscapedDrops() {
        int escaped = dropsEscaped;
        dropsEscaped = 0;
        return escaped;
    }

    /**
     * Comprova si alguna de les gotes ha col·lisionat amb el jugador
     * @param player el jugador
     * @return cert si alguna gota ha col·lisionat
     */
    public boolean checkCollisionWithPlayer(Player player) {
        boolean result = false;

        // Obtenim l'iterador que ens servirà per a recórrer els actors
        Iterator<Actor> it = getChildren().iterator();

        while ( it.hasNext()) {
            // Fem el cast d'actor a gota
            Droplet droplet = (Droplet) it.next();
            if ( droplet.inBucket(player) ) {
                // Si la gota ha col·lisionat amb el jugador eliminem la gota de la llista d'actors
                removeActor(droplet);
                result = true;
                // Reproduim el so
                dropSound.play();
            }
        }
        return result;
    }

}
