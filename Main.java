public class Main
{
	public static void main(String[] args) {
	    
		Pilha pilhaDeTeste = Pilha.CriarPilha(5);
		
		int desempilhado;
		desempilhado = pilhaDeTeste.Desempilhar();
		System.out.println(desempilhado);
		
		pilhaDeTeste.Empilhar(1);
		pilhaDeTeste.Empilhar(2);
		pilhaDeTeste.Empilhar(3);
		pilhaDeTeste.Empilhar(4);
		pilhaDeTeste.Empilhar(5);
		pilhaDeTeste.Empilhar(6);
		
		pilhaDeTeste.ElementoTopo();
		pilhaDeTeste.MostrarPilha();
		
		desempilhado = pilhaDeTeste.Desempilhar();
		System.out.println(desempilhado);
		
		pilhaDeTeste.ElementoTopo();
		pilhaDeTeste.MostrarPilha();
		
	}
}