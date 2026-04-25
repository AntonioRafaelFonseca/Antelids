import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.*;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Screen;
import javafx.geometry.*;
import javafx.stage.Stage;


public class Main extends Application{
  public static final double TILE_SIZE = 60.0;
  public Color dirtC = Color.rgb(157, 109, 36);
  public Color voidC = Color.rgb(32, 30, 13);
  public void start(Stage stage)
  {
    Canvas c = new Canvas(gw(), gh());
    GraphicsContext ctx = c.getGraphicsContext2D();
    c.setFocusTraversable(true);
    c.requestFocus();
    stage.setFullScreen(true);

    Map map = new Map();

    Ant ant = new Ant(gw(), gh());
    ant.setup(c);
    
    AnimationTimer timer = new AnimationTimer() {
      @Override
      public void handle(long now) {
        ctx.clearRect(0, 0, c.getWidth(), c.getHeight());
        ant.update(map, TILE_SIZE);
        drawMap(map, ctx, ant);
        ant.draw(ctx);
      }
    };
    timer.start();
    StackPane root = new StackPane(c);
    stage.setScene(new Scene(root));
    stage.show();
  }

  public int gw()
  {
    Rectangle2D sb = Screen.getPrimary().getBounds();


    int w = (int)sb.getWidth();
    return w;
  }
  public int gh()
  {
    Rectangle2D sb = Screen.getPrimary().getBounds();


    int h = (int)sb.getHeight();
    return h;
  }
  public void drawMap(Map m, GraphicsContext ctx, Ant ant) {
    int rows = m.mapData.size();
    int cols = m.mapData.get(0).size();

    // Calcula o tamanho de cada bloco para preencher o ecrã
    double tileW = TILE_SIZE;
    double tileH = TILE_SIZE;
    
    double camX = (gw() / 2.0) - ant.getX();
    double camY = (gh() / 2.0) - ant.getY();
    for (int y = 0; y < rows; y++) {
      for (int x = 0; x < cols; x++) {
        ctx.setFill(m.mapData.get(y).get(x) == 0 ? voidC : dirtC);
        
        // Renderiza com o deslocamento da câmera
        double screenX = (x * tileW) + camX;
        double screenY = (y * tileH) + camY;

        // Otimização simples: só desenha se estiver dentro da tela
        if (screenX + tileW > 0 && screenX < gw() && screenY + tileH > 0 && screenY < gh()) {
            ctx.fillRect(screenX, screenY, tileW + 1, tileH + 1);
        }
      }
    }
  }
  public static void main(String[] args) {
    launch(args);
  }

  }