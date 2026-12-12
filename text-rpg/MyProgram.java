import java.util.Scanner;

//This is done, I will probably add more divine atributes later but for now I'm good, its 10 PM.

public class MyProgram{
    public static void main(String[] args)
    {
        boolean hasWarned = false;
        int swordGone = 0;
        boolean swordActive = false;
        boolean lokiActive = false;
        int healing = 0;
        int healings = 0;
        boss solareon = new boss(1000, 400, 200, 20);
        Scanner input = new Scanner (System.in);
        System.out.println("What is your name, warrior? ");
        String namaeywa = input.nextLine();
        System.out.println("Very well, " + namaeywa + ". My name is Solareon and I shall be the one to guide you through this quest, first you must apply these runes to your attributes.");
        Hero zero1 = new Hero(namaeywa);
        zero1.grantHoly();
        while (zero1.hpTester() > 0){
            
        while (zero1.skillPtester() > 0){
                if (hasWarned == true){
                    System.out.println("You must consume all of your runes warrior.");
                }
            hasWarned = true;
            System.out.println("You currently have " + zero1.skillPtester() + " runes.");
            System.out.println("How many runes would you like to insert into your luck.");
            int luck_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your attack.");
            int atk_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your mana.");
            int mana_amount = input.nextInt();
                if (luck_amount + atk_amount + mana_amount > zero1.skillPtester()){
                    System.out.print("You dare try to fool the mighty Solareon! Know your place worm! BEGONE!");
                    zero1.hpSubtract(999);
                    System.out.println(zero1.printHp());
                    break;
                }
            for (int i = 0; i < luck_amount; i++){
                zero1.addSkillptL();
            }
            for (int i = 0; i < atk_amount; i++){
                zero1.addSkillptA();
            }
            for (int i = 0; i < mana_amount; i++){
                zero1.addSkillptM();
            }
            }
            if (zero1.hpTester() > 0){
        System.out.println("Now that you have alloted your runes across your atributes I believe the time has come to begin thine journey. Let us commence.");
            }
        //GOOP FIGHT
        boss goopy = new boss(80, 30, 6, 1);
        if (zero1.hpTester() > 0){
                        System.out.println("Behold your next enemy, goop. Goop is a weakling but shall prove to be an intresting challenge for your development. Best of luck " + namaeywa + ".");
                System.out.println("If you would like to attack with a basic attack, state 1. If you would like to attack with a standard attack, type 2. If you would like to attack with a risky attack, type 3. ");
        }
            while (goopy.hpTester() > 0 && zero1.hpTester() > 0){
                int choice = input.nextInt();
                if (choice == 1){
                    goopy.hpSubtract(zero1.basicAtk());
                    System.out.println("You have chosen a basic attack");
                }else if(choice == 2){
                    goopy.hpSubtract(zero1.standardAtk());
                    System.out.println("You have chosen a standard attack");
                }else if(choice == 3){
                    goopy.hpSubtract(zero1.riskyAtk());
                    System.out.println("You have chosen a risky attack");
                }else{
                    System.out.println("You flail uselessly, like a stupid fish.");
                }
                System.out.println("You have just attacked goop. This is his current health: " + goopy.hpTester() + ".");
                int opp_choice = (int)(Math.random() * 3) + 1;
                if (opp_choice == 1){
                    zero1.hpSubtract(goopy.basicAtk());
                    System.out.println("Goop has chosen a basic attack");
                }else if(opp_choice == 2){
                    zero1.hpSubtract(goopy.standardAtk());
                    System.out.println("Goop has chosen a standard attack");
                }else{
                    zero1.hpSubtract(goopy.riskyAtk());
                    System.out.println("Goop has chosen a risky attack");
                }
                System.out.println("Goop has just attacked you. This is your current health: " + zero1.hpTester() + ".");
            }
            if (goopy.hpTester() <= 0 && zero1.hpTester() > 0){
                System.out.println("He's... ly..");
            }
            
            if (zero1.hpTester() > 0) {
            System.out.println("Congratulations on defeating Goop. You have leveled up and been granted 2 skill points. I shall also restore you to full health and grant you a bounus of 5 points in that category.");
            hasWarned = false;
            healing = 100 - zero1.hpTester();
            healings = -1 * (healing + 5);
            zero1.hpSubtract(healings);
            zero1.addMana(5);
            zero1.addSkl(2);
            }
            while (zero1.skillPtester() > 0 && zero1.hpTester() > 0){
                if (hasWarned == true){
                    System.out.println("You must consume all of your runes warrior.");
                }
            hasWarned = true;
            System.out.println("You currently have " + zero1.skillPtester() + " runes.");
            System.out.println("How many runes would you like to insert into your luck.");
            int luck_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your attack.");
            int atk_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your mana.");
            int mana_amount = input.nextInt();
                if (luck_amount + atk_amount + mana_amount > zero1.skillPtester()){
                    System.out.print("You dare try to fool the mighty Solareon! Know your place worm! BEGONE!");
                    zero1.hpSubtract(999);
                    System.out.println(zero1.printHp());
                    break;
                }
            for (int i = 0; i < luck_amount; i++){
                zero1.addSkillptL();
            }
            for (int i = 0; i < atk_amount; i++){
                zero1.addSkillptA();
            }
            for (int i = 0; i < mana_amount; i++){
                zero1.addSkillptM();
            }
            }
            
            //GOLEM FIGHT
        boss goleem= new boss(120, 40, 8, 3);
        if (zero1.hpTester() > 0){
                        System.out.println("Behold your next enemy, a stone golem. He lacks reasoning and is nothing but a machine, but shall prove to be an intresting challenge for your development. Best of luck " + namaeywa + ".");
                System.out.println("If you would like to attack with a basic attack, state 1. If you would like to attack with a standard attack, type 2. If you would like to attack with a risky attack, type 3. ");
        }
            while (goleem.hpTester() > 0 && zero1.hpTester() > 0){
                int choice = input.nextInt();
                if (choice == 1){
                    goleem.hpSubtract(zero1.basicAtk());
                    System.out.println("You have chosen a basic attack");
                }else if(choice == 2){
                    goleem.hpSubtract(zero1.standardAtk());
                    System.out.println("You have chosen a standard attack");
                }else if (choice == 3){
                    goleem.hpSubtract(zero1.riskyAtk());
                    System.out.println("You have chosen a risky attack");
                }else{
                    System.out.println("You flail uselessly, like a stupid fish.");
                }
                System.out.println("You have just attacked the golem. This is his current health: " + goleem.hpTester() + ".");
                int opp_choice = (int)(Math.random() * 3) + 1;
                if (opp_choice == 1){
                    zero1.hpSubtract(goleem.basicAtk());
                    System.out.println("The golem has chosen a basic attack");
                }else if(opp_choice == 2){
                    zero1.hpSubtract(goleem.standardAtk());
                    System.out.println("The golem has chosen a standard attack");
                }else{
                    zero1.hpSubtract(goleem.riskyAtk());
                    System.out.println("The golem has chosen a risky attack");
                }
                System.out.println("The golem has just attacked you. This is your current health: " + zero1.hpTester() + ".");
            }
            if (goleem.hpTester() <= 0 && zero1.hpTester() > 0){
                System.out.println("Run... away from.... So...");
            }
            if (zero1.hpTester() > 0){
            System.out.println("Congratulations on defeating the Golem. You have leveled up and been granted 2 skill points.");
            hasWarned = false;
            healing = 100 - zero1.hpTester();
            healings = -1 * (healing + 5);
            zero1.hpSubtract(healings);
            zero1.addMana(5);
            zero1.addSkl(2);
            }
            while (zero1.skillPtester() > 0 && zero1.hpTester() > 0){
                if (hasWarned == true){
                    System.out.println("You must consume all of your runes warrior.");
                }
            hasWarned = true;
            System.out.println("You currently have " + zero1.skillPtester() + " runes.");
            System.out.println("How many runes would you like to insert into your luck.");
            int luck_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your attack.");
            int atk_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your mana.");
            int mana_amount = input.nextInt();
                if (luck_amount + atk_amount + mana_amount > zero1.skillPtester()){
                    System.out.print("You dare try to fool the mighty Solareon! Know your place worm! BEGONE!");
                    zero1.hpSubtract(999);
                    System.out.println(zero1.printHp());
                    break;
                }
            for (int i = 0; i < luck_amount; i++){
                zero1.addSkillptL();
            }
            for (int i = 0; i < atk_amount; i++){
                zero1.addSkillptA();
            }
            for (int i = 0; i < mana_amount; i++){
                zero1.addSkillptM();
            }
            }
            
            //DRAGON
            boss dragoon= new boss(150, 50, 10, 5);
            if (zero1.hpTester() > 0){
                        System.out.println("What stands before you now is a fierce dragon, he will definetly prove to be an intrestting challenge to your development. Best of luck " + namaeywa + ".");
                System.out.println("If you would like to attack with a basic attack, state 1. If you would like to attack with a standard attack, type 2. If you would like to attack with a risky attack, type 3. ");
            }
            while (dragoon.hpTester() > 0 && zero1.hpTester() > 0){
                int choice = input.nextInt();
                if (choice == 1){
                    dragoon.hpSubtract(zero1.basicAtk());
                    System.out.println("You have chosen a basic attack");
                }else if(choice == 2){
                    dragoon.hpSubtract(zero1.standardAtk());
                    System.out.println("You have chosen a standard attack");
                }else if (choice == 3){
                    dragoon.hpSubtract(zero1.riskyAtk());
                    System.out.println("You have chosen a risky attack");
                }else{
                    System.out.println("You flail uselessly, like a stupid fish.");
                }
                System.out.println("You have just attacked the dragon. This is his current health: " + dragoon.hpTester() + ".");
                int opp_choice = (int)(Math.random() * 3) + 1;
                if (opp_choice == 1){
                    zero1.hpSubtract(dragoon.basicAtk());
                    System.out.println("The dragon has chosen a basic attack");
                }else if(opp_choice == 2){
                    zero1.hpSubtract(dragoon.standardAtk());
                    System.out.println("The dragon has chosen a standard attack");
                }else{
                    zero1.hpSubtract(dragoon.riskyAtk());
                    System.out.println("The dragon has chosen a risky attack");
                }
                System.out.println("The dragon has just attacked you. This is your current health: " + zero1.hpTester() + ".");
            }
            if (dragoon.hpTester() <= 0 && zero1.hpTester() > 0){
                System.out.println("No! Solareon, how dare you do it again....");
            }
            if (zero1.hpTester() > 0){
            System.out.println("Congratulations on defeating the Dragon. You have leveled up and been granted 2 skill points.");
            hasWarned = false;
            healing = 100 - zero1.hpTester();
            healings = -1 * (healing + 5);
            zero1.hpSubtract(healings);
            zero1.addMana(5);
            zero1.addSkl(2);
            }
            while (zero1.skillPtester() > 0 && zero1.hpTester() > 0){
                if (hasWarned == true){
                    System.out.println("You must consume all of your runes warrior.");
                }
            hasWarned = true;
            System.out.println("You currently have " + zero1.skillPtester() + " runes.");
            System.out.println("How many runes would you like to insert into your luck.");
            int luck_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your attack.");
            int atk_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your mana.");
            int mana_amount = input.nextInt();
                if (luck_amount + atk_amount + mana_amount > zero1.skillPtester()){
                    System.out.print("You dare try to fool the mighty Solareon! Know your place worm! BEGONE!");
                    zero1.hpSubtract(999);
                    System.out.println(zero1.printHp());
                    break;
                }
            for (int i = 0; i < luck_amount; i++){
                zero1.addSkillptL();
            }
            for (int i = 0; i < atk_amount; i++){
                zero1.addSkillptA();
            }
            for (int i = 0; i < mana_amount; i++){
                zero1.addSkillptM();
            }
            }
            
            //DemoN King
            boss demon_king = new boss(180, 60, 12, 7);
                if (zero1.hpTester() > 0){
                        System.out.println("This shall be your penultimate enemy, the king of demons himself. He is a fierce opponent who I am sure will be an intresting challenge for your development. Best of luck " + namaeywa + ".");
                System.out.println("If you would like to attack with a basic attack, state 1. If you would like to attack with a standard attack, type 2. If you would like to attack with a risky attack, type 3. ");
                }
            while (demon_king.hpTester() > 0 && zero1.hpTester() > 0){
                int choice = input.nextInt();
                if (choice == 1){
                    demon_king.hpSubtract(zero1.basicAtk());
                    System.out.println("You have chosen a basic attack");
                }else if(choice == 2){
                    demon_king.hpSubtract(zero1.standardAtk());
                    System.out.println("You have chosen a standard attack");
                }else if (choice == 3){
                    demon_king.hpSubtract(zero1.riskyAtk());
                    System.out.println("You have chosen a risky attack");
                }else{
                    System.out.println("You flail uselessly, like a stupid fish.");
                }
                System.out.println("You have just attacked the demon king. This is his current health: " + demon_king.hpTester() + ".");
                int opp_choice = (int)(Math.random() * 3) + 1;
                if (opp_choice == 1){
                    zero1.hpSubtract(demon_king.basicAtk());
                    System.out.println("The demon king has chosen a basic attack");
                }else if(opp_choice == 2){
                    zero1.hpSubtract(demon_king.standardAtk());
                    System.out.println("The demon king has chosen a standard attack");
                }else{
                    zero1.hpSubtract(demon_king.riskyAtk());
                    System.out.println("The demon king has chosen a risky attack");
                }
                System.out.println("The demon king has just attacked you. This is your current health: " + zero1.hpTester() + ".");
            }
            if (demon_king.hpTester() <= 40 && zero1.hpTester() > 0){
                System.out.println("Yet another Solareon! Why must you keep putting them through this!");
                System.out.println("Enough lousy imp! You couldn't even prove to be a worthy oponent for me! DIE!");
                System.out.println("Solareon used a basic attack. -200 health");
                System.out.println("Before... I die... take this... if you are the one meant to defeat him, this will lead you to it!");
                System.out.println("The demon king's sword huh... Press 4 to try to use, although I doubt it will do anything.");
                demon_king.hpSubtract(200);
            }
            if (zero1.hpTester() > 0){
            System.out.println("Now then, Congratulations on defeating the Demon! Is what I would say if it were true. Take your 2 runes and be ready to fight me, now!");
            hasWarned = false;
            healing = 100 - zero1.hpTester();
            healings = -1 * (healing + 5);
            zero1.hpSubtract(healings);
            zero1.addMana(5);
            zero1.addSkl(2);
            }
            while (zero1.skillPtester() > 0 && zero1.hpTester() > 0){
                if (hasWarned == true){
                    System.out.println("You must consume all of your runes warrior.");
                }
            hasWarned = true;
            System.out.println("You currently have " + zero1.skillPtester() + " runes.");
            System.out.println("How many runes would you like to insert into your luck.");
            int luck_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your attack.");
            int atk_amount = input.nextInt();
            System.out.println("How many runes would you like to insert into your mana.");
            int mana_amount = input.nextInt();
                if (luck_amount + atk_amount + mana_amount > zero1.skillPtester()){
                    System.out.print("You dare try to fool the mighty Solareon! Know your place worm! BEGONE!");
                    zero1.hpSubtract(999);
                    System.out.println(zero1.printHp());
                    break;
                }
            for (int i = 0; i < luck_amount; i++){
                zero1.addSkillptL();
            }
            for (int i = 0; i < atk_amount; i++){
                zero1.addSkillptA();
            }
            for (int i = 0; i < mana_amount; i++){
                zero1.addSkillptM();
            }
            }
            
            if (zero1.hpTester() <= 0){
        System.out.print("You have perished " + namaeywa + ".");
        break;
        }
        
            //Solareon fight (I boosted his stats because I want him to be cooler)
            if (zero1.hpTester() > 0){
                        System.out.println("I am to be your last enemy! Face me and bring me a worthy battle warrior named " + namaeywa + "!");
                System.out.println("If you would like to attack with a basic attack, state 1. If you would like to attack with a standard attack, type 2. If you would like to attack with a risky attack, type 3, and if you would like to use the demon kings sword, press 4. ");
            }
            while (solareon.hpTester() > 0 && zero1.hpTester() > 0){
                int choice = input.nextInt();
                if (choice == 1){
                    solareon.hpSubtract(zero1.basicAtk());
                    System.out.println("You have chosen a basic attack");
                }else if(choice == 2){
                    solareon.hpSubtract(zero1.standardAtk());
                    System.out.println("You have chosen a standard attack");
                }else if (choice == 3){
                    solareon.hpSubtract(zero1.riskyAtk());
                    System.out.println("You have chosen a risky attack");
                }else if (choice == 4 && zero1.holyAtribute() == 0 && swordGone == 0){
                    System.out.println("You take a hold of the demons sword but noting happens until the sword slowly crumbles to dust.");
                    swordGone = 1;
                }else if (choice == 4 && zero1.holyAtribute() == 0 && swordGone == 1){
                    System.out.println("You try to reach for the sword but realize it has already vanished.");
                }else if (choice == 4 && zero1.holyAtribute() == 1 && swordGone == 0 && swordActive == false){
                    System.out.println("You look at the sword and it begins pulsing green and growing plants around the hilt, as a single lotus blooms within the center of the sword, you feel like your true potential has been released.");
                    swordActive = true;
                }else{
                    System.out.println("You flail uselessly, like a stupid fish.");
                }
                if (swordActive) {
                    System.out.println("You feel the very energy of life surge within you.");
                    zero1.hpSubtract(-500);
                    zero1.addMana(50);
                    
                    System.out.println("Truly fascinating! The power of Gaea, come warrior! Face me!");
                }
                if (choice == 4 && zero1.holyAtribute() == 2){
                    System.out.println("The powers of L0KI! Fascinating, COME AT ME WARRIOR!");
                    zero1.addMana(700);
                    lokiActive = true;
                }
                
                
                System.out.println("Intresting warrior. my current health is: " + solareon.hpTester() + ".");
                int opp_choice = (int)(Math.random() * 3) + 1;
                if (opp_choice == 1){
                    if (lokiActive == false){
                    zero1.hpSubtract(solareon.basicAtk());
                    System.out.println("I have just used a basic attack");
                    }else{
                        System.out.println("Solareon's attacked phased through you without dealing the slightest bit of damage.");
                        System.out.println("How come! HAHAHHAAHAHAH! Let us continue warrior!");
                    }
                }else if(opp_choice == 2){
                    if (lokiActive == false){
                    zero1.hpSubtract(solareon.standardAtk());
                    System.out.println("I have just used a standard attack");
                    }else{
                        System.out.println("Solareon's attacked phased through you without dealing the slightest bit of damage.");
                        System.out.println("How come! HAHAHHAAHAHAH! Let us continue warrior!");
                    }
                }else{
                    if (lokiActive == false){
                    zero1.hpSubtract(solareon.riskyAtk());
                    System.out.println("I have just used a risky attack");
                    }else{
                        System.out.println("Solareon's attacked phased through you without dealing the slightest bit of damage,");
                        System.out.println("How come! HAHAHHAAHAHAH! Let us continue warrior!");
                    }
                }
                System.out.println("I have landed another hit. Be careful warrior for I shall not hold back! This is your current health: " + zero1.hpTester() + ".");
            }
            if (solareon.hpTester() <= 0 && zero1.hpTester() > 0){
                System.out.println("Thank you for defeating me warrior, live strong, forevermore.");
                break;
            }
            }
        }
    }
