package com.javarush.games.minigames.mini01;

import com.javarush.engine.cell.*;


public class SnakeGame extends Game {
    public static final int WIDTH = 15;
    public static final int HEIGHT = 15;
    @Override
    public void initialize() {
        setScreenSize(WIDTH,HEIGHT);  //напишите тут ваш код
    }

    public static void main(String[] args) {
        launch();
    }
}
