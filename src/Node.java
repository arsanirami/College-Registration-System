public class Node {
    int info;
    int info2;
    Node up;
    Node down;
    Node left;
    Node right;
    int size;

    // the normal node

    public Node(int info) {
        this.info = info;
    }

    // node for enroll both student and course

    public Node(int info, int info2) {
        this.info = info;
        this.info2 = info2;

    }

}
