package com.weirdfox.CutrePong.Objects;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.MathUtils;
import com.weirdfox.CutrePong.Scenes.clsGame;

public class objBall {
    public float px, py;

    public float br, spd, dirX, dirY;

    public Sound collisionSound;
    public Sound pointSound;


    public objBall(float x, float y){
        this.px = x;
        this.py = y;

        this.spd = 200f;

        this.br = Gdx.graphics.getDensity() * 8;

        dirX = MathUtils.randomBoolean() ? 1 : -1;
        dirY = MathUtils.random(-0.5f, 0.5f);

        collisionSound = Gdx.app.getAudio().newSound(Gdx.files.internal("sounds/Collision.ogg"));
        pointSound = Gdx.app.getAudio().newSound(Gdx.files.internal("sounds/Point.ogg"));
    }

    public void update(float delta){
        px += dirX * spd * delta;
        py += dirY * spd * delta;

        float topLimit = Gdx.graphics.getHeight() - 18;
        float bottomLimit = 0;

        if(py - br <= bottomLimit){
            collisionSound.play(0.5f);
            py = bottomLimit + br;
            dirY *= -1;
        }

        if(py + br >= topLimit){
            collisionSound.play(0.5f);
            py = topLimit - br;
            dirY *= -1;
        }
    }

    public void render(ShapeRenderer shape){
        shape.circle(px, py, br, 8);
    }

    public boolean hitPaddle(float px, float py, float pw, float ph){
        return this.px - br < px + pw &&
            this.px + br > px &&
            this.py - br < py + ph &&
            this.py + br > py;
    }

    public void bounceOffPaddle(float paddleX, float paddleY, float paddleW, float paddleH) {

        if (hitPaddle(paddleX, paddleY, paddleW, paddleH)) {

            collisionSound.play(0.5f);

            if (dirX < 0) {
                px = paddleX + paddleW + br;
            } else {
                px = paddleX - br;
            }

            dirX *= -1;

            float impact = (py - (paddleY + paddleH / 2f)) / (paddleH / 2f);
            dirY = MathUtils.clamp(impact, -1f, 1f);
        }
    }

    public void resetPosition(){
        px = Gdx.graphics.getWidth() / 2f;
        py = Gdx.graphics.getHeight() / 2f;

        dirX = MathUtils.randomBoolean() ? 1 : -1;
        dirY = MathUtils.random(-0.5f, 0.5f);
    }

}
