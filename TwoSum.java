import java.util.*;

public class TwoSum
{
    public static void main(String args[])
    {
        Scanner A=new Scanner(System.in);

        System.out.println("Enter target value: ");
        int target= A.nextInt();

        int arr[]={2, 4, 8, 17};
        int left=0;
        int right=arr.length-1;

        while(left<right)
        {
            int sum= arr[left]+arr[right];

            if(sum<target)
            {
                left++;
            }
            if(sum>target)
            {
                right--;
            }
            if(sum==target)
            {
                System.out.println("Indexes: "+ left+ ";"+ right);
                break;
            }
        }
        A.close();
    }
}