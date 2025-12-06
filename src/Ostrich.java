public class Ostrich extends Bird implements Flyable,Walkable{
    WalkPattern wp;
    Ostrich(WalkPattern wp){
        this.wp =wp;
    }
    public void fly(){
        System.out.println("Ostrich flies!");
    }
    public void eat(){
        System.out.println("Ostrich eats!");
    }
    public void walks(){
        wp.walks();
    }
}
