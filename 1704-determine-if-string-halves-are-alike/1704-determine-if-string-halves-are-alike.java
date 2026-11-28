class Solution {
    public boolean halvesAreAlike(String s)
    {
        int n=s.length();
        int v1=0;
        int con1=0;
        int v2=0;
        int con2=0;
        for(int i=0;i<n/2;i++)
        {
            char c=s.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
            {
                v1++;
            }
            else
            {
                con1++;
            }

        }
        for(int i=n/2;i<n;i++)
        {
            char c=s.charAt(i);
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u'||c=='A'||c=='E'||c=='I'||c=='O'||c=='U')
            {
                v2++;
            }
            else
            {
                con2++;
            }
        }
        if(v1==v2 && con1==con2)
        {
            return true;
        }
        return false;
    }
}