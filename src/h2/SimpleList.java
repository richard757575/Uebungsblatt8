package h2;

//diese denkweise chekecken anhand dieses und dem alten blatt von objekten objektattributen/methoden oder eben klassenattributen und hier alles diesews ganze objektorientierte progammieren checken ist wichtig
public class SimpleList {
	public Node head;

	public SimpleList() {
		this.head = new Node(Integer.MIN_VALUE);

	}

	public Node getFirst() {// mit this. oder mit eingabe parameter?? ich glaube this.
		if (this.head.next != null) // this meint ein objekt Simplelist also eine liste aus objekten Node
		{
			return this.head.next;
		}
		if (this.head.next == null) {
			return null;
		}
		return null; // das schlau ans ende weil sonnst käme ein fehler weilk die returns in
						// if-schleifen sind ..aber wir wissen das sicher eine von den beiden schleifen
						// ausgeführt wird deswegen wird das am ende nie ausgeführt
	}

	public Node getLast() {
		Node NodeDurchlauf = this.head; // referenz?
		if (NodeDurchlauf.next == null) {
			return null;
		}

		while (NodeDurchlauf.next != null) {
			NodeDurchlauf = NodeDurchlauf.next;
		}
		return NodeDurchlauf;
	}

	public void append(int newValue) {
		Node x = new Node(newValue); // was soll die referenz davon sein??? der name also
		Node letztes = this.getLast();// funktioniert das oder macht man damit eine kopie von dem node und fügt das
										// garnicht ans letzte??
		if (letztes == null) {
			head.next = x;
		} else {
			letztes.next = x;
		}
	}

	// was ist der sinn von findFirst? weil es gibt ein Node zurück aber die sind ja
	// nicht nummeriert so also man kann node.value machen aber natürlich das ist
	// der value den man getestet hat ------>>>man kann noch node.next und
	// .next.next so die umgebung printen theoretisch um das herauszufinden ob es
	// das erste war
	public Node findFirst(int value) {
		Node NodeDurchlauf = this.head.next; // ist das dann eine referenz oder der echte head node
		while (NodeDurchlauf != null) {
			if (NodeDurchlauf.value == value) {
				return NodeDurchlauf;
			}
			NodeDurchlauf = NodeDurchlauf.next;
		}
		return null;
	}

	public boolean insertAfter(int preValue, int newValue) {
		if (this.findFirst(preValue) == null) {
			return false;
		}
		Node preNode = this.findFirst(preValue);
		Node x = new Node(newValue);
		Node NodeHinterPreNode = preNode.next;
		x.next = NodeHinterPreNode;
		preNode.next = x;
		return true;

	}

	public boolean delete(int value) {
		if (this.findFirst(value) == null) {
			return false;
		}
		Node vorGelöschtem = this.head;
		while (vorGelöschtem.next != null) {
			if (vorGelöschtem.next.value == value) {
				Node Gelöschtes = vorGelöschtem.next;
				vorGelöschtem.next = Gelöschtes.next;
				return true;
			}
			vorGelöschtem = vorGelöschtem.next;
		}

		return false;
	}

}
