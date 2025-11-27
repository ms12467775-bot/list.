
class Node{
    int _item;
    Node next;
    Node prev;
    Node(int item ){
        _item=item;
       next=null;
        prev=null;
    }
}
class LinkedListclass{
Node head;
boolean isEmpty() {
    return(head==null);
}
void append(int item){
Node n=new Node(item);
if(isEmpty()){
    head=n;
    return;
}
else {
    Node current;
    current=head;
    while(current.next!=null){
        current=current.next;
    }
current.next=n;
n.prev=current;//Double Linked List.


}
}
void insertfirst(int item){
    Node n=new Node(item);
    if(isEmpty()){
    head=n;
    return;
}
else {
n.next=head;
head.prev=n;
head=n;
}

}
void insertinpos(int item ,int pos){
    Node n=new Node(item);
    if(isEmpty()){
    head=n;
    return;
}
Node current=head;
for(int i=0;i<pos-1;i++){
    current=current.next;
}
n.prev=current;
n.next=current.next;
if(current.next!=null){
    current.next.prev=n;//important because it Double Linked List
}
current.next=n;

}
void DeletFirst(int item){
    if(isEmpty()){
        System.out.println("The List Is Empty .Cannot Delete");
        return;
    }
    if(head.next==null){
        head=null;
        return ;
    }
    else{
        head=head.next;
        head.prev=null;
    }

    }
    void DeletLast(int item){
Node current=head;
while(current.next!=null){
    current=current.next;
}
current.prev.next=null;
    }
void DeleteInPos(int item){
    Node current=head;
    while(current!=null){
        if(current._item==item){
current.prev.next=current.next;
if(current.next!=null){

    current.next.prev=current.prev;

}
return;
        }
        current=current.next;
    }
}



}



    public static void main(String []args){
LinkedListclass s=new LinkedListclass();
    }
