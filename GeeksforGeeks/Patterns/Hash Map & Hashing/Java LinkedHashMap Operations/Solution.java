class Solution
{
    public void put(LinkedHashMap<Integer, Integer> map, int key, int value)
    {
        // code here
        map.put(key, value);
    }

    public int get(LinkedHashMap<Integer, Integer> map, int key) 
    {
        // code here
        return map.getOrDefault(key, -1);
    }

        
    public int remove(LinkedHashMap<Integer, Integer> map, int key) 
    {
        // code here
        Integer value = map.remove(key);
        if(value == null)
        {
            return -1;
        }
        return value;
    }
        

    public boolean containsKey(LinkedHashMap<Integer, Integer> map, int key)
    {
        // code here
        if(map.containsKey(key))
        {
            return true;
        }
        return false;
    }

    public int size(LinkedHashMap<Integer, Integer> map)
    {
        // code here
        return map.size();
    }

    public boolean isEmpty(LinkedHashMap<Integer, Integer> map) 
    {
        // code here
        if(map.isEmpty())
        {
            return true;
        }
        return false;
    }
}