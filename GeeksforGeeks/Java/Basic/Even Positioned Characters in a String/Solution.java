class Solution
{
    public String getEvenCharacters(String s) 
    {
        // code here
        StringBuilder sb = new StringBuilder();
        for(int i=0; i<s.length(); i++)
        {
            if(i % 2 == 0)
            {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
        
        
        // String result = "";
        // for(int i =0; i<s.length(); i+=2)
        // {
        //     result += s.charAt(i);
        // }
        // return result;
    }
}