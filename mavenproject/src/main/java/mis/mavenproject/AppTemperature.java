package mis.mavenproject;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMain.java to edit this template
 */


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class AppTemperature extends Application {

    @Override
    public void start(Stage stage) {

        // 建立計算物件
        Temperature temp = new Temperature();

        // 標題
        Label title = new Label("溫度換算小工具");
        title.setId("title");

        // 輸入框
        Label inputLabel = new Label("攝氏溫度：");
        TextField input = new TextField();
        input.setPromptText("請輸入溫度");

        // 按鈕
        Button button = new Button("開始換算");

        // 顯示結果
        Label result = new Label("換算結果會顯示在這裡");
        result.setId("result");

        // 按下按鈕
        button.setOnAction(e -> {
            try {
                double c = Double.parseDouble(input.getText());

                temp.setCelsius(c);

                double f = temp.toFahrenheit();
                String feeling = temp.suggest();

                result.setText(
                    String.format("%.1f °F，%s", f, feeling)
                );

            } catch (NumberFormatException ex) {
                result.setText("請輸入正確的數字！");
            }
        });

        // 使用 GridPane 排版
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(12);
        grid.setVgap(20);
        grid.setPadding(new Insets(30));

        grid.add(title, 0, 0, 2, 1);
        grid.add(inputLabel, 0, 1);
        grid.add(input, 1, 1);
        grid.add(button, 0, 2, 2, 1);
        grid.add(result, 0, 3, 2, 1);

        button.setMaxWidth(Double.MAX_VALUE);

        Scene scene = new Scene(grid, 420, 300);

       

        stage.setTitle("溫度換算");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
