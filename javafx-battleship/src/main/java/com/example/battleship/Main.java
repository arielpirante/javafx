package com.example.battleship;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class Main extends Application {

	public static Label status;
	public static Board playerBoard;
	public static Board enemyBoard;

	@Override
	public void start(Stage stage) {
		playerBoard = new Board(false);
		enemyBoard = new Board(true);

		BorderPane root = new BorderPane();

		HBox boards = new HBox(20, new VBoxWithLabel("Player", playerBoard.getGrid()),
				new VBoxWithLabel("Enemy", enemyBoard.getGrid()));

		status = new Label("Click enemy grid to fire.");
		Button reset = new Button("Reset");
		reset.setOnAction(e -> resetGame());

		HBox controls = new HBox(10, reset, status);
		controls.setStyle("-fx-alignment: center;");

		root.setCenter(boards);
		root.setBottom(controls);

		stage.setScene(new Scene(root, 720, 400));
		stage.setTitle("Battleship");
		stage.show();
	}

	private void resetGame() {
		playerBoard = new Board(false);
		enemyBoard = new Board(true);
		status.setText("New game started.");
	}

	public static void main(String[] args) {
		launch();
	}
}