package com.badlogic.drop;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.scenes.scene2d.ui.Image;


/**
 * Una gota, un actor de tipus Image
 */
public class Droplet extends Image {

    /**
     * El constructor rep per paràmetre la textura de la gota, que es passa al constructor de
     * la sueprclasse Image. Estableix la posició inicial de la gota a la part superior de la pantalla
     * en una posició horitzontal aleatòria.
     * @param texture textura amb la imatge de la gota carregada
     */
    public Droplet(Texture texture) {
        super(texture);
        setPosition(MathUtils.random(0, 800-64), 480-64);
        setSize(64, 64);
    }


    /**
     * Actualitza la posició i estat de la gota
     * @param delta
     */
    @Override
    public void act(float delta) {
        super.act(delta);
    }

    /**
     * Comprova si la gota ha col·lisionat amb un actor (galleda, jugador, etc)
     * @param actor l'actor amb el qual comprovar la col·lisió
     * @return cert si hi ha col·lisió, fals en cas contrari
     */
    public boolean inBucket(Image actor) {
        // Calculem els rectangles de col·lisió dels dos objectes
        Rectangle rectangleDroplet = new Rectangle(getX(), getY(), getWidth(), getHeight());
        Rectangle rectangleActor = new Rectangle(actor.getX(), actor.getY(), actor.getWidth(), actor.getHeight());
        //El mètode overlaps indica si hi ha solapament entre els dos rectangles calculats
        return rectangleDroplet.overlaps(rectangleActor);
    }
}
