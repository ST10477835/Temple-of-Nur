/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

/**
 *
 * @author Abulele
 */
class Weapon {
    
    public String Name;
    public Status Status = new Status();
    public int Price = 0;
    public int Attack = 1;
    public Skill[] SkillList;
    public Weapon(){}
    public Weapon(String Name){
        this.Name = Name;
    }
    public Weapon(String Name, Status Status, int Price, int Attack, Skill[] SkillList){
        this.Name = Name;
        this.Status = Status;
        this.Price = Price;
        this.Attack = Attack;
        this.SkillList = SkillList;
    }
    
    
}
