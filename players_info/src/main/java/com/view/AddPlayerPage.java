

import com.c2w.controller.PlayerController;
import com.c2w.model.Player;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AddPlayerPage {

    private PlayerController playerController = new PlayerController();
    private static String country = null;
    private static String imgUrl = null;
    private Stage primaryStage;

    public AddPlayerPage(String country) {
        AddPlayerPage.country = country;
    }

    public void setAddPlayerPage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    public VBox createPlayerScene(Runnable backHandler) {

        // Back button
        Button backButton = new Button("Back");
        backButton.setStyle("-fx-pref-width:120;-fx-min-height:30;-fx-background-radius:15;-fx-background-color:#2196F3;-fx-text-fill:#FFFFFF");
        backButton.setOnAction(e -> backHandler.run());

        // Title label
        Label title = new Label("Add Player");
        title.setStyle("-fx-font-size:30;-fx-font-weight:bold;-fx-pref-width:500;-fx-pref-height:30;-fx-alignment:CENTER;-fx-text-fill:#FFFFFF");

        HBox buttonBox = new HBox(100, backButton);
        buttonBox.setAlignment(Pos.TOP_LEFT);
        buttonBox.setStyle("-fx-padding:30;");

        // Form fields
        VBox form = createPlayerForm();
        form.getChildren().add(0, title);
        form.setStyle("-fx-pref-height:480;-fx-max-width:440;-fx-alignment:TOP_CENTER;-fx-padding:20 20 20 40;-fx-background-color: rgba(0,0,0,0.5);");

        VBox page = new VBox(10, buttonBox, form);
        page.setAlignment(Pos.TOP_CENTER);
        page.setStyle("-fx-background-image: url('images/cricketGround2.jpg'); -fx-background-size: cover; -fx-padding:0 0 50 0");

        return page;
    }

    private VBox createPlayerForm() {

        // Player image
        Image playerImage = new Image("images/dummy.png");
        ImageView playerImgView = new ImageView(playerImage);
        playerImgView.setFitHeight(120);
        playerImgView.setPreserveRatio(true);
        playerImgView.setStyle("-fx-border-color:black;-fx-border-width:1px;-fx-border-style:solid;");
        HBox imgBox = new HBox(playerImgView);
        imgBox.setAlignment(Pos.CENTER);

        // Name field
        Label nameLabel = new Label("Enter Player Name: ");
        nameLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField nameField = new TextField();
        nameField.setPromptText("Enter Player Name");
        nameField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox nameBox = new HBox(10, nameLabel, nameField);

        // Age field
        Label ageLabel = new Label("Enter Player Age: ");
        ageLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField ageField = new TextField();
        ageField.setPromptText("Enter Player Age");
        ageField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox ageBox = new HBox(10, ageLabel, ageField);

        // Country field
        Label countryLabel = new Label("Enter Player Country: ");
        countryLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField countryField = new TextField();
        if (country != null) countryField.setText(country);
        countryField.setPromptText("Enter Player Country");
        countryField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox countryBox = new HBox(10, countryLabel, countryField);

        // Role field
        Label roleLabel = new Label("Enter Player Role: ");
        roleLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField roleField = new TextField();
        roleField.setPromptText("Enter Player Role");
        roleField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox roleBox = new HBox(10, roleLabel, roleField);

        // Batting style
        Label batLabel = new Label("Enter Player Batting Style: ");
        batLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField batField = new TextField();
        batField.setPromptText("Enter Player Batting Style");
        batField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox batBox = new HBox(10, batLabel, batField);

        // Bowling style
        Label bowlLabel = new Label("Enter Player Bowling Style: ");
        bowlLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField bowlField = new TextField();
        bowlField.setPromptText("Enter Player Bowling Style");
        bowlField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox bowlBox = new HBox(10, bowlLabel, bowlField);

        // Country flag
        Label flagLabel = new Label("Enter Country Flag: ");
        flagLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField flagField = new TextField();
        flagField.setPromptText("Enter Country Flag");
        flagField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox flagBox = new HBox(10, flagLabel, flagField);

        // Info URL
        Label infoLabel = new Label("Enter Info URL: ");
        infoLabel.setStyle("-fx-font-size:12;-fx-font-weight:bold;-fx-text-fill:#FFFFFF");
        TextField infoField = new TextField();
        infoField.setPromptText("Enter Info URL");
        infoField.setStyle("-fx-pref-width:180;-fx-text-fill:#FFFFFF");
        HBox infoBox = new HBox(10, infoLabel, infoField);

        // Add button and output
        Button addButton = new Button("Add Data");
        addButton.setStyle("-fx-pref-width:120;-fx-min-height:30;-fx-background-radius:15;-fx-background-color:#2196F3;-fx-text-fill:#FFFFFF");
        HBox addButtonBox = new HBox(addButton);
        addButtonBox.setAlignment(Pos.CENTER);

        Label outputLabel = new Label();
        outputLabel.setStyle("-fx-text-fill:#FFFFFF;-fx-font-weight:bold");

        // Button action
        addButton.setOnAction((ActionEvent e) -> {
            Player player = new Player();
            player.setPlayerName(nameField.getText());
            player.setPlayerAge(ageField.getText());
            player.setCountry(countryField.getText());
            player.setPlayerRole(roleField.getText());
            player.setBattingStyle(batField.getText());
            player.setBowlingStyle(bowlField.getText());
            player.setFlag(flagField.getText());
            player.setInfoUrl(infoField.getText());
            if (imgUrl != null) player.setPlayerImg(imgUrl);
            else outputLabel.setText("Please add Image");

            if (checkCompulsoryFields(player)) {
                if (playerController.addPlayers(player)) {
                    outputLabel.setText("Player Added Successfully");
                } else {
                    outputLabel.setText("Player Not Added");
                }
            } else {
                outputLabel.setText("Fields are Empty");
            }
        });

        return new VBox(20, imgBox, nameBox, ageBox, countryBox, roleBox,
                batBox, bowlBox, flagBox, infoBox, addButtonBox, outputLabel);
    }

    private boolean checkCompulsoryFields(Player player) {
        return !(player.getPlayerName().trim().isEmpty() ||
                player.getPlayerAge().trim().isEmpty() ||
                player.getPlayerRole().trim().isEmpty() ||
                player.getCountry().trim().isEmpty() ||
                player.getBattingStyle().trim().isEmpty() ||
                player.getBowlingStyle().trim().isEmpty() ||
                player.getFlag().trim().isEmpty() ||
                player.getInfoUrl().trim().isEmpty() ||
                (player.getPlayerImg() == null || player.getPlayerImg().trim().isEmpty()));
    }
}
