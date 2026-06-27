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

    // Заменяем сложный PointCounter на простой и послушный BitmapFont
    BitmapFont scoreFont;

    int gamePoints;
    int highScore;

    Preferences prefs;

    public ScreenRestart(MyGdxGame myGdxGame) {
        this.myGdxGame = myGdxGame;

        prefs = Gdx.app.getPreferences("FlappySettings");
        highScore = prefs.getInteger("highScore", 0);

        // Создаем и настраиваем крупный белый шрифт для вывода очков
        scoreFont = new BitmapFont();
        scoreFont.getData().scale(4f); // Увеличиваем размер текста
        scoreFont.setColor(Color.WHITE);

        // Кнопки остаются на своих местах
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

        // Выводим текст в левой части экрана (x = 100), высоко над кнопкой Restart (y = 650 и y = 570)
        // Теперь надписи "Score" и "Best" будут со 100% гарантией стоять там, где мы указали!
        scoreFont.draw(myGdxGame.batch, "Score: " + gamePoints, 100, 650);
        scoreFont.draw(myGdxGame.batch, "Best: " + highScore, 100, 570);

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
        scoreFont.dispose(); // Очищаем память от шрифта
    }
}
