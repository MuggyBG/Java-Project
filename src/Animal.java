public abstract class Animal {
    protected String name;
    protected String favFood;
    public Animal(String name, String favFood){
        this.name = name;
        this.favFood = favFood;
    }


    public abstract String explainSelf();
}
