package com.badlogic.drop;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.Image;


public class Player extends Image {


    public Player(Texture texture) {
        super(texture);
        setPosition(800 / 2 - 100 / 2, 0);
        setSize(100, 100);
    }
}
