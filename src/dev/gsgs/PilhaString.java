package dev.gsgs;

public class PilhaString {

	Node top;
	
	public PilhaString() {
		top = null;
	}

	public boolean isEmpty() {
		if (top == null) {
			return true;
		} else {
			return false;
		}
	}
	
	public void push(String e) {
		Node element = new Node();
		element.data = e;
		
		//if(isEmpty == true) {
		if(isEmpty()) {
			top = element;
		} else {
			element.next = top;
			top = element;
		}
	}
	
	public String pop() throws Exception {
		if(isEmpty()) {
			throw new Exception("Não existem elementos para desempilhar!");
		}
		String value = top.data;
		top = top.next;
		return value;
	}
	
	public String top() throws Exception {
		//if(isEmpty == true) {
		if(isEmpty()) {
			throw new Exception("Não existem elementos para desempilhar!");
		}
		String value = top.data;
		return value;
	}
	
	public int size() {
		int i = 0;
		
		//if(isEmpty() == false) {
		if(!isEmpty()) {
			Node aux = top;
			i = 1;
			while(aux.next != null) {
				aux = aux.next;
				i++;
			}
		}
		
		return i;
	}
	
	
}
