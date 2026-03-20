public class Test2 {
    public static void main(String[] args) {
        Dog2 d = new Dog2();
        d.setName("Pepsi");
        d.setWeight(3.5);
        Cat2 c = new Cat2();
        c.setName("Kitty");
        c.setWeight(1);
        Dog2 d1 = new Dog2("Fanta",2);
        Cat2 c1 = new Cat2("Peud",2);
        Pet2 p = new Dog2("Bubu",5);
        Pet2 p1 = new Cat2("Jiji",3);

        p1 = new Dog2("Coco",4);
        System.out.println(d.makeNoise());
        System.out.println(c.makeNoise());
        System.out.println(d1.makeNoise());
        System.out.println(c1.makeNoise());
        System.out.println(p.makeNoise());
        System.out.println(p1.makeNoise());
    }
}
