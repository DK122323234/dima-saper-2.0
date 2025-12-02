package com.example.dimasaper2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;

import java.util.*;


public class HelloController {
    boolean flagMode = false;
    Set<String> flagsIndex = new HashSet<>();
    int size;
    static  List<String> playingField = new ArrayList<>();
    static final String MINE = "*";
    static final String FLAG = "<|";

    @FXML
    private Label gameMode;
    @FXML
    private GridPane field;
    @FXML
    private Pane fieldSelectionMenu;
    @FXML
    private Label informationGame;
    @FXML
    private Label numbersFlags;

    @FXML
    void startNewGame(ActionEvent event) {
        field.getChildren().clear();
       flagMode = false;
       flagsIndex = new HashSet<>();
       playingField.clear();
       fieldSelectionMenu.setVisible(true);
        buttons.forEach(button -> button.setDisable(false));
       buttons.clear();
        informationGame.setText("              ИГРА ИДЕТ");
        getGameMode();

    }

    @FXML
    void checkFlags(ActionEvent event) {
        int quantityMine = 0;
        int index = 0;
        for (String cell : playingField) {
            if (cell.equals(MINE) ){
                if (flagsIndex.contains(String.valueOf(index))) {
                    if (quantityMine == 8) {
                        informationGame.setText("              ВЫ ПОБЕДИЛИ");
                        endGame();
                    }
                   quantityMine++;
                }
                else {
                    informationGame.setText("            ВЫ ПРОИГРАЛИ");
                    endGame();
                }
            }
            index++;
        }
    }
    @FXML
    void selectFieldNineByNine(ActionEvent event) {
        IndexMines indexMines = new IndexMines();
        size = 9;
        changingArray(Minefield.getMinefield(Minefield.creatingField(indexMines.getIndexMines(10, size), size), size));
        creatingField(size, field);
        fieldSelectionMenu.setVisible(false);
    }

    @FXML
    void selectFieldSixteenBySixteen(ActionEvent event) {
        size = 16;
        IndexMines indexMines = new IndexMines();
        changingArray(Minefield.getMinefield(Minefield.creatingField(indexMines.getIndexMines(40, size), size), size));
        creatingField(size, field);
        fieldSelectionMenu.setVisible(false);
    }
    //Лёша крутой
    @FXML
    void selectFieldTwentyFourByTwentyFour(ActionEvent event) {
        size = 23;
        IndexMines indexMines = new IndexMines();
        changingArray(Minefield.getMinefield(Minefield.creatingField(indexMines.getIndexMines(99, size), size), size));
        creatingField(size, field);
        fieldSelectionMenu.setVisible(false);
    }
    @FXML
    void regimeChange(ActionEvent event) {
        flagMode = !flagMode;
        getGameMode();
    }


    @FXML
    void initialize() {
    }
    List <Button> buttonsWithFlag = new ArrayList<>();
    List <Button> buttons = new ArrayList<>();

    public void creatingField(int fieldSize, GridPane field) {
        int index = 0;
        for (int column = 1; column <= fieldSize; column++) {
            for (int row = 1; row <= fieldSize; row++) {
                Button button = new Button();
                button.setPrefSize(900, 1000);
                button.setId("cell" + index);

                activatingButton(button, playingField);

                buttons.add(button);
                field.add(button, column, row);


                index++;
            }

        }


    }


    public void activatingButton (Button button, List<String> playingField){

        button.setOnAction(actionEvent -> {
            ButtonId buttonId = new ButtonId();
            int cellIndex = Integer.parseInt(buttonId.sendingId( actionEvent.getSource().toString()).replace("cell", ""));

            if (!flagMode) {
                button.setStyle("-fx-text-fill: black;");
                if (playingField.get(cellIndex).equals("0")){
                    button.setText("");
                }
                else {
                    button.setText(playingField.get(cellIndex));
                    if(playingField.get(cellIndex).equals(MINE)){
                        informationGame.setText("         ВЫ ПРОИГРАЛИ");
                        endGame();
                    }
                }
                button.setDisable(true);
                if (size == 9) {
                    buttons.get(cellIndex).setStyle("-fx-font-size: 30px;");
                }
                if (size == 16) {
                    buttons.get(cellIndex).setStyle("-fx-font-size: 15px;");
                }
                if (size == 23) {
                    buttons.get(cellIndex).setStyle("-fx-font-size: 13px;");
                }

            }
            else {
                button.setStyle("-fx-text-fill: red;");
                buttonsWithFlag.add(button);
                settingFlag(cellIndex);

                if (size == 9) {
                    button.setStyle("-fx-text-fill: red; -fx-font-size: 30px;");
                }
                if (size == 16) {
                    button.setStyle("-fx-text-fill: red; -fx-font-size: 15px;");
                }
                if (size == 23) {
                    button.setStyle("-fx-text-fill: red; -fx-font-size: 13px;");
                }
            }
            numbersFlags.setText("Количество флагов: " + flagsIndex.size());
        });

    }
    public void settingFlag(int  buttonIndex) {
        buttons.get(buttonIndex).setStyle("-fx-text-fill: red;");
        if(flagsIndex.contains(String.valueOf(buttonIndex))){
            buttons.get(buttonIndex).setText("");
            buttons.get(buttonIndex).setStyle("-fx-text-fill: black;");

            flagsIndex.remove(String.valueOf(buttonIndex));
        }
        else {
            buttons.get(buttonIndex).setText(FLAG);
            flagsIndex.add(String.valueOf(buttonIndex));


        }

    }
    public void changingArray(String[][] oldArray) {
        for (String[] row : oldArray) {
            playingField.addAll(Arrays.asList(row));

        }
    }
        public void getGameMode(){
            if(flagMode){
                gameMode.setText("Текущий режим: установка флага");
            }
            else {
                gameMode.setText("Текущий режим: открытие клетки");
            }
    }
    public void endGame(){
        buttons.forEach(button -> button.setDisable(true));
        int buttonIndex = 0;
        for (String mine : playingField) {
            if (mine.equals(MINE) ) {
                buttons.get(buttonIndex).setText(MINE);
            }
            if (size == 9) {
                buttons.get(buttonIndex).setStyle(" -fx-font-size: 30px;");
            }
            if (size == 16) {
                buttons.get(buttonIndex).setStyle(" -fx-font-size: 15px;");

            }
            if (size == 23) {
                buttons.get(buttonIndex).setStyle("-fx-font-size: 13px;");
            }
            if (flagsIndex.contains(String.valueOf(buttonIndex))) {
                if (size == 9) {
                    buttons.get(buttonIndex).setStyle(" -fx-font-size: 30px; -fx-text-fill: red;");
                }
                if (size == 16) {
                    buttons.get(buttonIndex).setStyle(" -fx-font-size: 15px; -fx-text-fill: red;");

                }
                if (size == 23) {
                    buttons.get(buttonIndex).setStyle("-fx-font-size: 13px; -fx-text-fill: red;");
                }
            }
            buttonIndex++;

        }

    }
}