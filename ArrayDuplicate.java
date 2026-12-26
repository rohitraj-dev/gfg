import java.util.*;
class ArrayDuplicate
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int arr[] = {2,3,1,2,3};
        System.out.println(findDuplicates(arr));
        sc.close();
    }
    public static ArrayList<Integer> findDuplicates(int[] arr)
    {
        ArrayList<Integer> ans = new ArrayList<>();
        int n = arr.length;
        int i = 0;
        while(i<n)
        {
            int rightIdx = arr[i] - 1;
            if(arr[i] == i+1 || arr[rightIdx] == arr[i])
                i++;
            else
                swap(arr,i,rightIdx);
        }
        for(i=0; i<n; i++)
        {
            if(arr[i] != i+1)
                ans.add(arr[i]);
        }
        return ans;
    }
    private static void swap(int[] arr, int i, int j)
    {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}