public class Pilha
{
    int tamanho, topo;
    int vetor [];
    
    private Pilha(int tam){
        this.tamanho = tam;
        this.topo = -1;
        this.vetor = new int[tam];
    }
    
    public static Pilha CriarPilha(int tam){
        if(tam <= 0){
            throw new IllegalArgumentException("O tamanho da pilha deve ser maior que zero");
        } else {
            return new Pilha(tam);
        }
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
        } else if(numero < 0){
            throw new IllegalArgumentException("Você não pode empilhar numeros negativos. Isso é só por que eu quero.");
        } else {
            topo += 1;
            vetor[topo] = numero;
        }
    }
    
    public int Desempilhar(){
        
        if(PilhaVazia()){
            System.out.println("Pilha Vazia!");
            return 0;
            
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