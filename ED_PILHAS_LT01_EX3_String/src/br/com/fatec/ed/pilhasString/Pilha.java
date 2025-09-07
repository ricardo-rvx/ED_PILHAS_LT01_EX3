package br.com.fatec.ed.pilhasString;

public class Pilha {
	No topo;
	
	public Pilha() {
		topo = null;
	}
	
	public boolean isEmpty() {
		if(topo==null) {
			return true;
		}else {
			return false;
		}
	}
	
	public void push(String e) {
		No elemento = new No();
		elemento.dado = e;
		if(isEmpty()) {
			topo = elemento;
		}else {
			elemento.proximo = topo;
			topo = elemento;
		}
		
	}
	
	public String pop() throws Exception{
		if(isEmpty()) {
			throw new Exception("Não há elementos para desempilhar");
		}
		String valor = topo.dado;
		topo = topo.proximo;
		return valor;
	}
	
	public String top() throws Exception{
		if(isEmpty()) {
			throw new Exception ("Não há elementos na pilha");
		}
		return topo.dado;
	}
	
	public int size() {
		int cont = 0;
		if(!isEmpty()) {
			No auxiliar = topo;
			cont++;
			while(auxiliar.proximo != null) {
				auxiliar = auxiliar.proximo;
				cont++;
			}
		}
		return cont;
	}
}
