import java.util.LinkedList;

public class RemoveFirstLast {

	public static void main(String[] args) {
		
     LinkedList<String> L=new LinkedList<String>();
		

		L.add("Red");
		L.add("Green");
		L.add("Black");
		L.add("Pink");
		L.add("orange");
		
		System.out.println("Original linked list:"+L);
		
		L.removeFirst();
		L.removeLast();
		
		System.out.println();
		System.out.println("The New linked list: "+L);

	}

}
