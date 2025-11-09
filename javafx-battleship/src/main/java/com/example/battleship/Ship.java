package com.example.battleship;

import java.util.ArrayList;
import java.util.List;


public class Ship {
	List<Cell> occupied = new ArrayList<>();

	boolean isSunk() {
		return occupied.stream().allMatch(c -> c.wasShot);
	}
}