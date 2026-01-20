package demo;



public class MyLinkedList {
	int count;
	Node first;
	Node last;
	
	
	public void add(Object e) {
		Node n = new Node(e);
		if(first==null) {
			first=n;
			last=n;
			count++;
			return;
		}
		last.next=n;
		last=n;
		count++;
	}
	
	public void add(Object e, int index) {
		if(index<0||index>count) {
			throw new IndexOutOfBoundsException();
			
		}
		Node n = new Node(e);
		if(index==0) {
			n.next=first;
			first=n;
			if (count == 0) {
	            last = n;
	        }

			count++;
			return;
		}
		Node curr = first;
		for(int i=0;i<index-1; i++) {
			curr=curr.next;
		}
		n.next=curr.next;
		curr.next=n;
		if(n.next==null) {
			last=n;
		}
		count++;
	}

	public void remove(int index) {
		if(index<0||index>count){
			throw new IndexOutOfBoundsException();
			}
		if(index==0) {
			first=first.next;
			count--;
			return;
		}
		Node curr=first;
		for(int i=0;i<index-1; i++) {
			curr =curr.next;
			
		}
		curr.next=curr.next.next;
		if(curr.next==null) {
			last=curr;
		}
		count--;
	}
	public void display() {
		Node curr= first;
		while(curr!=null) {
			System.out.println(curr.ele);
			curr=curr.next;
		}
	}
	
	public void reverse() {
		 Node prev=null;
		 Node next=null;
		 Node curr=first;
		 
		 while(curr!=null) {
			 next=curr.next;
			 curr.next=prev;
			 prev=curr;
			 curr=next;		 
		 }
		 Node temp =first;
		 first=last;
		 last=temp;
	
	}
	
	
}
