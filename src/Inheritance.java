public class Inheritance extends Abstraction {

    private String man = "New man";


    public Inheritance(String man, int leg, int hand, int fingers, String origin) {
        super(leg, hand, fingers, origin);
        this.man=man;
    }


    @Override
    public int run(int speed) {
        speed = 25;
        return speed;
    }

    @Override
    public String mode(String mode) {
        mode = "workout";
        return mode;
    }
}
