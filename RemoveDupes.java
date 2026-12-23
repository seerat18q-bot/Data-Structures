

class RemoveDupes
{
    public static void main(String args[])
    {
        int arr[]={1, 2, 2, 3, 4, 5, 5, 5, 5, 6, 7, 8};

        int slow=0;

        for(int fast=1; fast<arr.length; fast++)
        {
            if(arr[fast]!=arr[slow])
            {
                slow++;
                arr[slow]=arr[fast];
            }
        }

        
        int count = slow + 1;

        System.out.println("Number of unique elements: " + count);

        
        System.out.println("Array after removing duplicates:");

        for(int i=0; i<count; i++)
        {
            System.out.print(arr[i] + " ");
        }
    }
}
