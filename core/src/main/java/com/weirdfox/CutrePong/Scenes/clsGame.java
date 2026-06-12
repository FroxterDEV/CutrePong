package com.weirdfox.CutrePong.Scenes;

import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.scenes.scene2d.*;
import com.badlogic.gdx.scenes.scene2d.ui.*;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.utils.Align;
import com.badlogic.gdx.utils.ScreenUtils;

import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.weirdfox.CutrePong.Objects.objBall;
import com.weirdfox.CutrePong.Objects.objPlayer;

public class clsGame implements Screen {

    final clsMainCutrePong game;

    SpriteBatch batch;
    ShapeRenderer renderer;
    Stage stage;
    Skin skin;

    objBall ball;
    objPlayer p1;
    objPlayer p2;

    int scoreP1 = 0;
    int scoreP2 = 0;

    boolean gameOver = false;
    boolean scoredThisFrame = false;

    Label lblScore;
    Label lblWinMessage;
    Dialog winDialog;

    public clsGame(final clsMainCutrePong game) {
        this.game = game;

        batch = new SpriteBatch();
        renderer = new ShapeRenderer();

        stage = new Stage(new ScreenViewport());
        Gdx.input.setInputProcessor(stage);

        skin = new Skin(Gdx.files.internal("skins/commodore64/skin/uiskin.json"));

        // ---------------- UI ----------------
        lblScore = new Label("0 - 0", skin);
        lblScore.setAlignment(Align.center);

        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(new Color(0.1f, 0.3f, 0.8f, 1f)); // azul bonito
        pixmap.fill();

        Texture texture = new Texture(pixmap);
        pixmap.dispose();

        TextureRegionDrawable background =
            new TextureRegionDrawable(new TextureRegion(texture));

        Label.LabelStyle style = new Label.LabelStyle(lblScore.getStyle());
        style.background = background;

        lblScore.setStyle(style);

        Table table = new Table();
        table.setFillParent(true);
        table.top();
        table.add(lblScore).expandX().fillX();

        stage.addActor(table);

        lblWinMessage = new Label("", skin);

        winDialog = new Dialog("", skin) {
            @Override
            protected void result(Object object) {
                game.setScreen(new clsGame(game));
            }
        };

        winDialog.getContentTable().add(lblWinMessage).width(250);
        winDialog.button("Again");

        // ---------------- GAME OBJECTS ----------------
        ball = new objBall(Gdx.graphics.getWidth() / 2f, Gdx.graphics.getHeight() / 2f);
        p1 = new objPlayer(objPlayer.Type.PLAYER1, 10);
        p2 = new objPlayer(objPlayer.Type.PLAYER2, Gdx.graphics.getWidth() - 10);
    }

    // ---------------- LIFECYCLE ----------------

    @Override
    public void show() {
        Gdx.graphics.setResizable(false);
    }

    @Override
    public void render(float delta) {

        ScreenUtils.clear(Color.BLACK);

        // UI SIEMPRE
        stage.act(delta);
        stage.draw();

        if (!gameOver) {

            ball.update(delta);
            p1.update(delta);
            p2.update(delta);

            ball.bounceOffPaddle(p1.getX(), p1.getY(), 8, 64);
            ball.bounceOffPaddle(p2.getX(), p2.getY(), 8, 64);

            float leftLimit = 0;
            float rightLimit = Gdx.graphics.getWidth();

            scoredThisFrame = false;

            // -------- SCORE LEFT --------
            if (ball.px - ball.br <= leftLimit && !scoredThisFrame) {
                scoreP2++;
                scoredThisFrame = true;
                ball.pointSound.play(0.5f);
                ball.resetPosition();
            }

            // -------- SCORE RIGHT --------
            if (ball.px + ball.br >= rightLimit && !scoredThisFrame) {
                scoreP1++;
                scoredThisFrame = true;
                ball.pointSound.play(0.5f);
                ball.resetPosition();
            }

            lblScore.setText(scoreP1 + " - " + scoreP2);

            // -------- WIN CONDITION --------
            if (scoreP1 >= 3 || scoreP2 >= 3) {

                gameOver = true;

                lblWinMessage.setText(
                    scoreP1 >= 3 ? "Player 1 wins!" : "Player 2 wins!"
                );

                winDialog.show(stage);
            }
        }

        // ---------------- DRAW GAME ----------------
            renderer.begin(ShapeRenderer.ShapeType.Filled);

            ball.render(renderer);
            p1.render(renderer);
            p2.render(renderer);

            renderer.end();
    }

    // ---------------- UNUSED ----------------
    @Override public void resize(int width, int height) {}
    @Override public void pause() { gameOver = true; }
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        stage.dispose();
        renderer.dispose();
        batch.dispose();
    }
}
