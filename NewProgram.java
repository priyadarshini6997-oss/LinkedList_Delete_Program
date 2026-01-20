package com.index;


public class NewProgram {
	static class Node{
		int data;
		Node next;
		Node(int data){
			this.data = data;
			this.next = null;
		}
	}

	static Node head;
	static void delete(int key)
	{
		Node temp = head;
		Node prev = null;
		
		if(temp!=null && temp.data==key) 
		{
			head=temp.next;
			return;
		}
		
		while(temp!=null && temp.data !=key)
		{
			prev=temp;
			temp=temp.next;
		}
		if(temp==null)
		{
			System.out.println("Element not found");
			return;
		}
		prev.next=temp.next;
	}
	static void printList()
	{
        Node temp = head;
        while(temp!=null)
        {
        	System.out.print(temp.data+" ");
        	temp=temp.next;
        }
        System.out.println();
	}


	public static void main(String[] args) {
		head = new Node(10);
		head.next = new Node(20);
		head.next.next = new Node(30);
		printList();
		delete(20);
		printList();
		
		
	}

}
