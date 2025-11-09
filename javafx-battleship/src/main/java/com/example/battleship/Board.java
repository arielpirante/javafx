package com.example.battleship;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import javafx.scene.layout.GridPane;

public class Board {
	static final int SIZE = 10;
	Cell[][] cells = new Cell[SIZE][SIZE];
	GridPane grid = new GridPane();
	List<Ship> ships = new ArrayList<>();
	boolean enemy;

	public Board(boolean enemy) {
		this.enemy = enemy;
		for (int y = 0; y < SIZE; y++) {
			for (int x = 0; x < SIZE; x++) {
				Cell cell = new Cell(this, x, y);
				cells[x][y] = cell;
				grid.add(cell.rect, x, y);
			}
		}
		placeShips();
	}

	GridPane getGrid() {
		return grid;
	}

	void placeShips() {
		int[] sizes = { 5, 4, 3, 3, 2 };
		Random r = new Random();
		for (int size : sizes) {
			boolean placed = false;
			while (!placed) {
				int x = r.nextInt(SIZE);
				int y = r.nextInt(SIZE);
				boolean horiz = r.nextBoolean();
				if (canPlace(x, y, size, horiz)) {
					Ship ship = new Ship();
					for (int i = 0; i < size; i++) {
						int nx = x + (horiz ? i : 0);
						int ny = y + (horiz ? 0 : i);
						ship.occupied.add(cells[nx][ny]);
						cells[nx][ny].hasShip = true;
					}
					ships.add(ship);
					placed = true;
				}
			}
		}

		if (!enemy)
			ships.forEach(s -> s.occupied.forEach(Cell::showShip));
	}

	boolean canPlace(int x, int y, int size, boolean horiz) {
		for (int i = 0; i < size; i++) {
			int nx = x + (horiz ? i : 0);
			int ny = y + (horiz ? 0 : i);
			if (nx >= SIZE || ny >= SIZE || cells[nx][ny].hasShip)
				return false;
		}
		return true;
	}

	boolean allSunk() {
		return ships.stream().allMatch(Ship::isSunk);
	}

	void enemyShootBack() {
		// Simple random-shot enemy AI
		java.util.Random r = new java.util.Random();
		int x, y;

		// Pick a random cell on the player's board that hasn't been shot yet
		do {
			x = r.nextInt(SIZE);
			y = r.nextInt(SIZE);
		} while (Main.playerBoard.cells[x][y].wasShot);

		boolean hit = Main.playerBoard.cells[x][y].shoot();

		Main.status.setText(hit ? "Enemy hit your ship!" : "Enemy missed.");

		// Check losing condition
		if (Main.playerBoard.allSunk()) {
			Main.status.setText("You lose — all your ships were sunk.");
		}
	}
}