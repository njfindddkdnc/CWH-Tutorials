package Chapter3_Strings;
import jdk.swing.interop.SwingInterOpUtils;

import java.util.Locale;

public class String_methods {
    static void main() {
        //trim function remove all leading trailing spaces but not remove space between spaces
        String name="Nitin";
        /*System.out.println(name.length());
        System.out.println(name.trim());
        System.out.println(name.length());
        System.out.println(name);
        System.out.println(name.trim());*/
        //it excludes last character till which we ranged the string while using name.substring
        //System.out.println(name.substring(1,4));
        String editedName=name.replace("i","ee");
        /*System.out.println(editedName);
        String editedName1=name.replace('i','e');
        System.out.println(editedName1);
        System.out.println(name);
        System.out.println(name.indexOf("Ni"));
        System.out.println(name.indexOf("t"));*/
        System.out.println(name.equalsIgnoreCase("niTIn"));

    }
}