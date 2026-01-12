package h1;

public class H1_main {
    
public static void main(String[] args) {
   
    Node e = new Node(null);
    Node d = new Node(e);
    Node c = new Node(d);
    Node b = new Node(c);
    Node a = new Node(b);
  }

  public static int distance(Node x, Node y){
    int distance = 0;
    Node current = x;
    while(current != null){
        if(current == y){
            return distance;
        }
        current = current.getNext();
        distance++;
    }
    return -1;

  }
  }


