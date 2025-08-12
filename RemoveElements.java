import java.util.LinkedList;

public class RemoveElements {

	public static void main(String[] args) {
		LinkedList<String> L=new LinkedList<String>();
		

		L.add("Red");
		L.add("Green");
		L.add("Black");
		L.add("Pink");
		L.add("orange");
		
		System.out.println("Original linked list:"+L);
		
		L.remove(2);
		
		System.out.println();
		System.out.println("The New linked list: "+L);

	}

}
//Sample Output:The Original linked list: [Red, Green, Black, Pink, orange] 
//The New linked list: [Red, Green, Pink, orange]