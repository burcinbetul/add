public class LinkedList {
    private Node head;
    private Node tail;
    public LinkedList(){
        head = null;
        tail = null;
    }
    public void add(int data){
        Node newNode = new Node(data);
        if(head == null ){
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next = newNode;
            tail = newNode;
        }
    }

    public void addToMiddle(int data,int index){
        Node newNode = new Node(data);

        if(head == null && index == 0){
            head = newNode;
            tail = newNode;
        }
        else if(head != null && index == 0){
            Node temp = head;
            head = newNode;
            newNode.next = temp;
        }
        else{
            int n = 0;
            Node temp = head;
            Node temp2 = head;
            while (temp != null){
                n++;
                temp2 = temp;
                temp = temp.next;
            }
            if(n == index){
                temp2.next = newNode;
                newNode.next = temp;
            }
            else{
                int i = 0;
                temp = head;
                temp2 = head;
                while (i != index){
                    temp2 = temp;
                    temp = temp.next;
                    i++;
                }
                temp2.next = newNode;
                newNode.next = temp;
            }
        }

    }
    public void print(){
        Node temp = head;
        while (temp != null){
            System.out.print(temp.data + "->");
            temp = temp.next;
        }
        System.out.print("end");
    }

}
