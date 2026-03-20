public class Dog2 extends Pet2{

    public Dog2() {
        super();
        System.out.println("Dog");
    }
    public Dog2(String n, int w) {
        super(n,w);
    }
    public String makeNoise() {
        return "Hong Hong";
    }
    public String toString() {
        return "Dog Name : " + getName() + "\n" +
        "Weight : "+ getWeight() + "\n" + "MakeNoise : " + makeNoise() + "\n";
    }
}
