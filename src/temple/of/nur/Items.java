/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

/**
 *
 * @author Abulele
 */
public class Items {
    public static Item FreezePot = new Item(
           "FreezePot",
           Statuses.Freeze,
            15
    );
    public static Item WeaknessPot = new Item(
            "WeaknessPot",
            Statuses.Weaken,
            15
    );
}
