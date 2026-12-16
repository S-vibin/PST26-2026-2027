class Node {
   int data;
   Node next; 
   Node(int data){
    this.data=data;
   }
  }
class CircularLinkedList{
     Node head;
     Node tail;
     void insertAtBeging(int data){
      Node nn=new Node(data);
      if(head==null){
        head=nn;
        tail=nn;
        tail.next=head;
        return;
      }
        nn.next=head;
        head=nn;
        tail.next=head;
      
     }
      void insertAtEnd(int data){
      Node nn=new Node(data);
      if(head==null){
        head=nn;
        tail=nn;
        tail.next=head;
        return;
      }
        tail.next=nn;
        tail=nn;
        tail.next=head;
      
     }
     void display(){
       if(head==null){
           System.out.println("list is empty");
           return; 
       }
       Node temp=head;
       do { 
           System.out.print(temp.data+ "->");
           temp=temp.next;
       } while (temp!=head);
       System.out.println("connected with head");
     }
    }
    
public class addingonFirst{
  public static void main(String[] args) {
       CircularLinkedList cll = new CircularLinkedList();
        cll.insertAtBeging(45);
        cll.insertAtBeging(56);
        cll.insertAtBeging(58);
        cll.insertAtEnd(85);
        cll.insertAtEnd(15);
        cll.insertAtEnd(65);
        cll.display();
    }  
}
