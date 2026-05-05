import java.util.ArrayList;

public class RegistroDisquera {
    private static RegistroDisquera instance;
    private ArrayList<String>nomArtistas;
    private RegistroDisquera(){
        this.nomArtistas=new ArrayList();

    }
public static RegistroDisquera getInstance() {
    if (instance == null) {
        instance = new RegistroDisquera();
    }

    return instance;

}
public void registrarArtista(String nombre){
        nomArtistas.add(nombre);

}
public void mostrarArtistas(){
        for (String nom:nomArtistas){
            System.out.println(nom);
        }
}

}
