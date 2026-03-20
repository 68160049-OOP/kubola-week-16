public class Pet1 {
    private String name;
    private double weight;

    public Pet1() {
        System.out.println("Pet");
    }
    public Pet1(String n, int w) {      	             name = n;
        weight = w;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getWeight() {
        return weight;
    }
    public void setWeight(int weight) {
        this.weight = weight;
    }
    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String makeNoise(){
        return "???";
    }

    public String toString() {
        return "Name : " + name + "\n" + "Weight : "+ weight + "\n";
    }
}
