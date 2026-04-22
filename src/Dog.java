public class Dog extends Animal {
    private String speech = "woof!";
    public Dog(String name, String favFood){
        super(name, favFood);
    }
    @Override public String explainSelf(){
        String greeting = "Hi, my name is " + name + " and I like eating " + favFood + "!";
        return greeting + System.lineSeparator() + speech;
    }
}