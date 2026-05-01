public class LinkedList {
    Node head;
    Node tail;

    // intialize the linkendlist;

    public LinkedList() {
        head = tail =  null;
    }

    // ver is a boolean to check if you want to search vertically or horizontally

    public Node findNode(Node header, int info, boolean ver){
        Node current = header;
        while(current != null && current.info != info){
            if (ver)
                current = current.down;
            else
                current = current.right;
        }

        return current;
    }


    public void addNode(Node header,int info, boolean ver){
            if (head == null){
                head = tail = new Node(info);
            }
            else{
                Node node = new Node(info);

                if (ver){
                    tail.down = node;
                    node.up = tail;
                    tail = node;
                }
                else{
                    tail.right = node;
                    node.left = tail;
                    tail = node;
                }
            }
    }

    private void print(String message){
        System.out.println(message);
        System.out.println("----------------------------------------------------------");
    }
}
