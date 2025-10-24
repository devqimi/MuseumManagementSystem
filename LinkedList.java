public class LinkedList<E>{
    private Node<E> head, current, tail;
    protected int size = 0;
    
    public LinkedList(){
        head = current = tail = null;
    }
    public void insertAtFront(E data){
        Node<E> newNode = new Node<E>(data);
        newNode.next = this.head;
        this.head = newNode;
        if(this.tail == null){
            this.tail = this.head;
        }
        size++;
    }
    public void insertAtBack(E data){
        Node<E> newNode = new Node<E>(data);
        if(this.tail == null){
            this.head = this.tail = newNode;
        }
        else{
            this.tail.next = newNode;
            this.tail = this.tail.next;
        }
        size++;
    }
    public E removeFirst(){
        if(this.isEmpty()){
            return null;
        }else{
            this.current = this.head;
            this.head = this.head.next;
            if(this.head == null){
                this.tail = null;
            }
            size--;
            return current.data;
        }
    }
    public E getHead(){
        if(this.isEmpty()){
            return null;
        }
        else{
            this.current = this.head;
            return this.current.data;
        }
    }
    public E getNext(){
        if(this.current == this.tail){
            return null;
        }
        else{
            this.current = this.current.next;
            return this.current.data;
        }
    }
    public int size(){
        return size;
    }
    public boolean isEmpty(){
        return head == null;
    }
}