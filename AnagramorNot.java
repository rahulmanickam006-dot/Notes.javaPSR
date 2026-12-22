import java.util.Arrays;
public class AnagramorNot {
    public static void main(String [] args){
        String s1="Dormitory" ;
        String s2="Dirty room" ;
        s1=s1.replaceAll(" ","");
        s2=s2.replaceAll(" ","");
        char[] c1 = s1.toCharArray();
        char[] c2 = s2.toCharArray();
        Arrays.sort(c1);
        Arrays.sort(c2);
        boolean result = Arrays.equals(c1,c2);
        if(result){
            System.out.println("The two strings are anagrams.");
        }
        else{
            System.out.println("The two strings are not anagrams.");
        }
    }
}
