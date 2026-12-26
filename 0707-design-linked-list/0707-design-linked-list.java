class MyLinkedList {
    ListNode head;
        

    public MyLinkedList() {
        head = null;
       
    }
    
    public int get(int index) {
        if(head == null){
            return -1;
        }
        ListNode temp = head;
        int count=0;
        while(temp != null){
            if(count==index){
                return temp.val;
            }
            count++;
            temp=temp.next;
        }
        return -1;

        
        
    }
    
    public void addAtHead(int val) {
        ListNode newNode=new ListNode(val);
        newNode.next=head;
        head=newNode;
        
    }
    
    public void addAtTail(int val) {
        ListNode newNode=new ListNode(val);
        if(head == null){
            head=newNode;
            return;
        }
        ListNode temp=head;
        while(temp.next !=null){
            temp=temp.next;
        }
        temp.next=newNode;
        
    }
    
    public void addAtIndex(int index, int val) {
         if(index < 0){
        return;
    }

    if(index == 0){
        addAtHead(val);
        return;
    }

    ListNode newNode = new ListNode(val);
    ListNode temp = head;
    int count = 0;

    while(temp != null && count < index - 1){

        temp = temp.next;
        count++;
    }

    if(temp == null){
        return;
    }

    newNode.next = temp.next;
    temp.next = newNode;
    }
    
    public void deleteAtIndex(int index) {
        if(head == null){
            return;
        }
        if(index==0){
            head=head.next;
            return;
        }
        ListNode temp=head;
        ListNode prev=null;
        int count =0;
        while(temp != null){
           
            if(count==index){
                prev.next=temp.next;
                break;
            }
            count++;
            prev=temp;
            temp=temp.next;
        }
        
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