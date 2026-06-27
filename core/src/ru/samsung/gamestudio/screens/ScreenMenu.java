package ru.samsung.gamestudio.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.math.Vector3;
import ru.samsung.gamestudio.MyGdxGame;
import ru.samsung.gamestudio.components.TextButton;

public class ScreenMenu implements Screen {

    private final MyGdxGame game;
    private final Texture background;

    private final TextButton buttonStart;
    private final TextButton buttonExit;

    private final Vector3 touchVector;

    public ScreenMenu(MyGdxGame game) {
        this.game = game;
        this.background = new Texture("backgrounds/restart_bg.png");
        this.touchVector = new Vector3();

        // Создаем кнопку запуска игры по центру с английским текстом
        this.buttonStart = new TextButton(
                MyGdxGame.SCR_WIDTH / 2 - 230, 400,
                "START"
        );

        // Создаем кнопку выхода по центру с английским текстом
        this.buttonExit = new TextButton(
                MyGdxGame.SCR_WIDTH / 2 - 230, 200,
                "EXIT"
        );
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float delta) {
        // Проверка нажатий пользователя
        if (Gdx.input.justTouched()) {
            game.camera.unproject(touchVector.set(Gdx.input.getX(), Gdx.input.getY(), 0));

            // Проверяем попадание по кнопке START
            if (buttonStart.isHit((int) touchVector.x, (int) touchVector.y)) {
                game.setScreen(game.screenGame);
            }

            // Проверяем попадание по кнопке EXIT
            if (buttonExit.isHit((int) touchVector.x, (int) touchVector.y)) {
                Gdx.app.exit();
            }
        }

        // Отрисовка графических элементов
        game.camera.update();
        game.batch.setProjectionMatrix(game.camera.combined);

        game.batch.begin();
        // Рисуем задний фон игры
        game.batch.draw(background, 0, 0, MyGdxGame.SCR_WIDTH, MyGdxGame.SCR_HEIGHT);

        // Рисуем кнопки поверх фона
        buttonStart.draw(game.batch);
        buttonExit.draw(game.batch);
        game.batch.end();
    }

    @Override
    public void resize(int width, int height) {
    }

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
        // Освобождаем оперативную и видеопамять от ресурсов
        background.dispose();
        buttonStart.dispose();
        buttonExit.dispose();
    }
}
