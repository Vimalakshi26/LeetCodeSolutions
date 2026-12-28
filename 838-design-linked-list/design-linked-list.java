class MyLinkedList {
    class Node{
        int value;
        Node next;
        Node(int value){
            this.value = value;
        }
    }

    Node head;
    int size = 0;


    public MyLinkedList() {
        head = null;
        size = 0;
    }
    
    public int get(int index) {
        if(index < 0 || index >= size){
            return -1;
        }
        return nodeAt(index).value;
    }
    
    public void addAtHead(int val) {
        addAtIndex(0, val);
    }
    
    public void addAtTail(int val) {
        addAtIndex(size, val);
    }
    
    public void addAtIndex(int index, int val) {
        if(index < 0 || index > size){
            return;
        }
        Node node = new Node(val);
        if(index == 0){
            node.next = head;
            head = node;
        }else{
            Node prev = nodeAt(index-1);
            node.next = prev.next;
            prev.next = node;
        }
        size++;
    }
    
    public void deleteAtIndex(int index) {
        if(index < 0 || index >= size) return;

        if(index == 0){
            head = head.next;
        }else{
            Node prev = nodeAt(index-1);
            prev.next = prev.next.next;
        }
        size--;
    }

    private Node nodeAt(int index){
        Node curr = head;
        for(int i = 0; i < index; i++){
            curr = curr.next;
        }
        return curr;
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */