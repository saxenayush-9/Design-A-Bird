public class Main {
    public static void main(String[] args) {
        Sparrow s = new Sparrow();
        Crow c = new Crow(new OstrichCrowWalks());
        Penguin p= new Penguin(new PenguinChickenWalkable());
        Owl o = new Owl();
        Chicken ck = new Chicken(new PenguinChickenWalkable());
        Emu e = new Emu();
        Ostrich os = new Ostrich(new OstrichCrowWalks());
        s.eat();
        s.fly();
        c.eat();
        c.fly();
        c.walks();
        p.eat();
        p.walks();
        o.eat();
        o.fly();
        ck.eat();
        ck.walks();
        e.eat();
        os.eat();
        os.fly();
        os.walks();
    }
}