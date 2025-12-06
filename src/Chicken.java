public class Chicken extends Bird implements Walkable{
    WalkPattern wp;
    Chicken(WalkPattern wp){
        this.wp = wp;
    }
    public void eat(){
        System.out.println("Chicken Eats!");
    }
    public void walks(){
        wp.walks();
    }
}
