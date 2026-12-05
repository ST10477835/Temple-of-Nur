/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

/**
 *
 * @author Abulele
 */
public class Statuses {
    public static Status Bleed = new Status(
    "Bleed",
    3,
    DurationType.Tick,
    "Vitality",
    2,
    false);
    public static Status Freeze = new Status(
    "Freeze",
    3,
    DurationType.AtOnceDebuff,
    "Luck",
    5,
    false
    );
    public static Status Weaken = new Status(
    "Weaken",
    3,
    DurationType.AtOnceDebuff,
    "Defense",
    5,
    false);
}
