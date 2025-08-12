import java.util.LinkedList;

public class RetrieveLastElement {

	public static void main(String[] args) {
     LinkedList<String> L=new LinkedList<String>();
		
		L.add("Red");
		L.add("Green");
		L.add("Black");
		L.add("White");
		L.add("Pink");
		
		
		System.out.println("Orignal linked list:"+L);
		
		System.out.println("Last element in the list: "+L.peekLast());
		
		
		System.out.println();
		System.out.println("Original linked list: "+L);


	}

}
