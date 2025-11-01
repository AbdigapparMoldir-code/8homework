//  ДЕКОРАТОР ПАТТЕРНІ
interface Beverage {
    String getDescription();
    double getCost();
}
//  Негізгі сусындар
class Espresso implements Beverage {
    public String getDescription() {
        return "Espresso";
    }

    public double getCost() {
        return 500.0;
    }
}

class Tea implements Beverage {
    public String getDescription() {
        return "Tea";
    }

    public double getCost() {
        return 300.0;
    }
}

class Latte implements Beverage {
    public String getDescription() {
        return "Latte";
    }

    public double getCost() {
        return 600.0;
    }
}

class Mocha implements Beverage {
    public String getDescription() {
        return "Mocha";
    }

    public double getCost() {
        return 650.0;
    }
}

abstract class BeverageDecorator implements Beverage {
    protected Beverage beverage;

    public BeverageDecorator(Beverage beverage) {
        this.beverage = beverage;
    }

    public String getDescription() {
        return beverage.getDescription();
    }

    public double getCost() {
        return beverage.getCost();
    }
}
class Milk extends BeverageDecorator {
    public Milk(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Milk";
    }

    public double getCost() {
        return beverage.getCost() + 100.0;
    }
}

class Sugar extends BeverageDecorator {
    public Sugar(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Sugar";
    }

    public double getCost() {
        return beverage.getCost() + 50.0;
    }
}

class WhippedCream extends BeverageDecorator {
    public WhippedCream(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Whipped Cream";
    }

    public double getCost() {
        return beverage.getCost() + 150.0;
    }
}

class Caramel extends BeverageDecorator {
    public Caramel(Beverage beverage) {
        super(beverage);
    }

    public String getDescription() {
        return beverage.getDescription() + ", Caramel";
    }

    public double getCost() {
        return beverage.getCost() + 200.0;
    }
}



