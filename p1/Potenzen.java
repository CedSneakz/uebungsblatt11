package p1;

public class Potenzen {
public static void main(String[] args) {
    System.out.println(berechnePotenzenIteratuv(2,3));
    System.out.println(berechnePotenzenRekursiv(2,5));
}
    public static float berechnePotenzenIteratuv(float b, int e) 
    {
       float c=1;
         for(int i=1; i<=e; i++) 
         {
              c=c*b;
         }
         return c;
    }

    public static float berechnePotenzenRekursiv(float b, int e) 
    {
       if(e==0) 
       {
          return 1;
       }
       else 
       {
          return b*berechnePotenzenRekursiv(b, e-1);
       }
    }
}
