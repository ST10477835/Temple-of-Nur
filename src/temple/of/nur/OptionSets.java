/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.util.ArrayList;

/**
 *
 * @author Abulele
 */
public class OptionSets {

    public static GamePanel GamePanel;
    public static GameKeyHandler gkh;

    public OptionSets(GamePanel GamePanel) {
        this.GamePanel = GamePanel;
    }

    public OptionSets(GamePanel GamePanel, GameKeyHandler gkh) {
        this.GamePanel = GamePanel;
        this.gkh = gkh;
    }
    public static OptionSet GameOver = new OptionSet("Game Over", new String[]{"Restart", "Exit Game"}, 0) {
        @Override
        public void OptionHandler() {
            switch (this.i) {
                case 0 -> {
                    Restart();
                }
                case 1 -> {
                    ExitGame();
                }
            }
        }

        public void Restart() {
            GamePanel.ActiveOptionSet = null;
            gkh.EnemyEncounter = false;
            gkh.GameOver = false;
        }

        public void ExitGame() {
            System.exit(0);
        }

        @Override
        public void Draw(Graphics g) {
            Color semiTransparentGray = new Color(255, 36, 0, 128);
            g.setColor(semiTransparentGray);
            g.fillRect(0, 0, GameFrame.FrameWidth, GameFrame.FrameHeight);
            g.setFont(GamePanel.HeaderFont);

            g.setColor(Color.WHITE);
            g.drawString(Name, GamePanel.GetCenterXCoord(g.getFontMetrics(), Name), GamePanel.GetCenterYCoord(g.getFontMetrics()));
            int X = 250;
            int Y = 400;
            for (String option : this.Options) {
                g.setFont(GamePanel.OptionFont);
                FontMetrics metrics = g.getFontMetrics();
                int charWidth = metrics.charWidth('M');
                if (option.equals(GamePanel.ActiveOptionSet.Options[GamePanel.ActiveOptionSet.i])) {
                    g.setFont(GamePanel.SelectedOptionFont);
                }
                g.drawString(option, X, Y);
                int TextWidth = charWidth * option.length();
                X += (TextWidth + 40);

            }
        }
    };
    public static OptionSet AttackMenu = new OptionSet("", new String[]{""}, 0) {
        @Override
        public void OptionHandler() {
            if (this.i == this.Options.length - 1) {
                GamePanel.ActiveOptionSet = this.LastOptionSet;
                return;
            }

            Skill ChosenSkill = GamePanel.player.CurrWeapon.SkillList[i];
            System.out.println("Player used attack: " + ChosenSkill.Name);

            int Damage = GamePanel.DamageCalculator(ChosenSkill, GamePanel.CurrentEnemy, GamePanel.player);
            GamePanel.CurrentEnemy.Vitality.Amount -= Damage;
            if (Damage == 0) {
                System.out.println("Player has missed their attack");
            } else if (GamePanel.player.CurrWeapon.Status != null && Math.random() > 0.5) {
                GamePanel.ApplyStatusEffect(GamePanel.player.CurrWeapon.Status, GamePanel.player, GamePanel.CurrentEnemy);
            } else if (GamePanel.CurrentEnemy.Vitality.Amount <= 0) {
                System.out.println("Enemy has died.");
                GamePanel.ActiveOptionSet = null;
                gkh.EnemyEncounter = false;
                return;
            }

            GamePanel.IsEnemyTurn = true;
        }

        @Override
        public void Draw(Graphics g) {
            if (this.LastOptionSet != null) {
                this.LastOptionSet.Draw(g);
            }
            g.setColor(Color.BLACK);
            g.fillRect(50, 250, GamePanel.ScreenWidth - 100, GamePanel.ScreenHeight - 400);
            int Y = 280;
            int X = 80;
            g.setFont(GamePanel.OptionFont);
            g.setColor(Color.WHITE);

            String Name = "";
            for (String option : this.Options) {
                if (option.equals(this.Options[i])) {
                    g.drawString("-", 65, Y);
                    try {
                        Name = GamePanel.player.CurrWeapon.SkillList[i].Name;
                    } catch (Exception e) {
                        Name = GamePanel.player.Inventory.ItemList[i - GamePanel.player.Inventory.ItemList.length].Name;
                    }
                }
                g.drawString(option, X, Y);
                Y += 30;
            }
            String DescriptionText = "Name: " + Name;
            GamePanel.drawString(g, DescriptionText, 400, 250);
        }
    };
    public static OptionSet UseItemMenu = new OptionSet("", new String[]{""}, 0) {
        @Override
        public void OptionHandler() {
            if (this.i == this.Options.length - 1) {
                GamePanel.ActiveOptionSet = this.LastOptionSet;
            }
            System.out.println("Player used item.");
            GamePanel.IsEnemyTurn = true;
        }

        @Override
        public void Draw(Graphics g) {
            if (this.LastOptionSet != null) {
                this.LastOptionSet.Draw(g);
            }
            g.setColor(Color.BLACK);
            g.fillRect(50, 250, GamePanel.ScreenWidth - 100, GamePanel.ScreenHeight - 400);
            int Y = 280;
            int X = 80;
            g.setFont(GamePanel.OptionFont);
            g.setColor(Color.WHITE);

            String Name = "";
            for (String option : this.Options) {
                if (option.equals(this.Options[i])) {
                    g.drawString("-", 65, Y);
                    try {
                        Name = GamePanel.player.Inventory.ItemList[i].Name;
                    } catch (Exception e) {
                        Name = GamePanel.player.Inventory.ItemList[i - GamePanel.player.Inventory.ItemList.length].Name;
                    }
                }
                g.drawString(option, X, Y);
                Y += 30;
            }
            String DescriptionText = "Name: " + Name;
            GamePanel.drawString(g, DescriptionText, 400, 250);

            g.dispose();
        }
    };
    public static OptionSet EncounterMenu = new OptionSet("", new String[]{"Attack", "Use Item", "Block", "Escape"}, 0) {
        @Override
        public void OptionHandler() {
            switch (this.i) {
                case 0 ->
                    Attack();
                case 1 ->
                    UseItem();
                case 2 ->
                    Block();
                case 3 ->
                    Escape();
            }
        }

        public void Attack() {
            ArrayList<String> list = new ArrayList<>();
            for (Skill skill : GamePanel.player.CurrWeapon.SkillList) {
                list.add(skill.Name);
            }
            list.add("Back");
            AttackMenu.Options = new String[list.size()];
            AttackMenu.Options = list.toArray(AttackMenu.Options);
            GamePanel.ActiveOptionSet = AttackMenu;
            GamePanel.ActiveOptionSet.LastOptionSet = this;
        }

        public void UseItem() {
            ArrayList<String> list = new ArrayList<>();
            for (Item item : GamePanel.player.Inventory.ItemList) {
                list.add(item.Name);
            }
            list.add("Back");
            UseItemMenu.Options = new String[list.size()];
            UseItemMenu.Options = list.toArray(UseItemMenu.Options);
            GamePanel.ActiveOptionSet = UseItemMenu;
            GamePanel.ActiveOptionSet.LastOptionSet = this;
        }

        public void Block() {
            System.out.println("Player blocked.");
            GamePanel.IsEnemyTurn = true;
        }

        public void Escape() {
            if (GamePanel.ActiveOptionSet == OptionSets.EncounterMenu) {
                gkh.EnemyEncounter = false;
            }
            if (GamePanel.ActiveOptionSet.LastOptionSet != null) {
                GamePanel.ActiveOptionSet = GamePanel.ActiveOptionSet.LastOptionSet;
            } else {
                GamePanel.ActiveOptionSet = null;
            }
        }

        @Override
        public void Draw(Graphics g) {
            g.setColor(Color.GRAY);
            g.fillRect(0, 0, GamePanel.ScreenWidth, GamePanel.ScreenHeight);

            g.setFont(GamePanel.HeaderFont);
            g.setColor(Color.red);
            g.drawString(GamePanel.CurrentEnemy.Name, GamePanel.GetCenterXCoord(g.getFontMetrics(), GamePanel.CurrentEnemy.Name), 35);
            g.setColor(Color.WHITE);
            int EnemyHealth = GamePanel.CurrentEnemy.Vitality.Amount;
            int maxHealth = 50;   // replace with the enemy's real max health
            int barWidth = Math.max(0, 200 * EnemyHealth / maxHealth);

            g.fillRect(GamePanel.ScreenWidth / 2 - 100, 50, barWidth, 50);
            g.setColor(Color.BLACK);
            g.drawRect(GamePanel.ScreenWidth / 2 - 100, 50, 200, 50);
            g.setColor(Color.WHITE);
            int X = 50;
            int Y = GamePanel.ScreenHeight - 50;

            for (String option : this.Options) {
                g.setFont(GamePanel.OptionFont);
                FontMetrics metrics = g.getFontMetrics();
                int charWidth = metrics.charWidth('M');
                if (option.equals(GamePanel.ActiveOptionSet.Options[GamePanel.ActiveOptionSet.i])) {
                    g.setFont(GamePanel.SelectedOptionFont);
                }
                g.drawString(option, X, Y);
                int TextWidth = charWidth * option.length();
                X += (TextWidth + 40);
            }

        }
    };
    public static OptionSet InventoryMenu = new OptionSet("", new String[]{""}, 0) {
        @Override
        public void Draw(Graphics g) {
            //overlay
            Color semiTransparentGray = new Color(128, 128, 128, 128);
            g.setColor(semiTransparentGray);
            g.fillRect(0, 0, GameFrame.FrameWidth, GameFrame.FrameHeight);

            g.fillRect(50, 50, GamePanel.ScreenWidth - 100, GamePanel.ScreenHeight - 100);
            int Y = 80;
            int X = 80;
            g.setFont(GamePanel.OptionFont);
            g.setColor(Color.WHITE);

            String Name = "";
            Status Status = new Status();
            int Price = 0;
            for (String option : this.Options) {
                if (option.equals(this.Options[i])) {
                    g.drawString("-", 65, Y);
                    try {
                        Name = GamePanel.player.Inventory.ItemList[i].Name;
                        Status = GamePanel.player.Inventory.ItemList[i].Status;
                        Price = GamePanel.player.Inventory.ItemList[i].Price;
                    } catch (Exception e) {
                        Name = GamePanel.player.Inventory.ItemList[i - GamePanel.player.Inventory.ItemList.length].Name;
                        Status = GamePanel.player.Inventory.ItemList[i - GamePanel.player.Inventory.ItemList.length].Status;
                        Price = GamePanel.player.Inventory.ItemList[i - GamePanel.player.Inventory.ItemList.length].Price;
                    }
                }
                g.drawString(option, X, Y);
                Y += 30;
            }
            String DescriptionText = "Name: " + Name
                    + "\nStatus: " + Status.Name
                    + "\nPrice: " + Price;
            GamePanel.drawString(g, DescriptionText, 400, 50);
        }
    };
    public static OptionSet PauseMenu = new OptionSet("Game Paused", new String[]{"Continue", "Check Inventory", "Exit Game"}, 0) {
        @Override
        public void OptionHandler() {
            switch (this.i) {
                case 0 ->
                    Continue();
                case 1 ->
                    CheckInventory();
                case 2 ->
                    ExitGame();
            }
        }

        @Override
        public void Draw(Graphics g) {
            //overlay
            Color semiTransparentGray = new Color(128, 128, 128, 128);
            g.setColor(semiTransparentGray);
            g.fillRect(0, 0, GameFrame.FrameWidth, GameFrame.FrameHeight);

            int Line = 100;
            String PauseText = "Game Paused";//Monospace characters all have the same width so all text should be capitalized
            g.setFont(GamePanel.HeaderFont);
            g.setColor(Color.BLACK);
            g.drawString(PauseText, GamePanel.GetCenterXCoord(g.getFontMetrics(), PauseText), Line);
            g.setFont(GamePanel.BasicFont);
            //pause header
            //options
            for (String option : GamePanel.ActiveOptionSet.Options) {
                g.setFont(GamePanel.OptionFont);
                g.setColor(Color.BLACK);
                if (option.equals(GamePanel.ActiveOptionSet.Options[GamePanel.ActiveOptionSet.i])) {
                    g.setFont(GamePanel.SelectedOptionFont);
                    g.setColor(Color.WHITE);
                }
                Line += g.getFontMetrics().getHeight();
                g.drawString(option, GamePanel.GetCenterXCoord(g.getFontMetrics(), option), Line);
            }
        }

        public void Continue() {
            if (this.LastOptionSet != null) {
                GamePanel.ActiveOptionSet = this.LastOptionSet;
            } else {
                GamePanel.ActiveOptionSet = null;
                GamePanel.gkh.GamePaused = false;
            }
        }

        public void CheckInventory() {
            GamePanel.ActiveOptionSet = InventoryMenu;
            GamePanel.ActiveOptionSet.LastOptionSet = PauseMenu;
        }

        public void ExitGame() {
            System.exit(0);
        }
    };
}
