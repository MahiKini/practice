



class Queue{
private int maxSize;
private int[]queueArray;
private int front;
private int rear;
private int nItem;

public Queue(int size){
    maxSize = size;
    queueArray = new int[maxSize];
    front =0;
    rear = -1;
    nItem = 0;
}
public void enqueue(int value){
    if (rear == maxSize -1){
        rear =-1;
    }
    queueArray[++rear]= value;
    nItem++;
}
public int dequeue(){
    if(nItem==0){
        System.out.println("Queue is Empty");
        return -1;
    }
    int temp = queueArray[front++];
    if(front == maxSize){
        front = 0;
    }
    nItem--;
    return temp;
}
public int peek(){
    return queueArray[front];
}
public boolean isEmpty(){
    return (nItem == 0);
}
public boolean isFull(){
    return (nItem == maxSize);
}
}
public class DS{
    public static void main(String []args){
        Queue queue = new Queue(5);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(4);
        queue.enqueue(5);
         System.out.println("Front element is:"+queue.peek());
         System.out.println("Remove element is:"+queue.dequeue());
         System.out.println("Queue element is:"+queue.isEmpty());

    }
}











