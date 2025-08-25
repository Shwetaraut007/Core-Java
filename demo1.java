class Demo
{
    public static void main(String arg[])
     {
        int a=0,b=0,c=0,d=0,n=10;
       try
        {
           a = n + 4;
           b = n - 4;
           c = n / 0;
           d=n*3;
         }finally
         {
            System.out.println("Add="+a);
            System.out.println("Sub="+b);
            System.out.println("Div="+c);
            System.out.println("Multi="+d);
          }
     }

}