package demo;

public class Test {
	public static void main(String[] args) {
		ArrayList a = new ArrayList();
		a.add(10);
		a.add(30);
		a.add(50);
		a.set(40, 2);
		a.add(30);
		a.add(79);
		a.add(43);
		a.remove(4);
		for(int i=0; i<a.count; i++) {
			System.out.println(a.arr[i]);
		
		}
		System.out.println("count: "+a.count);
		System.out.println("length: "+a.arr.length);
		
		
		
		MyLinkedList l =new MyLinkedList();
		l.add(10);
		l.add(12);
		l.add(42);
		l.add(53, 3);
		l.remove(0);
		

		l.reverse();
		l.display();
		
	}
}
