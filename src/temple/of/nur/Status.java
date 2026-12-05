/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temple.of.nur;

/**
 *
 * @author Abulele
 */
class Status {
    
    public String Name;
    public int Duration;
    public temple.of.nur.DurationType DurationType;
    public String AffectedStat;
    public int ByAmount;
    public boolean isBuff;
    public Status(){}
    public Status(String Name, int Duration, DurationType DurationType, String AffectedStat, int ByAmount, boolean isBuff){
        this.Name = Name;
        this.Duration = Duration;
        this.DurationType = DurationType;
        this.AffectedStat = AffectedStat;
        this.ByAmount = ByAmount;
        this.isBuff = isBuff;
    }
    
}
