interface Beverage{
    String getDescription();
    double getCost();
}

class Coffee implements Beverage{
    public String getDescription(){
        return "Coffee";
    }
    public double getCost(){
        return 10.0;
    }
}

abstract class Decorator implements Beverage{
    Beverage beverage;
    // public String getDescription(){
    //     return beverage.getDescription();
    // }
    // public double getCost(){
    //     return beverage.getCost();
    // }
    public Decorator(Beverage beverage) {
        this.beverage = beverage;
    }
}

class MilkDecorator extends Decorator{
    // Beverage beverage;
    MilkDecorator(Beverage beverage){
        super(beverage);
    }
    public String getDescription(){
        return beverage.getDescription() + " added with Milk";
    }

    public double getCost(){
        return beverage.getCost() + 5.0;
    }
}

class SugarDecorator extends Decorator{
    // Beverage beverage;
    SugarDecorator(Beverage beverage){
        super(beverage);
    }
    public String getDescription(){
        return beverage.getDescription() + " added with Sugar";
    }
    public double getCost(){
        return beverage.getCost() + 2.1;
    }
}

class Main{
    public static void main(String args[]){
        Beverage coffee = new Coffee();
        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        System.out.println(coffee.getDescription());
        System.out.println("Total cost "+coffee.getCost());
    }
}