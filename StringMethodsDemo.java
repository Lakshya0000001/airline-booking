public class StringMethodsDemo {
    public static void main(String[] args) {
        
        // 1. Length
		 System.out.println("1.length");
        String college = "RAIT";
        System.out.println("String: " + college);
        System.out.println("Length: " + college.length());
		//2.char access
		System.out.println("2.char access");
        System.out.println("Character at index 2: " + college.charAt(2));
        System.out.println();

        // 3. Comparison
		System.out.println("3.comparision");
        String a = "King";
        String b = "King";
        System.out.println("Equals (case-sensitive): " + a.equals(b));
        System.out.println("Equals (ignore case): " + a.equalsIgnoreCase(b));
        System.out.println("CompareTo: " + a.compareTo(b));
        System.out.println();

        // 4. Searching
		System.out.println("4.searching");
        String s = "SlayerKing";
        System.out.println("Contains 'King'? " + s.contains("King"));
        System.out.println("Index of 'a': " + s.indexOf("a"));
        System.out.println("Starts with 'S'? " + s.startsWith("S"));
        System.out.println("Ends with 'g'? " + s.endsWith("g"));
        System.out.println();

        // 5. Case Conversion
		System.out.println("5.Case conversion");
        String word = "Rait";
        System.out.println("Uppercase: " + word.toUpperCase());
        System.out.println("Lowercase: " + word.toLowerCase());
        System.out.println();

        // 6. Substring and Modification
		System.out.println("6.substring and modification");
        String phrase = "Hello King Slayer  ";
        System.out.println("Substring (2, 7): " + phrase.substring(2, 7));
        System.out.println("Replace 'King' with 'Legend': " + phrase.replace("King", "Legend"));
        System.out.println("Trimmed: l" + phrase.trim() + "l");
        System.out.println();

        // 7. Conversion
		System.out.println("7.conversion");
        String numbers = "A-B-C";
        String[] arr = numbers.split("-");
        System.out.println("Split by '-':");
        for(String x : arr) {
            System.out.println(x);
        }
        char[] chars = word.toCharArray();
        System.out.print("Char Array: ");
        for(char c : chars) {
            System.out.print(c + " ");
        }
        System.out.println();
        System.out.println();

        // 8. Other Useful
		System.out.println("8.concat");
        String s1 = "Hello";
        String s2 = "World";
        System.out.println("Concatenation: " + s1.concat(" ").concat(s2));
		System.out.println("9.join");
        System.out.println("Join with '-': " + String.join("-", "RAIT", "CSE", "2025"));
		System.out.println("10.format");
        System.out.println("Format example: " + String.format("Name: %s, Age: %d", "Lakshya", 21));
    }
}
