public class Opp{
    int x;
    String y = "test";

    public Opp(int x){
        this.x = x;
    }


    static void Method(){
        System.out.println("Hello world!!!");
    }


    public static void main(String[] args){
        Opp myObj = new Opp(57);
        System.out.println(myObj.x);
        System.out.println(myObj.y);

        Method();
    }
}