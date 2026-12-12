public class Hero {
    private int hp = 100;
    private int exp = 0;
    private int mana = 50;
    private int attack = 5;
    private int luck = 2;
    public int skillPts = 10;
    String name;
    private int holyAtr;
    
    public Hero(String name){
        this.name = name;
    }
    
    public void grantHoly(){
        if (name.equals("sigmund")){
            holyAtr = 1;
        }
        if (name.equals("LOKI")){
            holyAtr = 2;
        }
    }
    
    public int holyAtribute(){
        return holyAtr;
    }
    
    
    public void addSkl(int addS){
        skillPts += addS;
    }
    
    public void addMana(int addM){
        mana = mana + addM;
    }
    
    public void addSkillptL(){
        luck += 1;
        skillPts -= 1;
    }
    
    public void addSkillptA(){
        attack += 2;
        skillPts -= 1;
    }
    
    public void addSkillptM(){
        mana += 5;
        skillPts -= 1;
    }
    
    public void hpSubtract(int numHpLost){
        hp = hp - numHpLost;
    }
    
    public int hpTester(){
        return hp;
    }
    
    public String printHp(){
        return "This your current health warrior: " + hp + ".";
    }
    
    public int skillPtester(){
        return skillPts;
    }
    
    public int basicAtk(){
        return attack;
    }
    
    public int standardAtk(){
        if (mana <= 0){
            System.out.println("You have ran out of mana, this attack may no longer be used until that mana is recovered.");
            return 0;
        }
        int attackOdds = (int)(Math.random() * 11);
        if (attackOdds == 10){
            attackOdds = 0;
        }else{
            attackOdds = 1;
        }
        return (attack + attack / 2)*attackOdds * (mana / mana);
    }
    
    public int riskyAtk(){
        if (mana <= 0){
            System.out.println("You have ran out of mana, this attack may no longer be used until that mana is recovered.");
            return 0;
        }
        int attackOddz = (int)(Math.random() * 101);
        int attackOddzz = attackOddz + luck*2;
        if (attackOddzz <= 65){
            attackOddzz = 0;
        }else{
            attackOddzz = 1;
        }
        return (attack*2 + attack / 2)*attackOddzz * (mana / mana);
    }

}
