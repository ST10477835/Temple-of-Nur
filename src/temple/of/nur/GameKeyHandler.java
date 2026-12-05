/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

/**
 *
 * @author Abulele
 */
public class GameKeyHandler implements KeyListener {

    public GamePanel GamePanel;

    public boolean UpPressed;
    public boolean DownPressed;
    public boolean LeftPressed;
    public boolean RightPressed;

    public boolean GamePaused = false;
    public boolean EnemyEncounter = false;
    
    public boolean GameOver = false;

    public GameKeyHandler(GamePanel GamePanel) {
        this.GamePanel = GamePanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
public class GameKeyHandler implements KeyListener{
    public OptionsRepository repo = new OptionsRepository();
    public GamePanel gamePanel;
    
    public GameKeyHandler(KeyListener target, GamePanel gamePanel){
        this.gamePanel = gamePanel;
        
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W, KeyEvent.VK_UP -> {
                if ((GamePaused||EnemyEncounter) && (GamePanel.ActiveOptionSet.i > 0)) {
                    GamePanel.ActiveOptionSet.i--;
                }
                UpPressed = true;
            }
            case KeyEvent.VK_A, KeyEvent.VK_LEFT -> {
                if ((EnemyEncounter||GameOver) && (GamePanel.ActiveOptionSet.i > 0)) {
                    GamePanel.ActiveOptionSet.i--;
                }
                LeftPressed = true;
            }
            case KeyEvent.VK_S, KeyEvent.VK_DOWN -> {
                if ((GamePaused||EnemyEncounter) && (GamePanel.ActiveOptionSet.i < GamePanel.ActiveOptionSet.Options.length - 1)) {
                    GamePanel.ActiveOptionSet.i++;
                }
                DownPressed = true;
            }
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT ->{
                if ((EnemyEncounter||GameOver) && (GamePanel.ActiveOptionSet.i < GamePanel.ActiveOptionSet.Options.length - 1)) {
                    GamePanel.ActiveOptionSet.i++;
                }
                RightPressed = true;}
            case KeyEvent.VK_ESCAPE -> {
                if (GamePanel.ActiveOptionSet == null) {
                    GamePaused = true;
                    GamePanel.ActiveOptionSet = OptionSets.PauseMenu;
                } else {
                    if (GamePanel.ActiveOptionSet == OptionSets.PauseMenu) {
                        GamePaused = false;
                    }else if(GamePanel.ActiveOptionSet == OptionSets.EncounterMenu){
                        EnemyEncounter = false;
                    }
                    if (GamePanel.ActiveOptionSet.LastOptionSet != null) {
                        GamePanel.ActiveOptionSet = GamePanel.ActiveOptionSet.LastOptionSet;
                    } else {
                        GamePanel.ActiveOptionSet = null;
                    }
                }
            }
            case KeyEvent.VK_SPACE ->
                GamePanel.ActiveOptionSet.OptionHandler();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W, KeyEvent.VK_UP ->
                UpPressed = false;
            case KeyEvent.VK_A, KeyEvent.VK_LEFT ->
                LeftPressed = false;
            case KeyEvent.VK_S, KeyEvent.VK_DOWN ->
                DownPressed = false;
            case KeyEvent.VK_D, KeyEvent.VK_RIGHT ->
                RightPressed = false;
        }
    }

}
