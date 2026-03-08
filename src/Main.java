//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Inheritance man = new Inheritance("Alayja", 2, 2, 20, "African");
        man.study();
        man.setOrigin("moldovan iopta");
        System.out.println(man.getOrigin() + " " + man.getFingers());

        Encapsulation human = new Encapsulation("Jorah", "Amber", 45);

    }
}