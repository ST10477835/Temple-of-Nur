/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

/**
 *
 * @author Abulele
 */
public class Weapons {
    public static Weapon Fists = new Weapon(
            "Fists",
            new Status(),
            0,
            1,
            new Skill[]{
                Skills.Bludgeon,
                Skills.Slash
            }
    );
    public static Weapon Sword = new Weapon(
            "Sword",
            Statuses.Bleed,
            15,
            5,
            new Skill[]{
                Skills.Slash
            }
    );
    public static Weapon Club = new Weapon(
            "Club",
            Statuses.Weaken,
            15,
            5,
            new Skill[]{
                Skills.Bludgeon
            }
    );
}
