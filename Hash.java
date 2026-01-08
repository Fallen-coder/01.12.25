import java.util.HashMap;
public class Hash{
    public static void main(String[] args){
        HashMap<String,Integer> age = new HashMap<String, Integer>();
        age.put("otto",17);
        age.put("fun",89);
        age.put("home",20);
        age.forEach( (k, v) -> { System.out.println(k + " -> " + v); } );
    }
}