#!/usr/bin/env bash

openjfx_download_url="https://download2.gluonhq.com/openjfx/21.0.10/openjfx-21.0.10_linux-x64_bin-sdk.zip"
javafx_sdk_zip="openjfx-sdk-21.zip"
javafx_sdk="javafx-sdk-21.0.10"
javafx_lib_path="$javafx_sdk/lib"

if [ ! -d "$javafx_lib_path" ]; then 
	echo "failed to find $javafx_lib_path"
	echo "installing openjfx sdk files..."
  # wget -O "$javafx_sdk_zip" -q "$openjfx_download_url"
	unzip -q "$javafx_sdk_zip"
fi

echo 'running...'

jshell --module-path "$javafx_lib_path" --add-modules javafx.controls,javafx.graphics -<<MainProgramScope

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.shape.*;
import javafx.scene.paint.*;
import javafx.scene.layout.*;
import javafx.scene.text.*;
import javafx.stage.Stage;

public class MyApp extends Application {

	@Override
	public void start(Stage stage) {

		Ellipse ellipse = new Ellipse(50,50);
		ellipse.setFill(Color.RED);

		StackPane pane = new StackPane();
		pane.getChildren().add(ellipse);

		Scene scene = new Scene(pane);
		stage.setTitle("Window");
		stage.setScene(scene);
		stage.show();
	}

	public static void main(String[] args) {
		launch(args);
	}
}

new MyApp().main(null);

MainProgramScope
