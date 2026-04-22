import java.lang.reflect.Array;
import java.util.Scanner;
import java.util.Arrays;
/* Избрани задачи - 2 и 4
2.	Write a program to check if two given String is Anagram of each other.
Your function should return true if two Strings are Anagram, false otherwise.
A string is said to be an anagram if it contains the same characters and same length,
but in a different order, e.g. army and Mary are anagrams.
You can ignore cases for this problem, but you should clarify that from your interview.


4.	Create a class Animal, which holds two fields:
name: String
favouriteFood: String
Animal has one abstract method explainSelf(): String.
You should add two new classes - Cat and Dog.
Override the explainSelf() method by adding concrete animal sound on a new line.
 */
class Main {
    public static void main(String[] args) {
        Animal dog1 = new Dog("Woofie", "cats");
        Animal cat1 = new Cat("Catto", "mice");
        System.out.println(cat1.explainSelf());
        System.out.println(dog1.explainSelf());


        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String string1 = scanner.nextLine();
        System.out.print("Enter second string: ");
        String string2 = scanner.nextLine();

        System.out.println(isAnagram(string1, string2));

        scanner.close();
    }
    public static boolean isAnagram(String str1, String str2){
        str1 = str1.strip().toLowerCase();
        str2 = str2.strip().toLowerCase();
        if(str1.length() != str2.length()) return false;
        char[] charArray1 = str1.toCharArray();
        char[] charArray2 = str2.toCharArray();
        Arrays.sort(charArray1);
        Arrays.sort(charArray2);
        return Arrays.equals(charArray1, charArray2);
    }
}
