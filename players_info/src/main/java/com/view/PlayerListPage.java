

import java.util.List;
import com.c2w.controller.PlayerController;
import com.c2w.model.Player;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

/**
 * This class represents the UI for displaying a list of players.
 */
public class PlayerListPage {
    private Stage c2w_pi_primaryStage;
    private PlayerController c2w_pi_playerController = new PlayerController(); // Service to interact with Firestore
    private Scene c2w_pi_playerListScene, c2w_pi_addPlayerScene;
    static String c2w_pi_country = null;
    VBox c2w_pi_vb; // VBox to hold the user scene components

    public PlayerListPage(String c2w_pi_country) {
        PlayerListPage.c2w_pi_country = c2w_pi_country;
    }

    public PlayerListPage(PlayerController c2w_pi_playerController) {
        this.c2w_pi_playerController = c2w_pi_playerController;
    }

    public void setPlayerListScene(Scene scene) {
        this.c2w_pi_playerListScene = scene;
    }

    public void setPlayerListPage(Stage c2w_pi_primaryStage) {
        this.c2w_pi_primaryStage = c2w_pi_primaryStage;
    }

    /**
     * Method to create the player list scene.
     * @return VBox containing player list components.
     */
    public VBox createPlayerListScene(Runnable c2w_pi_backHandler) {
        // Header buttons and label
        Button c2w_pi_logoutButton = new Button("Back");
        c2w_pi_logoutButton.setStyle("-fx-pref-width:120;-fx-min-height:30;-fx-background-radius:15;-fx-background-color:#2196F3;-fx-text-fill:#FFFFFF");

        Label c2w_pi_title = new Label("Player List of " + c2w_pi_country);
        c2w_pi_title.setStyle("-fx-font-size:30;-fx-font-weight:bold;-fx-pref-width:700;-fx-pref-height:30;-fx-alignment:CENTER");

        Button c2w_pi_addPlayer = new Button("Add Player");
        c2w_pi_addPlayer.setStyle("-fx-pref-width:120;-fx-min-height:30;-fx-background-radius:15;-fx-background-color:#2196F3;-fx-text-fill:#FFFFFF");

        HBox c2w_pi_header = new HBox(50, c2w_pi_logoutButton, c2w_pi_title, c2w_pi_addPlayer);
        c2w_pi_header.setStyle("-fx-pref-width:800;-fx-pref-height:30;");

        // Player card list
        VBox c2w_pi_cardList = new VBox(10);
        List<Player> c2w_pi_playerList = c2w_pi_playerController.getAllPlayersByCountry(c2w_pi_country);
        for (Player c2w_pi_player : c2w_pi_playerList) {
            c2w_pi_cardList.getChildren().add(createPlayerCard(c2w_pi_player));
        }

        // Button actions
        c2w_pi_logoutButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent c2w_pi_event) {
                c2w_pi_backHandler.run();
            }
        });

        c2w_pi_addPlayer.setOnAction(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent c2w_pi_event) {
                initAddPlayerScene();
                c2w_pi_primaryStage.setScene(c2w_pi_addPlayerScene);
                c2w_pi_primaryStage.setTitle("Admin Dashboard");
            }
        });

        // Scroll pane for player cards
        ScrollPane c2w_pi_scrollPane = new ScrollPane();
        c2w_pi_scrollPane.setContent(c2w_pi_cardList);
        c2w_pi_scrollPane.setFitToWidth(true);
        c2w_pi_scrollPane.setStyle("-fx-background:#D3D3D3;");

        // Main VBox
        c2w_pi_vb = new VBox(30, c2w_pi_header, c2w_pi_scrollPane);
        c2w_pi_vb.setStyle("-fx-background-color:#D3D3D3;-fx-padding:30;");

        return c2w_pi_vb;
    }

    // Initialize add player scene
    private void initAddPlayerScene() {
        AddPlayerPage c2w_pi_addPlayerPage = new AddPlayerPage(c2w_pi_country);
        c2w_pi_addPlayerPage.setAddPlayerPage(c2w_pi_primaryStage);
        c2w_pi_addPlayerScene = new Scene(c2w_pi_addPlayerPage.createPlayerScene(this::handleBack), 1000, 800);
    }

    // Handle back to player list
    private void handleBack() {
        c2w_pi_primaryStage.setScene(c2w_pi_playerListScene);
    }

    // Create player card
    HBox createPlayerCard(Player c2w_pi_player) {
        Image c2w_pi_playerImage = new Image(c2w_pi_player.getPlayerImg());
        ImageView c2w_pi_plImageView = new ImageView(c2w_pi_playerImage);
        c2w_pi_plImageView.setFitHeight(120);
        c2w_pi_plImageView.setPreserveRatio(true);
        c2w_pi_plImageView.setStyle("-fx-border-color:black;-fx-border-width:1px;-fx-border-style:solid;");

        Circle c2w_pi_clip = new Circle(60, 60, 60);
        c2w_pi_plImageView.setClip(c2w_pi_clip);

        // Player info
        Label c2w_pi_playerName = new Label(c2w_pi_player.getPlayerName());
        c2w_pi_playerName.setStyle("-fx-font-size:20px;-fx-font-weight:bold;");
        HBox c2w_pi_name = new HBox(c2w_pi_playerName);

        Label ageLabel = new Label("Age: ");
        ageLabel.setStyle("-fx-font-weight:bold;");
        Label c2w_pi_playerAge = new Label(String.valueOf(c2w_pi_player.getPlayerAge()));
        HBox age = new HBox(ageLabel, c2w_pi_playerAge);

        Label roleLabel = new Label("Role: ");
        roleLabel.setStyle("-fx-font-weight:bold;");
        Label c2w_pi_playerRole = new Label(c2w_pi_player.getPlayerRole());
        HBox role = new HBox(roleLabel, c2w_pi_playerRole);

        Label batStyleLabel = new Label("Batting Style: ");
        batStyleLabel.setStyle("-fx-font-weight:bold;");
        Label c2w_pi_battingStyle = new Label(c2w_pi_player.getBattingStyle());
        HBox batStyle = new HBox(batStyleLabel, c2w_pi_battingStyle);

        Label bowlStyleLabel = new Label("Bowling Style: ");
        bowlStyleLabel.setStyle("-fx-font-weight:bold;");
        Label c2w_pi_bowlingStyle = new Label(c2w_pi_player.getBowlingStyle());
        HBox bowlStyle = new HBox(bowlStyleLabel, c2w_pi_bowlingStyle);

        VBox c2w_pi_playerInfo = new VBox(3, c2w_pi_name, age, role, batStyle, bowlStyle);

        HBox c2w_pi_card = new HBox(20, c2w_pi_plImageView, c2w_pi_playerInfo);
        c2w_pi_card.setStyle("-fx-border-color:black;-fx-border-width:2px;-fx-border-style:solid;-fx-border-radius:5px;-fx-background:WHITE;");

        return c2w_pi_card;
    }
}
