public class Encapsulation extends Polymorhism{
    private String name = "James";
    private String surname = "Black";
    private int age = 25;

    Encapsulation(String name, String surname, int age) {
        this.age = age;
        this.name = name;
        this.surname = surname;
    }

    @Override
    public String speak(String name, int age) {
        super.speak(name, age);
        name = "Madane";
        age = 76;
        return name + age;
    }

    @Override
    public void speak(String language, String accent) {
        super.speak(language, accent);
    }

    public  Encapsulation(){};

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
