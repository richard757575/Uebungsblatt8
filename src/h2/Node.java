package h2;

public class Node {

	public Node next;
	public int value;
	
	
	public Node(int value) {			// muss der konstruktor public sein?
		this.value = value;
		this.next = null;
	}
	//kopfknoten???
	//Node(){
		//value = Integer.MIN_VALUE;
		//next = null;
	//}
}
