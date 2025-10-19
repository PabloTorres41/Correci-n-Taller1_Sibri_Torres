import java.util.LinkedList;
import java.util.Queue;

public class ColaCine {
    private Queue<Comprar> cola;
    public ColaCine(){
        cola = new LinkedList<Comprar>();
    }
    public void encolar(Comprar compra){
        cola.add(compra);
    }
    public Comprar desencolar() throws Exception {
        if(cola.isEmpty())
            throw new Exception("No hay mas clientes en la cola: ");
        return cola.poll();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Comprar c : cola ){
            sb.append(c.toString());
        }
        return sb.toString();
    }

}