public class secondLargest {
    public static void seclarg(int array[])
    {
        int largest=Integer.MIN_VALUE;
        int seclargest=Integer.MIN_VALUE;
        for(int i=0;i<array.length;i++)
            {
            if(array[i]>seclargest)
                {
                seclargest=largest;
                largest=array[i];
            }
           else if( array[i]>seclargest && array[i]!=largest)
            {
            seclargest=array[i];
         }
        }
        System.out.println(seclargest);
    }
    public static void main(String[] args) {
        int array[]={1,4,6,7};
        seclarg(array);
        
    }
    
}
