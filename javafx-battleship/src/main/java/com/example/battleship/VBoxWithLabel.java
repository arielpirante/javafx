package com.example.battleship;

import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class VBoxWithLabel extends VBox {
	public VBoxWithLabel(String text, GridPane grid) {
		getChildren().addAll(new Label(text), grid);
		setStyle("-fx-alignment: center;");
	}
}