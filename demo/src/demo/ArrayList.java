package demo;

public class ArrayList {
	Object[] arr= new Object[5];
	int count=0;
	
	
	public void add(Object e) {
		if(count==arr.length) {
			resize();
		}
		
		arr[count]=e;
		count++;
	}
	public void add(Object e, int index) {
		
		if(index<=-1 || index>count) {
			 throw new IndexOutOfBoundsException();  
		}
		
		if(count==arr.length) {
			resize();
		}
		for(int i=count;i>index; i--) {
			arr[i]=arr[i-1];
			
		}
		arr[index]=e;
		count++;
	}
	
	public Object remove(int index) {
		if(index<=-1 || index>count) {
			 throw new IndexOutOfBoundsException();  
		}
		Object temp = arr[index];
		for(int i=index;i<count-1; i++) {
			arr[i]=arr[i+1];
		}
		count--;
		return temp;
	}
	
	
	public void resize() {
		Object[] temp= new Object[(arr.length*3)/2 +1];
		for(int i=0; i<count; i++) {
			temp[i]=arr[i];
		}
		arr=temp;
		
	}
	public void set(Object e, int index) {
		if(index<=-1 || index>count) {
			 throw new IndexOutOfBoundsException();  
		}
		arr[index]=e;
	}
	
	public Object get(int index) {
		if(index<=-1 || index>count) {
			 throw new IndexOutOfBoundsException();  
		}
		return arr[index];
	}
}
