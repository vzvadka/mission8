public class Motorcycle implements TwoWheeledVehicle {
    private int health;
    private Color color;
    private int speed;
    private Player player = null;

    public Motorcycle() {
        this(100, Color.BLUE, 0);
    }

    public Motorcycle(int health, Color color) {
        this(health, color, 0);
    }


    public Motorcycle(Color health, int color) {
        this(color, health, 0);
    }

    public Motorcycle(int health, Color color, int speed) {
        this.health = health;
        this.color = color;
        this.speed = speed;
    }

    @Override
    public void accelerate() {
        System.out.println("The motorcycle is accelerating");
    }

    @Override
    public void brake() {
        System.out.println("The motorcycle is braking");
    }

    private void throwPlayer() {
        System.out.println("The player was thrown");
        player = null;
    }


    public void takeDamage(int damage) {
        health = health-damage;
        if (health <= 0) {

            player.setHealth(player.getHealth()-5);
            throwPlayer();
            explode();
        }
        else if ( health>0) {
            if (damage > 20) {
                player.setHealth(player.getHealth()-5);
            throwPlayer();
        }

        }

    }

    @Override
    public void mountPlayer( Player player) {
        if (health > 0) {
            this.player = player;
        } else {
            System.out.println("The motorcycle cannot be used");
        }

    }

    private void explode() {
        health = 0;
        System.out.println("The motorcycle exploded");
    }


    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
