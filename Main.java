import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        

        
        HashMap<Character, String> nato = new HashMap<>();
        
        nato.put('A', "Alpha");
        nato.put('B', "Bravo");
        nato.put('C', "Charlie");
        nato.put('D', "Delta");
        nato.put('E', "Echo");
        nato.put('F', "Foxtrot");
        nato.put('G', "Golf");
        nato.put('H', "Hotel");
        nato.put('I', "India");
        nato.put('J', "Juliett");
        nato.put('K', "Kilo");
        nato.put('L', "Lima");
        nato.put('M', "Mike");
        nato.put('N', "November");
        nato.put('O', "Oscar");
        nato.put('P', "Papa");
        nato.put('Q', "Quebec");
        nato.put('R', "Romeo");
        nato.put('S', "Sierra");
        nato.put('T', "Tango");
        nato.put('U', "Uniform");
        nato.put('V', "Victor");
        nato.put('W', "Whiskey");
        nato.put('X', "Xray");
        nato.put('Y', "Yankee");
        nato.put('Z', "Zulu");
        
        for (Character key : nato.keySet()) {
        System.out.println(key + " : " + nato.get(key));
        }
        System.out.println("_________________________________________________________________________________________");
        Scanner scanner = new Scanner(System.in);
        System.out.println("");

        System.out.print("Enter a word:");
        String word = scanner.nextLine();
        word = word.toUpperCase();


        char[] letters = word.toCharArray();

        for (char c : letters) {

        if (nato.containsKey(c)) {
        System.out.println(nato.get(c));
        }

        }

    } 
}