package com.farmingdale.csc325_javafx;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        //menu bar
        MenuBar menuBar = new MenuBar();

        Menu fileMenu = new Menu("File");
        Menu editMenu = new Menu("Edit");
        Menu themeMenu = new Menu("Theme");
        Menu helpMenu = new Menu("Help");

        menuBar.getMenus().addAll(fileMenu, editMenu, themeMenu, helpMenu);

        //left pane
        VBox leftPane = new VBox();
        leftPane.setPrefWidth(180);
        leftPane.setPadding(new Insets(30, 10, 10, 10));
        leftPane.setStyle("-fx-background-color: #B07D39;");

        // icon
        ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream("/studentIcon.png")));
        imageView.setFitWidth(140);
        imageView.setFitHeight(140);
        imageView.setPreserveRatio(true);

        leftPane.getChildren().add(imageView);

        //table
        TableView table = new TableView();

        TableColumn<Object, String> idCol = new TableColumn<>("ID");
        TableColumn<Object, String> firstCol = new TableColumn<>("First Name");
        TableColumn<Object, String> lastCol = new TableColumn<>("Last Name");
        TableColumn<Object, String> deptCol = new TableColumn<>("Department");
        TableColumn<Object, String> majorCol = new TableColumn<>("Major");
        TableColumn<Object, String> emailCol = new TableColumn<>("Email");
        table.getColumns().addAll(idCol, firstCol, lastCol, deptCol, majorCol, emailCol);

        //right panel
        VBox rightPane = new VBox(10);
        rightPane.setPadding(new Insets(20));
        rightPane.setPrefWidth(250);
        rightPane.getStyleClass().add("right-pane");

        // input fields
        TextField idField = new TextField();
        idField.setPromptText("ID");
        TextField firstField = new TextField();
        firstField.setPromptText("First Name");
        TextField lastField = new TextField();
        lastField.setPromptText("Last Name");
        TextField deptField = new TextField();
        deptField.setPromptText("Department");
        TextField majorField = new TextField();
        majorField.setPromptText("Major");
        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        TextField imageField = new TextField();
        imageField.setPromptText("Image URL");

        // buttons at bottom in HBox
        Button clearBtn = new Button("Clear");
        Button addBtn = new Button("Add");
        Button deleteBtn = new Button("Delete");
        Button editBtn = new Button("Edit");

        clearBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setMaxWidth(Double.MAX_VALUE);
        deleteBtn.setMaxWidth(Double.MAX_VALUE);
        editBtn.setMaxWidth(Double.MAX_VALUE);

        VBox buttonBox = new VBox(10, clearBtn, addBtn, deleteBtn, editBtn);
        buttonBox.widthProperty().addListener((obs, oldVal, newVal) -> {
            double w = newVal.doubleValue() * 0.9;
            clearBtn.setPrefWidth(w);
            addBtn.setPrefWidth(w);
            deleteBtn.setPrefWidth(w);
            editBtn.setPrefWidth(w);
        });

        // add nodes to rightPane
        rightPane.getChildren().addAll(
                idField, firstField, lastField,
                deptField, majorField, emailField,
                imageField,
                buttonBox
        );

        VBox.setMargin(buttonBox, new Insets(60, 0, 0, 0)); //button box top padding

        BorderPane centerPane = new BorderPane();
        centerPane.setCenter(table);

        HBox mainContent = new HBox(leftPane, centerPane, rightPane);

        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setCenter(mainContent);

        Scene scene = new Scene(root, 900, 600);

        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());


        stage.setTitle("FSC CSC325_Full Stack Project");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}