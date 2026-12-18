class Solution 
{
    public static int binarySearchAL(ArrayList<Integer> list, int k) 
    {
        // code here
        int left = 0;
        int right = list.size() - 1;
        while(left <= right)
        {
            int mid = left + (right - left) / 2;
            if(list.get(mid) == k)
            {
                return mid;
            }
            else if(list.get(mid) < k)
            {
                left = mid + 1;
            }
            else
            {
                right = mid - 1;
            }
        }
        return -1;
        
        
        // Integer arr[] = list.toArray(new Integer[0]);
        // int result = Arrays.binarySearch(arr, k);
        // return (result >= 0) ? result : -1;
        
        
        // int index = Collections.binarySearch(list, k);
        // return index >= 0 ? index : -1;
        
        
        // for(int i : list)
        // {
        //     if(i == k)
        //     {
        //         return list.indexOf(i);
        //     }
        // }
        // return -1;
        
        
        // if(list.contains(k))
        // {
        //     return list.indexOf(k);
        // }
        // return -1;
    }
}