/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

/**
 *
 * @author Abulele
 */
public class Skills {
    public static Skill Slash = new Skill(
            "Slash",
            2,
            0.5,
            Statuses.Bleed,
            0.5
    );
    public static Skill Bludgeon = new Skill(
            "Bludgeon",
            1.5,
            0.5,
            Statuses.Weaken,
            0.5
    );
}
