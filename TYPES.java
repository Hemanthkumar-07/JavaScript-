class TYPES {
    public static void main(String args[]){
        int a = 7, b = 9; // 4Byte
        short A = 90 ;//2Byte 
        byte    V=90;// 1Byte
        long B = 80; //8Byte
    
        float c,d ,f;// float
        c=d=f=9.12344566f;
        double g = 8.7654327856789456d;//double
        Boolean aa=true;
        
        System.out.println("z = " + (a + b));
        System.out.println(A);
         System.out.println(V);
         System.out.println(B);
         System.out.println(c+f*g);
          System.out.println(g);
          System.out.println(aa);
           System.out.println(Short.SIZE);
           System.out.println(Byte.SIZE);
           System.out.println(Integer.SIZE);
           System.out.println(Long.SIZE);  
    }
}