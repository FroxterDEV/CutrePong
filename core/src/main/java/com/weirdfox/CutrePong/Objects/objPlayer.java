package com.weirdfox.CutrePong.Objects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class objPlayer {

    private final float HEIGHT = 64f;
    private final float SPD = 100f;

    public enum Type {PLAYER1, PLAYER2}
    private final Type type;
    private float x,y;

    public objPlayer(Type type, float x) {
        this.type = type;
        this.x = x;
        this.y = Gdx.graphics.getHeight()/2;
    }

    public void update(float delta) {

        float topLimit = Gdx.graphics.getHeight() - 18;
        float bottomLimit = 0;

        if(type == Type.PLAYER1){
            if(Gdx.input.isKeyPressed(Input.Keys.W)){y += SPD * delta;}
            if(Gdx.input.isKeyPressed(Input.Keys.S)){y -= SPD * delta;}
        }else if(type == Type.PLAYER2){
            if(Gdx.input.isKeyPressed(Input.Keys.UP)){y += SPD * delta;}
            if(Gdx.input.isKeyPressed(Input.Keys.DOWN)){y -= SPD * delta;}
        }

        if(y + HEIGHT > topLimit){y = topLimit - HEIGHT;}
        if(y < bottomLimit){y = bottomLimit;}
    }

    public void render(ShapeRenderer shape) {

        if(type == Type.PLAYER1){
            shape.rect(x,y, 8, HEIGHT);
        }else if(type == Type.PLAYER2){
            shape.rect(x,y,-8,HEIGHT);
        }
    }

    public float getX() { return x; }
    public float getY() { return y; }
}
