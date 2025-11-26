import java.util.HashMap;
import java.util.Map;

public class App{
    public static void main(String[] args) throws Exception {
        Map<Integer, String> map=new HashMap<>();

        map.put(1,"Mouse");
        map.put(2,"Teclado");
        map.put(3,"Botton");
        map.put(4,"Mouse Gamer");
        map.put(10,"Amorcito");



        System.out.println(map);
        String value = map.get(2);
        System.out.println(value);  


        boolean exist= map.containsKey(10);
        System.out.println("Existe la llave 10 amor? " +    exist);


        for (Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.println("La key es : " +entry.getKey()+" El valor es " +entry.getValue());
        }
        int size = map.size();
        System.out.println("El tamaño es de " +size);
    }
}