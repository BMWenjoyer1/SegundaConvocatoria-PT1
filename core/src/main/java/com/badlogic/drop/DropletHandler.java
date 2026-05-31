package com.badlogic.drop;

import com.badlogic.gdx.assets.AssetManager;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Group;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.utils.TimeUtils;

import java.util.Iterator;


public class DropletHandler extends Group {
    private long lastDropletTime;
    private final long DROPLET_TIME_INTERVAL = 1000000000;
    private final Texture texture;
    private final Sound dropSound;
    private int dropsEscaped = 0;


    public DropletHandler(AssetManager assetManager) {
        texture = assetManager.get(AssetDescriptors.dropletTexture);
        dropSound = assetManager.get(AssetDescriptors.dropSound);
        lastDropletTime = TimeUtils.nanoTime();
        spawnDroplet();

    }


    @Override
    public void act(float delta) {
        super.act(delta);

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


    private void spawnDroplet() {
        if ( TimeUtils.nanoTime() - lastDropletTime > DROPLET_TIME_INTERVAL ){
            lastDropletTime = TimeUtils.nanoTime();
            Droplet droplet = new Droplet(texture);

            droplet.addAction(Actions.moveTo(droplet.getX(), 0,2));
            addActor(droplet);
        }
    }


    public int getEscapedDrops() {
        int escaped = dropsEscaped;
        dropsEscaped = 0;
        return escaped;
    }


    public boolean checkCollisionWithPlayer(Player player) {
        boolean result = false;

        Iterator<Actor> it = getChildren().iterator();

        while ( it.hasNext()) {
            Droplet droplet = (Droplet) it.next();
            if ( droplet.inBucket(player) ) {
                removeActor(droplet);
                result = true;
                dropSound.play();
            }
        }
        return result;
    }

}
