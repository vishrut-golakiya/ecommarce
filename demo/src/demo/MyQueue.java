package demo;

public class MyQueue {

	Node first;
	int count=0;
	Node last;
	
	public void push(Object e) {
		
		
		Node n = new Node(e);
		if(first==null) {
			first=n;
			count++;
			return;
		}
		
	}
}
