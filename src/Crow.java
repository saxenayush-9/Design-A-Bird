public class Crow extends Bird implements Flyable,Walkable{
    WalkPattern wp;
    Crow(WalkPattern wp){
        this.wp=wp;
    }
    public void fly(){
        System.out.println("Crow flies!");
    }
    public void eat(){
        System.out.println("Crow eats!");
    }
    public void walks(){
        wp.walks();
    }
}
