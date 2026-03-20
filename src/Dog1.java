public class Dog1 extends Pet1{

    public Dog1() {
        super();
        System.out.println("Dog");
    }
    public Dog1(String n, int w) {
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
