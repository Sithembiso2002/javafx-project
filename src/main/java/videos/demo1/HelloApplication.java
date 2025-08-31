package videos.demo1;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;

import javafx.scene.layout.VBox;



import java.io.File;

public class HelloApplication extends Application {
    private String path;

    public static void main(String[] args) {
        launch();
    }

    private BorderPane root;
    private GridPane gridPane;

    @Override
    public void start(Stage stage) {
        root = new BorderPane();
        gridPane = new GridPane();

        gridPane.setHgap(15);
        gridPane.setVgap(15);
        gridPane.setAlignment(Pos.CENTER);
        gridPane.setPadding(new Insets(20));

        // diiferent photos for viewing
        String[] images = {
                "1.jpg",
                "2.jpg",
                "3.jpg"
        };

        String[] vids = {"4.mp4"};
        int col = 0, row = 0;

        // thumbnail images
        for (String path : images) {
            ImageView thumbnail = createImageThumbnail(path);
            Button picThumb = new Button("view pics");
            picThumb.getStyleClass().add("pic-thumb");

            picThumb.setOnAction(e -> showImage("1.jpg"));
            gridPane.add(thumbnail, col, row);
            col++;
            if (col > 2) { col = 0; row++; }
        }

        // video loop
        for (String _ : vids) {
            Button videoThumb = new Button("Play Video");
            videoThumb.getStyleClass().add("video-thumb");

            videoThumb.setOnAction(e -> showVideo("4.mp4"));
            gridPane.add(videoThumb, col, row);
            col++;
            if (col > 2) { col = 0; row++; }
        }

        root.setCenter(gridPane);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add("style.css");

        stage.setTitle("Media Gallery");
        stage.setScene(scene);
        stage.show();
    }

    private ImageView createImageThumbnail(String path) {
        Image img = new Image(path, 120, 90, true, true);
        ImageView imageView = new ImageView(img);
        imageView.getStyleClass().add("thumbnail");

        imageView.setOnMouseClicked(e -> showImage(path));
        return imageView;
    }

    private void showImage(String path) {
        ImageView fullImage = new ImageView(new Image(path));
        fullImage.setPreserveRatio(true);
        fullImage.setFitWidth(600);

        Button back = new Button("Back");
        back.setOnAction(e -> root.setCenter(gridPane));

        VBox box = new VBox(10, fullImage, back);
        box.setAlignment(Pos.CENTER);

        root.setCenter(box);
    }

    private void showVideo(String path) {
        this.path = path;


        String videoPath = "4.mp4"; 
        Media media = new Media(new File(videoPath).toURI().toString());
        MediaPlayer player = new MediaPlayer(media);






        Button play = new Button("Play");
        play.setOnAction(e -> player.play());
        play.getStyleClass().add("play-button");

        Button stop = new Button("Stop");
        stop.setOnAction(e -> player.stop());
        stop.getStyleClass().add("stop-button");

        };


    }


