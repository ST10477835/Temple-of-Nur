/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

/**
 *
 * @author Abulele
 */
class Skill {
    
    public String Name;
    public double SkillMutliplier;
    public double SkillCheck;
    public temple.of.nur.Status Status;
    public double StatusCheck;
    
    public Skill(String Name, double SkillMultiplier, double SkillCheck, Status Status, double StatusCheck){
        this.Name = Name;
        this.SkillMutliplier = SkillMultiplier;
        this.SkillCheck = SkillCheck;
        this.Status = Status;
        this.StatusCheck = StatusCheck;
    }
    
}
