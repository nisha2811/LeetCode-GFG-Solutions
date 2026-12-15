class Solution 
{
    public int lengthOfLastWord(String s) 
    {
        ArrayList<String> list = new ArrayList<>(Arrays.asList(s.split("\\s+")));
        int result = list.stream().mapToInt(String::length).max().orElse(0);
        return result;
    }
}