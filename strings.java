
import java.util.Scanner;

public class strings {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String name = sc.nextLine();
        // System.out.println("My name is:"+name);
        //concatenation
        // String first_name = sc.next();
        // String last_name = sc.next();
        // String full_name = first_name+" "+last_name;
        // System.out.println(full_name);

        //length
        // System.out.println(full_name.length());

        //charAt
        // for(int i=0;i<full_name.length();i++){
        //     System.out.println(full_name.charAt(i));
        // }
        //compare
        // String n1= "james";
        // String n2 = "james";
        // if(n1.compareTo(n2)==0){
        //     System.out.println("sTRINGS ARE EQUAL");
        // }

        //strinbuilder
        // StringBuilder sb = new StringBuilder("h");
        // System.out.println(sb);
        // sb.append('e');
        // sb.append('l');
        // sb.append('l');
        // sb.append('o');
        // System.out.println(sb);

    //     System.out.println(sb);

    //     System.out.println(sb.charAt(0));

    //    sb.setCharAt(0, 'P');
    //    System.out.println(sb);
    //    sb.insert(0, 'S');
    //    System.out.println(sb);



//examples string reverse
 String originalString = "Hello World";

        // Step 1 & 2: Create StringBuilder and reverse
        StringBuilder stringBuilder = new StringBuilder(originalString);
        stringBuilder.reverse();

        // Step 3: Convert back to String
        String reversedString = stringBuilder.toString();

        System.out.println("Original String: " + originalString);
        System.out.println("Reversed String: " + reversedString);
}
}