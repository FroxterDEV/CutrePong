package com.weirdfox.CutrePong.Scenes;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Dialog;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Logger;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import static com.badlogic.gdx.utils.Logger.*;

public class clsMainMenuScreen implements Screen {
    clsMainCutrePong game;
    private Stage stage;
    private Skin skin;
    private Table table;

    private Label pressAnyKey;
    private float blinkTimer = 0f;
    private boolean visible = true;

    private Dialog startDialog;
    private Dialog maxScoreDialog;

    public clsMainMenuScreen(final clsMainCutrePong game) {
        this.game = game;

        stage = new Stage(new ScreenViewport());

        skin = new Skin(Gdx.files.internal("skins/commodore64/skin/uiskin.json"));

        pressAnyKey = new Label("Press any key to start..", skin);
        pressAnyKey.setFontScale(0.75f);

        table = new Table();
        table.setFillParent(true);
        table.top();

        Label title = new Label("Cutre Pong", skin);
        title.setFontScale(1.25f);

        Label exit = new Label("Press ESC to exit", skin);
        exit.setFontScale(0.75f);

        // Dialog for the player to confirm that they want to start the game
        Label lblDialog = new Label("Player 1 at the left moves with keys W and S\n\nPlayer 2 at the right moves with keys UP and DOWN", skin);
        lblDialog.setWrap(true);

        startDialog = new Dialog("Before starting..", skin){
            @Override
            protected void result(Object object) {
                if(object.equals(true)){
                    maxScoreDialog.show(stage);
                }
            }
        };
        startDialog.setMovable(false);

        startDialog.getContentTable().add(lblDialog).width(250);
        startDialog.button("OK", true);
        startDialog.layout();

        // Dialog for the player to set the maximum score
        Label maxScore = new Label("The player that gets a score of 3 wins the game", skin);
        maxScore.setWrap(true);

        maxScoreDialog = new Dialog("Before starting..", skin){
            @Override
            protected void result(Object object) {
                if(object.equals(true)){
                    game.setScreen(new clsGame(game));
                }
            }
        };
        maxScoreDialog.setMovable(false);

        maxScoreDialog.getContentTable().add(maxScore).width(250);
        maxScoreDialog.button("OK", true);
        maxScoreDialog.layout();

        table.add(title).padTop(60);
        table.row();
        table.add(pressAnyKey).expand().center();
        table.row();
        table.add(exit);

        stage.addActor(table);
    }

    @Override
    public void show() {Gdx.graphics.setResizable(false);Gdx.input.setInputProcessor(stage);}

    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK);

        blinkTimer += delta;

        if(blinkTimer > 0.5f){
            visible = !visible;
            pressAnyKey.setVisible(visible);
            blinkTimer = 0;
        }

        stage.act(delta);
        stage.draw();

        if(Gdx.input.isKeyJustPressed(Input.Keys.ANY_KEY)){
            startDialog.show(stage);
        }

        if(Gdx.input.isKeyJustPressed(Input.Keys.ESCAPE)){
            Gdx.app.exit();
        }
    }

    @Override
    public void resize(int width, int height) {stage.getViewport().update(width, height, true);}

    @Override
    public void pause() {

    }

    @Override
    public void resume() {

    }

    @Override
    public void hide() {

    }

    @Override
    public void dispose() {
        stage.dispose();
        skin.dispose();
    }
}
