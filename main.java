




//Linked-List
public class main{
   public static void main(String[]args){
      LinkedList list = new LinkedList();
      list.append(1);
      list.append(2);
      list.append(3);
      list.printList();
   }
}

class Node{
   int data;
   Node next;

   Node(int data){
      this.data=data;
      this.next=null;
   }
}
class LinkedList{
   Node head ;
   //Add a new node at the end
   public void append(int data){
      if(head==null){
         head = new Node(data);
         return;
      }
      Node current = head;
      while (current.next != null){
         current = current.next;
      }
      current.next = new Node(data);
   }
   public void printList()
   {
      Node current= head;
      while(current!= null){
         System.out.println(current.data+":");
         current = current.next;
      }
      System.out.println("null");
   }
}

