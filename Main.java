public class Main{
    public static void main (String[] args){
        RegistroDisquera departamentoMarketing=RegistroDisquera.getInstance();
        RegistroDisquera departamentoProduccion=RegistroDisquera.getInstance();

        departamentoMarketing.registrarArtista("The Weeknd");
        departamentoMarketing.registrarArtista("Dua lipa");
        departamentoProduccion.registrarArtista("Rosalia");

        departamentoMarketing.mostrarArtistas();
        System.out.println(departamentoMarketing == departamentoProduccion);


    }
}