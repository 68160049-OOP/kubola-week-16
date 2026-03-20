public class Cat2 extends Pet2{

    public Cat2() {
        super();
        System.out.println("Cat");
    }
    public Cat2(String n, int w) {
        super(n,w);
    }
    public String makeNoise() {
        return "Meow Meow";
    }
    public String toString() {
        return "Cat Name : " + getName() + "\n" + "Weight : "+ getWeight() + "\n"+ "MakeNoise : " + makeNoise() + "\n";
    }
}
