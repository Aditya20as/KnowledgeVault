package com.knowledgevault;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Main extends Application {

    NoteManager manager = new NoteManager();

    ListView<Note> list = new ListView<>();

    TextField title = new TextField();
    TextField category = new TextField();
    TextField search = new TextField();

    TextArea content = new TextArea();

    @Override
    public void start(Stage stage) {

        Database.initialize();

        stage.setTitle("KnowledgeVault");

        title.setPromptText("Note Title");
        category.setPromptText("Category");
        content.setPromptText("Write your note here...");
        search.setPromptText("Search notes...");

        Button add = new Button("Add Note");
        Button delete = new Button("Delete");
        Button favorite = new Button("Toggle Favorite");
        Button sort = new Button("Sort by Title");

        VBox form = new VBox(
                10,
                title,
                category,
                content,
                add
        );

        form.setPadding(new Insets(15));

        content.setPrefHeight(200);

        VBox right = new VBox(
                10,
                search,
                list,
                delete,
                favorite,
                sort
        );

        right.setPadding(new Insets(15));

        HBox root = new HBox(10, form, right);

        // Add note
        add.setOnAction(e -> {

            if (title.getText().isBlank()) {

                showAlert("Please enter a note title!");
                return;
            }

            manager.addNote(
                    title.getText(),
                    content.getText(),
                    category.getText()
            );

            title.clear();
            content.clear();
            category.clear();

            refresh();
        });

        // Delete note
        delete.setOnAction(e -> {

            Note selected =
                    list.getSelectionModel().getSelectedItem();

            if (selected != null) {

                manager.deleteNote(selected.getId());

                refresh();
            }
        });

        // Favourite note
        favorite.setOnAction(e -> {

            Note selected =
                    list.getSelectionModel().getSelectedItem();

            if (selected != null) {

                manager.toggleFavorite(selected.getId());

                refresh();
            }
        });

        // Sort notes
        sort.setOnAction(e -> {

            list.getItems().setAll(
                    manager.sortByTitle()
            );
        });

        // Search notes
        search.textProperty().addListener(
                (obs, oldValue, newValue) -> {

                    list.getItems().setAll(
                            manager.search(newValue)
                    );
                }
        );

        // Display notes
        list.setCellFactory(lv -> new ListCell<>() {

            @Override
            protected void updateItem(Note n, boolean empty) {

                super.updateItem(n, empty);

                if (empty || n == null) {

                    setText(null);

                } else {

                    setText(
                            (n.isFavorite() ? "★ " : "")
                            + n.getTitle()
                            + " | "
                            + n.getCategory()
                    );
                }
            }
        });

        refresh();

        Scene scene = new Scene(root, 900, 550);

        stage.setScene(scene);
        stage.show();
    }

    // Refresh notes
    private void refresh() {

        list.getItems().setAll(
                manager.getNotes()
        );
    }

    // Display message
    private void showAlert(String message) {

        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setContentText(message);

        alert.show();
    }

    public static void main(String[] args) {

        launch(args);
    }
}