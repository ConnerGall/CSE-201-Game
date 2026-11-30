import java.util.Scanner;

public class JailCell {

    public boolean hasNail = false;
    private boolean checkBed = false;
    private boolean checkBucket = false;
    private boolean checkLock = false;
    private Scanner scanner;
    private String introText = "You wake up in a jail cell. It is cold and you're not sure why you are here, but you know you need to get out. You get up and start to look around. You notice a couple of things in the room.";

    public JailCell(Scanner scanner){
        this.scanner = scanner;
    }

    
//eliminate the  options that have already been choosen
    public void enter(){
        System.out.println("--- WELCOME ---");
        System.out.println();
        System.out.println(introText);
        
        processChoice();
    }

    public void examineBucket(){
        System.out.println();
        System.out.println("You look around to see a bucket in the cell. You take a peek to see what's in it but there is nothing.");
        System.out.println();
        System.out.println("You continue searching.");
    }

    public void examineBed(){
        System.out.println();
        System.out.println("You pat down the top of the bed, then pick up the mattress and start shaking it over the metal bed frame. Something falls onto the bedframe! It is an old rusty nail.");
        System.out.println();
        System.out.println("Do you want to pick up the nail? Yes or no");

        String response = scanner.nextLine();

        if(response.equalsIgnoreCase("yes")){
            System.out.println();
            System.out.println("You now have the nail in hand.");
            hasNail = true;
        } else if(response.equalsIgnoreCase("no")){
            System.out.println();
            System.out.println("You do not pick up the nail and continue on your search to get out");
        } else{
            System.out.println("Invalid response.");
            examineBed();
        }
    }

    public void examineLock(){
        if(hasNail == true){
            System.out.println();
            System.out.println("With the nail in hand, you jam it into the lock. After a few minutes of trying to pry it open, it finally clicks and the door opens!");
            System.out.println("You make your way down the hallway.");
            System.out.println();
        }else{
            System.out.println();
            System.out.println("You try everything in your power to get the lock to open, but it doesn't budge.");
            System.out.println();
            System.out.println("Try another option");
        }
    }

    public int processChoice(){
        
        boolean doorOpen = false;

        while(doorOpen != true){
            System.out.println();
            System.out.println("What do you do?");
            if(!checkBucket){
                System.out.println("1. Examine bucket");
            }

            if(!checkBed){
                System.out.println("2. Examine Straw Bedding");
            }

            System.out.println("3. Examine lock");

            String choice = scanner.nextLine();

            if(choice.equals("1")){
                examineBucket();
                checkBucket = true;
            } else if(choice.equals("2")){
                examineBed();
                
                if(hasNail == true){
                    checkBed = true;
                }
            } else if(choice.equals("3")){
                examineLock();
                if(hasNail == true){
                    doorOpen = true;
                }
            } else {
                System.out.println("Invalid response. Please enter again (1, 2, or 3)");
            }
        }

        barracks room2 = new barracks(scanner);
        room2.enter();

        return 1;
    }

}
