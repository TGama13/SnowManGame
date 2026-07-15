package pt.ipbeja.estig.po2.snowman.ui;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import pt.ipbeja.estig.po2.snowman.model.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class GoodSnowManGUI {

    private int rowSize;
    private int colSize;
    private static GridPane board;
    private final TextArea moveHistory;
    private VBox vBox;
    private Level currentLevel;
    private BoardModel model;
    private Pane[][] grid;
    private int levelNumber;
    private String playerName;
    private Score score;
    private Stage primaryStage;
    private Stage scoreStage = new Stage();

    private ImageView currentMonsterImageView;
    private final List<ImageView> currentSnowBallImageViews = new ArrayList<>();

    public GoodSnowManGUI(int levelNumber, Level level) {
        this.currentLevel = level;
        this.rowSize = level.getBoard().size();
        this.colSize = level.getBoard().size();
        this.board = new GridPane();
        this.moveHistory = new TextArea();
        this.vBox = new VBox();
        this.model = new BoardModel(level.getBoard(), level.getMonster(), level.getSnowBalls());
        this.grid = new Pane[rowSize][colSize];
        this.levelNumber = levelNumber;

        this.creatBoard();
        this.setUI();
    }

    /**
     * Creates the board with respective row number and respective column letters and put the position content from list
     * of lists and the snowballs from the respective list and the monster on hers respective positions
     */
    private void creatBoard() {
        //Create a rows with numbers
        for (int row = 0; row < rowSize; row++) {
            Label rowLabel = new Label(String.valueOf(row));
            board.add(rowLabel, 0, row + 1);
        }

        //Create the cols with letters
        for (int col = 0; col < colSize; col++) {
            Label colLabel = new Label(colToLetter(col));
            board.add(colLabel, col + 1, 0);
        }

        //Create the playable board
        for (int row = 0; row < rowSize; row++) {
            for (int col = 0; col < colSize; col++) {
                Pane pane = new Pane();
                pane.setPrefHeight(70);
                pane.setPrefWidth(100);

                grid[row][col] = pane;

                board.add(pane, col + 1, row + 1);
                drawCellPosition(pane, model.getPositionContent(row, col));
            }
        }
        drawSnowBalls();
    }

    /**
     * Draw the snowballs on the respective position
     */
    private void drawSnowBalls() {
        //Get off the images of the pane
        for (ImageView snowBallImageView : currentSnowBallImageViews) {
            Pane parent = (Pane) snowBallImageView.getParent();
            if (parent != null) {
                parent.getChildren().remove(snowBallImageView);
            }
        }
        currentSnowBallImageViews.clear(); //Clear the list of the images of the snowballs

        //Reload the snowballs and their respective image
        for (SnowBall snowBall : model.getSnowBalls()) {
            int row = snowBall.getRow();
            int col = snowBall.getCol();

            Pane pane = grid[row][col];
            ImageView imageView = getSnowBallImageView(snowBall.getSnowBallType());
            if (imageView != null) {
                pane.getChildren().add(imageView);
                currentSnowBallImageViews.add(imageView);
            }
        }
    }

    /**
     * Gets an image of a snow ball according her type
     *
     * @param snowBallType put here the type of snow ball
     * @return the respective image of the introducing type
     */
    private ImageView getSnowBallImageView(SnowBallType snowBallType) {
        String fileName = switch (snowBallType) {
            case SMALL -> "SMALL_SNOWBALL.png";
            case AVERAGE -> "AVERAGE_SNOWBALL.png";
            case BIG -> "BIG_SNOWBALL.png";
            case AVERAGE_SMALL -> "AVERAGE_SMALL.png";
            case BIG_SMALL -> "BIG_SMALL.png";
            case BIG_AVERAGE -> "BIG_AVERAGE.png";
            case SNOWMAN -> "SNOWMAN.PNG";
        };
        return loadImage(fileName);
    }

    /**
     * Draw the monster on the respective position
     */
    private void drawMonster() {
        int newRow = model.getMonster().getRow();
        int newCol = model.getMonster().getCol();

        //Remove the image of the monster
        if (currentMonsterImageView != null) {
            Pane oldPane = (Pane) currentMonsterImageView.getParent();
            oldPane.getChildren().remove(currentMonsterImageView);
        }

        //Redesign the monster
        Pane newMonster = grid[newRow][newCol];
        ImageView imageView = loadImage("MONSTER.png");
        newMonster.getChildren().add(imageView);
        this.currentMonsterImageView = imageView;
    }

    /**
     * Reload and draw the cells before movements of the monster, snowballs or on the change of background (PositionContent)
     *
     * @param pane            It's the all things of the board the monster, snowballs and the position contents
     * @param positionContent It's the things on the background of the pane
     */
    private void drawCellPosition(Pane pane, PositionContent positionContent) {
        if (pane.getChildren().contains(currentMonsterImageView)) {
            currentMonsterImageView = null;
        }
        pane.getChildren().clear(); //Clear the pane

        ImageView background = switch (positionContent) {
            case NO_SNOW -> loadImage("NO_SNOW.jpg");
            case SNOW -> loadImage("SNOW.jpg");
            case BLOCK -> loadImage("BLOCK.png");
            case SNOWMAN -> loadImage("SNOWMAN.PNG");
        };
        if (background != null) pane.getChildren().add(background); //Redesign the new background

        int row = GridPane.getRowIndex(pane) - 1; //Get the row minus one because the edge
        int col = GridPane.getColumnIndex(pane) - 1; //Get the col minus one because the edge

        //Reload the monster image on the newest position
        if (model.getMonster().getRow() == row && model.getMonster().getCol() == col) {
            ImageView monsterView = loadImage("MONSTER.png");
            pane.getChildren().add(monsterView);
        }
    }

    /**
     * Load the images
     *
     * @param fileName name of the file of the respective image
     * @return the image ready to use
     */
    private ImageView loadImage(String fileName) {
        String relativePath = "src/main/resources/images/" + fileName; //Caminho das imagens
        String imagePath = Paths.get(relativePath).toUri().toString(); //Converte para o url file:...
        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(71); //Height of the image on the pane
        imageView.setFitWidth(100); // Width of the image on the pane
        return imageView;
    }

    /**
     * Prepare the UI before show him
     */
    private void setUI() {
        moveHistory.setEditable(false); //The move history is not editable
        moveHistory.setPrefRowCount(6); //Show some 6 lines on the TextArea
        moveHistory.setWrapText(true); // Change the line on the end of the line

        vBox.getChildren().addAll(board, moveHistory); //Add all these things to the vbox
    }

    /**
     * See witch key was pressed and move for the respective direction
     *
     * @param scene we want to move the monster by pressed a key
     */
    private void keyBoardPress(Scene scene) {
        scene.setOnKeyPressed(keyEvent -> { //See which key was pressed
            Direction direction = null;
            if (keyEvent.getCode() == KeyCode.W) direction = Direction.behind;
            if (keyEvent.getCode() == KeyCode.A) direction = Direction.left;
            if (keyEvent.getCode() == KeyCode.D) direction = Direction.right;
            if (keyEvent.getCode() == KeyCode.S) direction = Direction.front;
            if (keyEvent.getCode() == KeyCode.U) {
                model.undo();
                refreshBoard();
            }
            if (keyEvent.getCode() == KeyCode.R) {
                model.redo();
                refreshBoard();
            }

            if (direction != null) {
                //Get monster old position
                int oldRow = model.getMonster().getRow();
                int oldCol = model.getMonster().getCol();

                model.saveHistory();
                model.moveMonster(direction); //Move the monster

                //Get the new monster position
                int newRow = model.getMonster().getRow();
                int newCol = model.getMonster().getCol();

                drawCellPosition(grid[oldRow][oldCol], model.getPositionContent(oldRow, oldCol));
                drawCellPosition(grid[newRow][newCol], model.getPositionContent(newRow, newCol));

                drawSnowBalls(); //Reload the snowballs

                //Write on the TextArea on the form (oldrow, oldcol) -> (newrow, newcol)
                moveHistory.appendText("(" + oldRow + ", " + colToLetter(oldCol) + ") -> (" + newRow + ", " + colToLetter(newCol) + ")\n");
            }

            //Check if the game is over
            if (model.isGameOver()) {
                gameWon();
            }
        });
    }

    /**
     * Show the write name box, board ,the score and top 3
     *
     * @param stage Is on the write name box, board ,the score and top 3 has present
     */
    public void show(Stage stage) {
        this.primaryStage = stage; //Keep the stage

        vBox.getChildren().add(0, undoRedoMenu());
        do {
            this.playerName = askPlayerName();
        } while (this.playerName == "" || this.playerName == null || this.playerName.length() > 3);

        BackGroundMusic backGroundMusic = new BackGroundMusic("src/main/resources/Music/BackGroundMusic.wav"); //Load the BackGroundMusic
        Scene scene = new Scene(vBox);
        stage.setScene(scene);
        stage.show();
        vBox.requestFocus(); //Put the vbox on focus

        keyBoardPress(scene);
    }

    /**
     * Convert the number of col to a letter
     *
     * @param col col number
     * @return the conversion of the number of the col into a letter
     */
    private String colToLetter(int col) {
        return String.valueOf((char) ('A' + col));
    }

    /**
     * Check if the game is over
     */
    private void gameWon() {
        this.score = new Score(playerName, currentLevel.toString(), model.getMoveCount());
        this.saveScoreToFile(score);
        this.showTopScores(primaryStage, score);

        this.saveSnowManToFile();
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Completed Level");
        alert.setHeaderText("Congratulations for complete the game");
        alert.setContentText("What do you want to do next ?");

        ButtonType restart = new ButtonType("Restart");

        ButtonType nextLevel = new ButtonType("Next Level");

        ButtonType cancel = new ButtonType("Close");

        ButtonType readLevel = new ButtonType("Load File Level");

        alert.getButtonTypes().setAll(restart, nextLevel, readLevel, cancel);
        Optional<ButtonType> result = alert.showAndWait(); //Show the alert and wait the user load a button and return that button pressed
        if (result.isPresent()) {
            ButtonType pressedButton = result.get();

            if (pressedButton == restart) {
                this.restartLevel();
            } else if (pressedButton == nextLevel) {
                this.playNextLevel(levelNumber);
            } else if (pressedButton == readLevel) {
                this.selectFile(primaryStage);
            } else {
                System.exit(0);
            }
        }
    }

    /**
     * Create a file with a name year mouth day hour minutes and seconds and put on her the map, all move count, the moveHistory and
     * the snowman final position
     */
    private void saveSnowManToFile() {
        String timeState = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")); //Get the hours, minutes, seconds, hours, mibutes and seconds
        String fileName = "snowman" + timeState + ".txt";

        //Try to create a file with that name
        try (FileWriter fileWriter = new FileWriter(fileName)) {
            fileWriter.write("Mapa do Nivel " + currentLevel.getName() + ":\n");

            //Write the used map on the file
            for (List<PositionContent> positionContents : model.getStartedBoard()) {
                for (PositionContent position : positionContents) {
                    fileWriter.write(position.name() + " ");
                }
                fileWriter.write("\n");
            }

            //Write the total of moves of that level on the file
            fileWriter.write("\nForam realizados " + model.getMoveCount() + " movimentos.\n");

            //Write the move history on the file
            fileWriter.write("\nHistorico de movimentos:\n");
            fileWriter.write(moveHistory.getText() + "\n");

            int row = 0;
            int col = 0;
            //Write the final position of the snowman on the file
            for (SnowBall snowBall : model.getSnowBalls()) {
                if (snowBall.getSnowBallType() == SnowBallType.SNOWMAN) {
                    row = snowBall.getRow();
                    col = snowBall.getCol();
                    fileWriter.write("O boneco de neve foi criado na posição (" + row + ", " + col + ")");
                    break;
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Change the board for the nex level board
     *
     * @param levelNumber number of the level
     */
    private void playNextLevel(int levelNumber) {
        levelNumber++; //Increment the levelNumber for the next levelNumber

        switch (levelNumber) { //Create the next level
            case 2 -> {
                currentLevel = LevelFactory.createLeve2();
            }
        }

        //Update the attributes of the old board to the nex board
        this.rowSize = currentLevel.getBoard().size();
        this.colSize = currentLevel.getBoard().size();
        this.model = new BoardModel(currentLevel.getBoard(), currentLevel.getMonster(), currentLevel.getSnowBalls());
        this.grid = new Pane[rowSize][colSize];

        moveHistory.clear(); //Clear the moveHistory
        board.getChildren().clear(); //Clear the board
        scoreStage.close(); //Close the scoreBoard

        this.loadNextLevel();
    }

    /**
     * Load the next level when you click on the button
     */
    private void loadNextLevel() {
        //Create a rows with numbers
        for (int row = 0; row < rowSize; row++) {
            Label rowLabel = new Label(String.valueOf(row));
            board.add(rowLabel, 0, row + 1);
        }

        //Create the cols with letters
        for (int col = 0; col < colSize; col++) {
            Label colLabel = new Label(colToLetter(col));
            board.add(colLabel, col + 1, 0);
        }

        //Create the playable board
        for (int row = 0; row < rowSize; row++) {
            for (int col = 0; col < colSize; col++) {
                Pane pane = new Pane();
                pane.setPrefHeight(70);
                pane.setPrefWidth(100);


                grid[row][col] = pane;

                board.add(pane, col + 1, row + 1);
                drawCellPosition(pane, model.getPositionContent(row, col));
            }
        }

        drawSnowBalls();
        drawMonster();
    }

    /**
     * Reset the present level for the user play that level again
     */
    private void restartLevel() {
        this.model.resetBoard();
        moveHistory.clear();
        for (int row = 0; row < rowSize; row++) {
            for (int col = 0; col < colSize; col++) {
                drawCellPosition(grid[row][col], model.getPositionContent(row, col));
            }
        }
        drawMonster();
        drawSnowBalls();
    }

    /**
     * Ask for the player her name in max of three letters
     *
     * @return the name of the player and if the name has more off three letters the return is null
     */
    private String askPlayerName() {
        TextInputDialog textInputDialog = new TextInputDialog(); //Creat the dialog box
        textInputDialog.setTitle("Player Name");
        textInputDialog.setHeaderText("What's your name (max 3 letters)");
        textInputDialog.setContentText("Nome: ");

        String playerName = textInputDialog.showAndWait().orElse(null); //Get the name introduced by the player and if that name has more
        // of three letter the varible is null

        if (playerName.length() <= 3) {
            return playerName;
        }
        return null;
    }

    /**
     * Show the score off the player in the played level and the top 3 off the lowest scores in all times played
     *
     * @param primaryStage principal stage is on has present all things what player view
     * @param score        score in the present level
     */
    private void showTopScores(Stage primaryStage, Score score) {
        VBox scorePane = new VBox();
        scorePane.setAlignment(Pos.CENTER); //Align the things in the center of the vbox
        scorePane.setSpacing(20);

        TreeSet<Score> highScores = readTopScoresFromFile(); //Keep all scores in order of the lowest to the highest

        //Show the final score of the level
        scorePane.getChildren().add(new Label("Final Score:"));
        String scoresText = score.getPlayerName() + " - " +
                score.getLevelName() + " - " +
                score.getMoves();
        if (highScores.first().getMoves() == score.getMoves()) scoresText += " TOP SCORE";

        scorePane.getChildren().add(new Label(scoresText));

        //Show the top 3 of the lowest score in all times played
        scorePane.getChildren().add(new Label("Top 3 Scores:"));
        int count = 0;
        for (Score highScore : highScores) {
            if (count >= 3) break;
            String label = highScore.toString();
            if (highScore.equals(score)) label += " TOP";
            scorePane.getChildren().add(new Label(label));
            count++;
        }

        Scene scene = new Scene(scorePane, 300, 250);
        scoreStage.setScene(scene);

        scoreStage.setX(primaryStage.getX() + primaryStage.getWidth());
        scoreStage.setY(primaryStage.getY() + primaryStage.getHeight() / 4);
        scoreStage.show();
    }

    /**
     * Save the score on an file
     *
     * @param score score in one leve that was saved
     */
    private void saveScoreToFile(Score score) {
        try {
            FileWriter scoreWriter = new FileWriter("score.txt", true);
            scoreWriter.write(score.getPlayerName() + "; " + score.getLevelName() + "; " + score.getMoves() + "\n");
            scoreWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Read all scores in the file
     *
     * @return the ordered list (TreeSet) of the scores
     */
    private TreeSet<Score> readTopScoresFromFile() {
        TreeSet<Score> topScores = new TreeSet<>();

        Scanner scanner = null;
        try {
            scanner = new Scanner(new File("score.txt")); //Acess the file and what's within
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] allScores = line.split("; "); //Separate the words with ";"
                if (allScores.length == 3) {
                    String playerName = allScores[0];
                    String levelName = allScores[1];
                    int moves = Integer.parseInt(allScores[2]);
                    topScores.add(new Score(playerName, levelName, moves));
                }
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return topScores;
    }

    /**
     * Reload the board when you load on undo or redo
     */
    private void refreshBoard() {
        for (int row = 0; row < rowSize; row++) {
            for (int col = 0; col < colSize; col++) {
                drawCellPosition(grid[row][col], model.getPositionContent(row, col));
            }
        }
        drawSnowBalls();
        drawMonster();
    }

    private VBox undoRedoMenu() {
        MenuBar menuBar = new MenuBar();

        Menu undoRedo = new Menu("Undo and Redo");

        MenuItem undo = new MenuItem("Undo");
        MenuItem redo = new MenuItem("Redo");

        undo.setOnAction(e -> {
            model.undo();
            refreshBoard();
        });
        redo.setOnAction(e -> {
            model.redo();
            refreshBoard();
        });

        undoRedo.getItems().addAll(undo, redo);
        menuBar.getMenus().add(undoRedo);

        Button undoButton = new Button("Undo");
        Button redoButton = new Button("Redo");

        undoButton.setOnAction(actionEvent -> {
            model.undo();
            refreshBoard();
        });

        redoButton.setOnAction(actionEvent -> {
            model.redo();
            refreshBoard();
        });

        HBox hBox = new HBox(5);
        hBox.getChildren().addAll(undoButton, redoButton);

        VBox box = new VBox(menuBar, hBox);

        return box;
    }

    private void selectFile(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select the file");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Text Files", "*.txt"));
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            try {
                Scanner scanner = new Scanner(file);
                while (scanner.hasNextLine()) {
                    String fileRow = scanner.nextLine();
                    System.out.println(fileRow);
                }

            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }
}