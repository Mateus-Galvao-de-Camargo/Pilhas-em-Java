public class Pilha
{
    int tamanho, topo;
    int vetor [];
    
    public Pilha(int tam){
        this.tamanho = tam;
        this.topo = -1;
        this.vetor = new int[tam];
    }
    
    private boolean PilhaVazia(){
        if(topo == -1){
            return true;
        } else {
            return false;
        }
    }
    
    private boolean PilhaCheia(){
        if(topo + 1 == tamanho){
            return true;
        } else {
            return false;
        }
    }
    
    public void Empilhar(int numero){
        if(PilhaCheia()){
            System.out.println("Pilha Cheia!");
        } else {
            topo += 1;
            vetor[topo] = numero;
        }
    }
    
    public int Desempilhar(){
        
        if(PilhaVazia()){
            System.out.println("Pilha Vazia!");
            return -7;
            
        } else {
            int auxiliar = vetor[topo];
            vetor[topo] = -7;
            topo -= 1;
            return auxiliar;
            
        }
    }
    
    public void ElementoTopo(){
        if(PilhaVazia()){
            System.out.println("Pilha Vazia!");
            
        } else {
            System.out.println(vetor[topo]);
        }
        
    }
    
    public void MostrarPilha(){
        if(PilhaVazia()){
            System.out.println("Pilha Vazia!");
        
            
        } else {
            String resposta = "";
            for(int i = topo; i > -1; i--){
                resposta += + vetor[i] + " ";
            }
            
            System.out.println(resposta);
        }
    }
    
}