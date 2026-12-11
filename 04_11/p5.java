import java.util.Scanner;

public class p5 {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        String e;
        System.out.print("Enter email : ");
        e = scan.nextLine();

        //1. length
        int len = e.length();
        System.out.println("Length : " + len);

        //2. Usn
        String usn = "";
        int i;
        for(i = 0;e.charAt(i) != '@'; i++){
            usn = usn + e.charAt(i);
        }
        System.out.println("\nUsername : " + usn);

        //3. domain
        String dom = new String();
        for(int j = i+1; j < len; j++){
            dom = dom + e.charAt(j);
        }
        System.out.println("Domain - validity : " + (dom.compareTo("bmsce.ac.in") == 0 ? "yes" : "no"));

        //4. lowercase
        String lc = e.toLowerCase();
        System.out.println("Lowercase : " + lc);

        //5. given pref
        String pref = new String();
        System.out.print("Prefix : "); pref = scan.nextLine();
        System.out.println("Does it start with prefix : " + ((e.startsWith(pref)) ? "yes" : "no"));

        //6. suff
        System.out.println("Does it end with bmsce.ac.in : " + (e.endsWith("bmsce.ac.in") ? "yes" : "no"));

        //7. replaces domain
        String rep = e.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Old : " + e);
        System.out.println("New : " + rep);

        //8. specific char seq
        System.out.print("Char sequence : "); String seq = scan.nextLine();
        System.out.println("Does it contain : " + ((e.contains(seq)) ? "yes" : "no"));

        //9. whitespaces removed
        System.out.println("No Whitespaces : " + e.strip());

        //10. compare email
        System.out.print("Enter email : "); String em = scan.nextLine();
        System.out.println("Are they the same : " + ((e.compareToIgnoreCase(em) == 0) ? "yes" : "no"));

        scan.close();
    }
}
