public class Penguin extends Bird implements Walkable{
    WalkPattern wp;
    Penguin(WalkPattern wp){
        this.wp=wp;
    }
    public void eat(){
        System.out.println("Penguin Eats!");
    }
    public void walks(){
        wp.walks();
    }
}
