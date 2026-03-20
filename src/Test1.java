public class Test1 {

    public static void main(String[] args) {
        Dog1 d = new Dog1();
        d.setName("Pepsi");
        d.setWeight(3.5);

        Cat1 c = new Cat1();
        c.setName("Kitty");
        c.setWeight(1);

        Dog1 d1 = new Dog1("Fanta",2);
        Cat1 c1 = new Cat1("Peud",2);
        Pet1 p = new Pet1("Bubu",5);
        Pet1 p1 = new Cat1("Jiji",3);

        p1 = new Dog1("Coco",4);

        System.out.println(d.makeNoise());
        System.out.println(c.makeNoise());
        System.out.println(d1.makeNoise());
        System.out.println(c1.makeNoise());
        System.out.println(p.makeNoise());
        System.out.println(p1.makeNoise());
    }
}
