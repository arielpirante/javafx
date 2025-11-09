package com.example.battleship;

import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class Cell {
	int x, y;
	boolean hasShip = false;
	boolean wasShot = false;
	Rectangle rect;
	Board board;

	public Cell(Board board, int x, int y) {
		this.board = board;
		this.x = x;
		this.y = y;
		rect = new Rectangle(30, 30, Color.LIGHTBLUE);
		rect.setStroke(Color.BLACK);
		if (board.enemy)
			rect.setOnMouseClicked(e -> fire());
	}

	void fire() {
		if (wasShot)
			return;
		wasShot = true;
		rect.setFill(hasShip ? Color.RED : Color.WHITE);

		if (hasShip && board.allSunk())
			Main.status.setText("You win!");
		else
			board.enemyShootBack();
	}

	void showShip() {
		rect.setFill(Color.GRAY);
	}

	boolean shoot() {
		wasShot = true; // Mark that this cell was fired at
		rect.setFill(hasShip ? Color.RED : Color.WHITE); // Show hit (red) or miss (white)
		return hasShip; // Return true if it's a hit
	}
}