import java.util.HashSet;
import java.util.Set;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

public class Ant {
  private float x = 100;
  private float y = 300;
  private Image IMG = new Image("assets/ant.png");
  private int DrawX = 0;
  private int DrawY = 0;
  private int xIndex;
  private int yIndex;
  private final Set<KeyCode> pressedKeys = new HashSet<>();
  private float vs = 0;
  
  public Ant(int WW, int WH)
  {
    DrawX =(int) (WW/2 - 27);
    DrawY =(int) (WH/2 - 7);
  }
  public void draw(GraphicsContext gc)
  {
    gc.drawImage(IMG, DrawX, DrawY, 55, 30);
  }
  public void setup(Canvas scene)
  {
    scene.setOnKeyPressed(evt -> pressedKeys.add(evt.getCode()));
    scene.setOnKeyReleased(evt -> pressedKeys.remove(evt.getCode()));
  }
  public void update(Map map, double ts)
  {
    if(vs<0.5 && vs > -0.5) vs = 0.0f;
    else if(vs > 0.5) vs-= 0.2;
    else if(vs < 0.5) vs+= 0.2;
    float speed = 5.0f;
    if (pressedKeys.contains(KeyCode.UP))  setVs(-20.0f);
    if (pressedKeys.contains(KeyCode.DOWN)) setVs(5.0f);
    if (pressedKeys.contains(KeyCode.LEFT))  x -= speed;
    if (pressedKeys.contains(KeyCode.RIGHT)) x += speed;
    
    // Calcula o tamanho de cada bloco para preencher o ecrã
    double tileW = ts;
    double tileH = ts;
    if (pressedKeys.contains(KeyCode.SPACE)) goUp(map, tileH);

    yIndex =(int) (y/tileH);
    xIndex =(int) (x/tileW);

    if(map.mapData.get(yIndex).get(xIndex) == 1){
      map.mapData.get(yIndex).set(xIndex, 0);
    }
    try{
      if(map.mapData.get(yIndex+1).get(xIndex) == 0)
      {
        setVs(5);
      }
    }catch(IndexOutOfBoundsException error)
    {
    }
    y+=vs;
  }
  private void goUp(Map map, double th)
  {
    while (map.mapData.get(yIndex-1).get(xIndex) != 1) {
      y-=10;
      yIndex =(int) (y/th);
    }
  }
    public float getX() {return x;}
    public float getY() {return y;}
  private void setVs(float n)
  {
    vs = n;
  }
}
