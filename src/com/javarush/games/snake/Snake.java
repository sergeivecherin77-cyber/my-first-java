package com.javarush.games.snake;

import com.javarush.engine.cell.*;


import java.util.ArrayList;
import java.util.List;

public class Snake {
    private static final String HEAD_SIGN = "\uD83D\uDFE9";
    private static final String BODY_SIGN = "\uD83D\uDFE5";

    public boolean isAlive = true;
    private Direction direction = Direction.LEFT;
    public List<GameObject> snakeParts = new ArrayList<>();

    public Snake(int x, int y) {
        snakeParts = new ArrayList<>();
        snakeParts.add(new GameObject(x, y));
        snakeParts.add(new GameObject(x - 1, y));
        snakeParts.add(new GameObject(x - 2, y));
    }

    public void draw(Game game) {
        GameObject head = snakeParts.get(0);
        game.setCellValueEx(head.x, head.y, Color.NONE, HEAD_SIGN, Color.NONE, 75);
        for (int i = 1; i < snakeParts.size(); i++) {
            GameObject part = snakeParts.get(i);
            game.setCellValueEx(part.x, part.y, Color.NONE, BODY_SIGN, Color.NONE, 75);
        }
    }

    public void move(Apple apple) {
        GameObject newHead = createNewHead();
        if (checkCollision(newHead)) {
            isAlive = false;
            return;
        }
        if (newHead.x == apple.x && newHead.y == apple.y) {
            apple.isAlive = false;
        } else {
            removeTail();
        }
        snakeParts.add(0, newHead);
    }

    private GameObject createNewHead() {
        GameObject oldHead = snakeParts.get(0);
        if (direction == Direction.LEFT) {
            return new GameObject(oldHead.x - 1, oldHead.y);
        }
        if (direction == Direction.RIGHT) {
            return new GameObject(oldHead.x + 1, oldHead.y);
        }
        if (direction == Direction.UP) {
            return new GameObject(oldHead.x, oldHead.y - 1);
        }
        return new GameObject(oldHead.x, oldHead.y + 1);
    }

    public boolean checkCollision(GameObject gameObject) {
        for (GameObject part : snakeParts) {
            if (part.x == gameObject.x && part.y == gameObject.y) {
                return true;
            }
        }
        return false;
    }

    public void removeTail() {
        snakeParts.remove(snakeParts.size() - 1);
    }

    public int getLength() {
        return snakeParts.size();
    }

    public void setDirection(Direction newDirection) {
        if ((direction == Direction.LEFT || direction == Direction.RIGHT)
                && snakeParts.get(0).x == snakeParts.get(1).x) {
            return;
        }
        if ((direction == Direction.UP || direction == Direction.DOWN)
                && snakeParts.get(0).y == snakeParts.get(1).y) {
            return;
        }

        if (newDirection == Direction.LEFT && direction != Direction.RIGHT) {
            direction = newDirection;
        }
        if (newDirection == Direction.RIGHT && direction != Direction.LEFT) {
            direction = newDirection;
        }
        if (newDirection == Direction.UP && direction != Direction.DOWN) {
            direction = newDirection;
        }
        if (newDirection == Direction.DOWN && direction != Direction.UP) {
            direction = newDirection;
        }
    }
}
