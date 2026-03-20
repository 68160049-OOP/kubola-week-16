public class Cat1 extends Pet1{

    public Cat1() {
        super();
        System.out.println("Cat");
    }
    public Cat1(String n, int w) {
        super(n,w);
    }
    public String makeNoise() {
        return "Meow Meow";
    }
    public String toString() {
        return "Cat Name : " + getName() + "\n" +
                "Weight : "+ getWeight() + "\n"+ "MakeNoise : " + makeNoise() + "\n";
    }
}
