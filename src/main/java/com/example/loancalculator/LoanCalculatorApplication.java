package com.example.loancalculator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class LoanCalculatorApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(LoanCalculatorApplication.class.getResource("loan-calc.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("LoanCalculator");
        stage.setScene(scene);
        stage.show();
    }
}
