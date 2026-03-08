public abstract class Abstraction {
    private int leg = 2;
    private int hand = 2;
    private int fingers = 10;
    private String origin;

    public Abstraction(int leg, int hand, int fingers, String origin) {
        this.leg = leg;
        this.hand = hand;
        this.fingers = fingers;
        this.origin = origin;
    };

    public abstract int run(int speed);

    public abstract String mode(String mode);

    public void study() {
        System.out.println("Read a book");
    }

    public int getLeg() {
        return leg;
    }

    public void setLeg(int leg) {
        this.leg = leg;
    }

    public int getHand() {
        return hand;
    }

    public void setHand(int hand) {
        this.hand = hand;
    }

    public int getFingers() {
        return fingers;
    }

    public void setFingers(int fingers) {
        this.fingers = fingers;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }
}
