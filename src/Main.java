public class Main {

    public static void main(String[] args) {
        Motorcycle motorcycle1= new Motorcycle() ;
        Motorcycle motorcycle2= new Motorcycle(75, Color.YELLOW) ;
Player player = new Player();
        motorcycle1.mountPlayer(player);
        motorcycle1.takeDamage(10);
        motorcycle1.takeDamage(15);
        motorcycle1.takeDamage(30);
        motorcycle1.mountPlayer(player);
        motorcycle1.takeDamage(50);
        motorcycle1.mountPlayer(player);
    }
}

