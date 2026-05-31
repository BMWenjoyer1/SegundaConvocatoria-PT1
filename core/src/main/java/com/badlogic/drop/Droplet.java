package com.badlogic.drop;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;


public class Droplet extends Image {


    public Droplet(Texture texture) {
        super(texture);
        setPosition(MathUtils.random(0, 800-64), 480-64);
        setSize(64, 64);
    }


    @Override
    public void act(float delta) {
        super.act(delta);
    }


    public boolean inBucket(Image actor) {
        Rectangle rectangleDroplet = new Rectangle(getX(), getY(), getWidth(), getHeight());
        Rectangle rectangleActor = new Rectangle(actor.getX(), actor.getY(), actor.getWidth(), actor.getHeight());
        return rectangleDroplet.overlaps(rectangleActor);
    }
}
