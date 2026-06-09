import java.util.LinkedList;
import java.util.Queue;

public class Arbol {
    Nodo raiz;

    public Arbol(){
        raiz=null;
    }
    public void agregar(Jugador dato){
        if(raiz==null){
            raiz = new Nodo(dato);
        }else{
            agregar(raiz,dato);
        }
    }
    private void agregar(Nodo actual, Jugador dato){
        if(dato.getCodigo()<actual.getDato().getCodigo()){//Lado Izquierdo
            if (actual.getIzquierdo() == null){ //Está desocupado
                actual.setIzquierdo(new Nodo(dato));
            }else{
                agregar(actual.getIzquierdo(), dato);//recursivo
            }
        }else{
            if(actual.getDerecho()==null){
                actual.setDerecho(new Nodo(dato));//Desocupado
            }else{
                agregar(actual.getDerecho(),dato); //Recursivo
            }
        }
    }
    public void predefinir (){
        agregar(new Jugador(78,"Ronaldo",3000f,"Delantero"));
        agregar(new Jugador(10,"Messi",8000f,"Extremo"));
        agregar(new Jugador(54,"Neymar",7000f,"Defensa"));
        agregar(new Jugador(23,"Lamine",8900f,"Mediocampista"));
        agregar(new Jugador(87,"Luis",3560f,"Extremo Derecho"));
        agregar(new Jugador(12,"Andres",834f,"Arquero"));
        agregar(new Jugador(96,"Aldo",7634f,"Delantero"));
    }
    public Queue<Nodo> niveles() throws Exception {
        if (raiz==null){
            throw new Exception("No hay elementos");
        }
        Queue<Nodo> c1 = new LinkedList<>();
        Queue<Nodo> c2 = new LinkedList<>();
        Nodo aux;
        c1.add(raiz);
        while(!c1.isEmpty()){
            aux = c1.poll();
            if(aux.getIzquierdo()!=null){
                c1.add(aux.getIzquierdo());
            }
            if(aux.getDerecho()!=null){
                c1.add(aux.getDerecho());
            }
            c2.add(aux);
        }
        return c2;
    }
    public String inOrden(){
        if(raiz==null){
            return "No hay Elementos";
        }else{
            return inOrden(raiz);
        }
    }
    private String inOrden(Nodo actual){
        if(actual!=null){
            return inOrden(actual.getIzquierdo())+actual.getDato().toString()+inOrden(actual.getDerecho());
        }
        return " ";
    }
}
