public class main {
    public static void main(String[] args) {
        NO lista = null;

        for (int i = 1; i <= 10; i++){
            NO novo = new NO(); // o novo passa a existir na memoria
            novo.dado = i+4; //
            novo.prox = lista;
            lista = novo;
        }

         NO aux = lista;

        while(aux != null){
            System.out.println("dado do nó apontado por prox "+aux.dado);
            aux = aux.prox;
        }
    }
}
