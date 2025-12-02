//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(2);
        ll.add(3);
        ll.add(5);
        ll.add(9);
        ll.add(11);
        ll.add(13);
        ll.add(18);
        ll.print();
        System.out.println();
        ll.addToMiddle(10,4);
        ll.print();


    }
}