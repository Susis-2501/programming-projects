public class boss {
    private int hp;
    private int mana;
    private int attack;
    private int luck;
    
    public boss(int hp, int mana, int attack, int luck){
        this.hp = hp;
        this.mana = mana;
        this.attack = attack;
        this.luck = luck;
    }
    
    public int hpTester(){
        return hp;
    }
    
    public int basicAtk(){
        return attack;
    }
    
    public int standardAtk(){
        if (mana <= 0){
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
    
    public void hpSubtract(int numHpLost){
        hp = hp - numHpLost;
    }
}
