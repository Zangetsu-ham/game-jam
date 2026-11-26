import zero.Key;
import zero.ui.Row;
import zero.Color;
import zero.GameApp;
import zero.ui.Button;
import zero.ui.Label;
import java.util.Random;


public class Main extends GameApp {
    private Player player;
    private Coin[] coins;
    private boolean won;
    private int points;
    private Label scoreLabel;
    private Label message;
    
    

    @Override public void settings() {
        padding(20);
        size(640, 400);
    }

    @Override public void setup() {
        scoreLabel = new Label("");
        message = new Label("");
        var restartButton = new Button("Restart");
        restartButton.onClick(() -> restart());
        controls(new Row(12, scoreLabel, message, restartButton));
        restart();
    }
    public void restart() {
        player = new Player(40, 180);
        Random rand = new Random();
        int coinSize = 20;
        int maxX = (int) width() - coinSize;
        int maxY = (int) height() - coinSize;
        coins = new Coin[] {
            new Coin(rand.nextInt(maxX), rand.nextInt(maxY)),
            new Coin(rand.nextInt(maxX), rand.nextInt(maxY)),
            new Coin(rand.nextInt(maxX), rand.nextInt(maxY)),
            new Coin(rand.nextInt(maxX), rand.nextInt(maxY)),
            new Coin(rand.nextInt(maxX), rand.nextInt(maxY))
        };
        won = false;
        message.setText("Collect all " + coins.length + " coins.");
        points = 0;
        scoreLabel.setText("Score: 0");
       
        showGame();
    }
    @Override public void update(double seconds) {
        if (won) return;
        int horizontal = 0;
        int vertical = 0;
        if (keyDown(Key.LEFT) || keyDown(Key.A)) horizontal--;
        if (keyDown(Key.RIGHT) || keyDown(Key.D)) horizontal++;
        if (keyDown(Key.UP) || keyDown(Key.W)) vertical--;
        if (keyDown(Key.DOWN) || keyDown(Key.S)) vertical++;
        player.update(horizontal, vertical, seconds, width(), height());
                for (Coin each : coins) {
            if (!each.isCollected() && each.touches(player)) {
                each.collect();
                points++;
                scoreLabel.setText("Score: " + points);
            }
        }
        if (points == coins.length) {
            won = true;
            message.setText("You win! Choose Restart.");
        }

        }
    
    @Override public void draw() {
        background(Color.rgb(240, 248, 255));
        fill(Color.rgb(47, 79, 79));
        textSize(20);
        text("Click the canvas, then use arrow keys or WASD.", 20, 30);
        player.draw(this);
        text("Score: " + points, 20, 60);
        for (Coin each : coins) each.draw(this);
    }

    public static void main(String[] args) { launch(args); }
}
