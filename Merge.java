import java.util.Arrays;
public class Merge {
    public static void main(String args[])
    {
        int arr1[]={1, 3, 5, 7};
        int arr2[]={2, 4, 6, 8};

        int len1=arr1.length;
        int len2=arr2.length;

        int merged[]= new int[len1+len2];

        int i=0;
        int j=0;
        int k=0;

        while(i<len1 && j<len2)
        {
            if(arr1[i]<arr2[j])
            {
                merged[k]=arr1[i];
                i++;
            }
            else
            {
                merged[k]=arr2[j];
                j++;
            }
            k++;
        }
        while(i<len1)
        {
            merged[k]=arr1[i];
            i++;
            k++;
        }
        while(j<len2)
        {
            merged[k]=arr2[j];
            j++;
            k++;
        }
        System.out.println(Arrays.toString(merged));
    }
}
