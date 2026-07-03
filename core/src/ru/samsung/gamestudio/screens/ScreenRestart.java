package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.gdx.utils.ScreenUtils;

import ru.samsung.gamestudio.components.MovingBackground;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenRestart implements Screen {

    MyGdxGame myGdxGame;

    MovingBackground background;
    TextButton buttonRestart;
    TextButton buttonMenu;

    BitmapFont scoreFont;

    int gamePoints;
    int highScore;

    Preferences prefs;

    public ScreenRestart(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        prefs = Gdx.app.getPreferences("FlappySettings");
        highScore = prefs.getInteger("highScore", 0);

        scoreFont = new BitmapFont();
        scoreFont.getData().scale(4f);
        scoreFont.setColor(Color.WHITE);

        // Кнопки остаются на высоте 400
        buttonRestart = new TextButton(100, 400, "Restart");
        buttonMenu = new TextButton(720, 400, "Menu");
        background = new MovingBackground("backgrounds/restart_bg.png");
    }

    @Override
    public void show() {
        if (gamePoints > highScore) {
            highScore = gamePoints;
            prefs.putInteger("highScore", highScore);
            prefs.flush();
        }
    }

    @Override
    public void render(float delta) {
        if (Gdx.input.justTouched()) {
            Vector3 touch = myGdxGame.camera.unproject(
                    new Vector3(Gdx.input.getX(), Gdx.input.getY(), 0)
            );

            if (buttonRestart.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenGame);
            }

            if (buttonMenu.isHit((int) touch.x, (int) touch.y)) {
                myGdxGame.setScreen(myGdxGame.screenMenu);
            }
        }

        ScreenUtils.clear(1, 0, 0, 1);
        myGdxGame.camera.update();
        myGdxGame.batch.setProjectionMatrix(myGdxGame.camera.combined);
        myGdxGame.batch.begin();

        background.draw(myGdxGame.batch);
        buttonRestart.draw(myGdxGame.batch);
        buttonMenu.draw(myGdxGame.batch);

        // Опустили текст ниже кнопок под координату y = 400
        // Текст Score теперь на высоте 150, а Best — на высоте 80
        scoreFont.draw(myGdxGame.batch, "Score: " + gamePoints, 100, 150);
        scoreFont.draw(myGdxGame.batch, "Best: " + highScore, 100, 80);

        myGdxGame.batch.end();
    }

    @Override
    public void resize(int width, int height) {}

    @Override
    public void pause() {}

    @Override
    public void resume() {}

    @Override
    public void hide() {}

    @Override
    public void dispose() {
        background.dispose();
        buttonRestart.dispose();
        buttonMenu.dispose();
        scoreFont.dispose();
    }
}
