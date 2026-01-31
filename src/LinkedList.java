
public class LinkedList<T> implements List<T>{
	Node<T> head;

	public void add(T data) {
		if (head == null) {
			head = new Node<T>(data);
			return;
		}
		Node<T> current = head;
		while (current.getNext() != null) {
			current = current.getNext();
		}
		current.setNext(new Node<T>(data));
	}

	public void delete(T data) {
		if (head == null)
			return;
		if (head.getData() == data) {
			head = head.getNext();
			return;
		}
		Node<T> current = head;
		while (current.getNext() != null) {
			if (current.getNext().getData() == data) {
				current.setNext(current.getNext().getNext());
				return;
			}
			current = current.getNext();
		}
	}
	
	public void display() {
		Node<T> tmp = head;
		while (tmp != null) {
			
			System.out.println(tmp.getData());
			tmp = tmp.getNext();
		}
	}
	
}
