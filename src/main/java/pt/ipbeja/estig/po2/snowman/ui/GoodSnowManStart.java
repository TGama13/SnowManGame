package pt.ipbeja.estig.po2.snowman.ui;

import javafx.application.Application;
import javafx.stage.Stage;
import pt.ipbeja.estig.po2.snowman.model.Level;
import pt.ipbeja.estig.po2.snowman.model.LevelFactory;

public class GoodSnowManStart extends Application {
    @Override
    public void start(Stage stage) {
        Level level = LevelFactory.createLeve1();
        GoodSnowManGUI goodSnowManBoard = new GoodSnowManGUI(1, level);
        goodSnowManBoard.show(stage);
    }

    public static void main(String[] args) {
        launch();
    }
}