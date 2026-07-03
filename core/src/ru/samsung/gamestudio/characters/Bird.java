package ru.samsung.gamestudio.characters;

import static ru.samsung.gamestudio.MyGdxGame.SCR_HEIGHT;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;

public class Bird {

    // Сделали координаты публичными, чтобы ScreenGame мог проверять столкновения
    public int x, y;
    public int width, height;

    int speed;
    int jumpHeight;
    final int maxHeightOfJump = 100;
    boolean jump = true;

    int frameCounter;
    Texture[] framesArray;

    // --- ПЕРЕМЕННЫЕ ДЛЯ МЕХАНИКИ ЖИЗНЕЙ ---
    private int lives = 3; // Изначально 3 жизни
    private float invulnerabilityTimer = 0; // Таймер бессмертия после удара

    public Bird(int x, int y, int speed, int width, int height) {
        this.x = x;
        this.y = y;
        this.speed = speed;
        this.width = width;
        this.height = height;
        frameCounter = 0;

        framesArray = new Texture[]{
                new Texture("birdTiles/bird0.png"),
                new Texture("birdTiles/bird1.png"),
                new Texture("birdTiles/bird2.png"),
                new Texture("birdTiles/bird1.png"),
        };
    }

    public void setY(int y) {
        this.y = y;
        this.lives = 3; // Сбрасываем жизни до 3 при перезапуске игры
        this.invulnerabilityTimer = 0; // Сбрасываем таймер бессмертия
    }

    public void onClick() {
        jump = true;
        jumpHeight = maxHeightOfJump + y;
    }

    public void fly() {
        if (y >= jumpHeight) {
            jump = false;
        }

        if (jump) {
            y += speed;
        } else {
            y -= speed;
        }

        // Уменьшаем таймер неуязвимости со временем (Gdx.graphics.getDeltaTime() считает секунды)
        if (invulnerabilityTimer > 0) {
            invulnerabilityTimer -= com.badlogic.gdx.Gdx.graphics.getDeltaTime();
        }
    }

    public boolean isInField() {
        // Птичка проигрывает, только если полностью улетела за экран и у неё кончились жизни
        if (y + height < 0 || y > SCR_HEIGHT) {
            lives = 0;
            return false;
        }
        return true;
    }

    // Метод получения урона. Возвращает true, если жизни кончились и это геймовер
    public boolean takeDamage() {
        if (invulnerabilityTimer <= 0) {
            lives--;
            invulnerabilityTimer = 1.5f; // 1.5 секунды неуязвимости после удара
        }
        return lives <= 0;
    }

    // Получить текущее количество жизней для отрисовки на экране
    public int getLives() {
        return lives;
    }

    public void draw(Batch batch) {
        // Если птичка получила урон и неуязвима — делаем её полупрозрачной (эффект мигания)
        if (invulnerabilityTimer > 0) {
            batch.setColor(1, 1, 1, 0.5f); // 50% прозрачности
        } else {
            batch.setColor(1, 1, 1, 1f); // Полная яркость
        }

        int frameMultiplier = 10;
        batch.draw(framesArray[frameCounter / frameMultiplier], x, y, width, height);
        if (frameCounter++ == framesArray.length * frameMultiplier - 1) frameCounter = 0;

        // Возвращаем стандартный цвет отображения для остальных элементов игры
        batch.setColor(1, 1, 1, 1f);
    }

    public void dispose() {
        for (Texture texture : framesArray) {
            texture.dispose();
        }
    }
}
