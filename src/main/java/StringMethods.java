//import java.io.File;
//import java.io.FileNotFoundException;
// Since there are a lot of Java files needed when reading from a text file
// I usually change File above to the * symbol
// like below, this pulls every class in the io folder into you program
import java.io.*;
import java.util.Scanner;

public class StringMethods {
    public static void main(String[] args) throws FileNotFoundException {
                                        /** ^ this throws must be added when
                                         reading from a text file */

        String words = "Take the high road";

            /** the replace method  */

        String newWords = words.replace('a', 'o');
		System.out.println(words);
		System.out.println(newWords);
		System.out.println();

            /** The trim method */

        String word1 = "    Hello ";
        String word2 = " World";
		System.out.println(word1 + word2);
		System.out.println(word1.trim() + word2);
        System.out.println(word1);
		System.out.println(words.trim()); // trim does nothing if there aren't spaces
		System.out.println();





        String fruit = "peach raspberry strawberry vanilla";
            /** In the above String: the fruits are the tokens and the spaces
                 are the delimiters.
             The following 15 lines of code that separate the words
                can be shortened to one line by using the String split method
                shown on line 67 */
        String[] examp = new String[5];
        int index = 0;
        String fruitWord = "";
        for(int i = 0; i < fruit.length(); i++){
            if(fruit.charAt(i) == ' '){
                examp[index] = fruitWord;
                fruitWord = "";
                index++;
            }
            else {
                fruitWord += fruit.charAt(i);
            }
            if(i == fruit.length()-1){
                examp[index] = fruitWord;
            }
        }
            /** printing the separated fruits */
        for(int i = 0; i < examp.length; i++){
            System.out.println(examp[i]);
        }


        String[] fruits = fruit.split(" ");

		System.out.println(fruits.length);

		for(int i = 0; i < fruits.length; i++) {
			System.out.println(fruits[i]);
		}
		System.out.println();

            /** delimiters can be more than one character */
        String count = "one and two and three and four";
        String[] counts = count.split(" and ");
            /** notice the delimiter is in order of what needs to be removed */

		for(int i = 0; i < counts.length; i++) {
			System.out.println(counts[i]);
		}
		System.out.println();

            /** be sure the delimiter is spelled correctly, if I add an extra space
             nothing will be split. */

            /** multiple delimiters */

        String email = " jcarlis1@olemiss.edu-hey%there";
        String[] parts = email.trim().split("[@.%-]");


		for(int i = 0; i < parts.length; i++) {
			System.out.println(parts[i]);
		}
        System.out.println();
		System.out.println("The username is: " + parts[0]);
		System.out.println();

        Scanner keyboard = new Scanner(System.in);
        System.out.println("Enter your full name");
        String name = keyboard.nextLine();
        String letters = "";
        String[] nameSplit = name.split(" ");
        for(int i = 0; i < nameSplit.length; i++){
            letters += nameSplit[i].charAt(0);
        }
        System.out.println("Your initials are: " + letters);
        System.out.println();



            /** Reading multiple values per line from a text file */

        File file = new File("numbers.txt");

        Scanner scan = new Scanner(file);

            /** You can combine the two instantiations together */
		Scanner scan1 = new Scanner(new File("numbers.txt"));

            /**
             Now, you can now read through the file using the Scanner Object
              */
        while(scan.hasNextLine()) {

            String line = scan.nextLine();
                /** Looking at the text file, you can see that there is a space
                 at the beginning of each line, so the data will need to be
                 trimmed as well as split since they are numbers. */
            String[] tokens = line.trim().split("-");
                /** The delimiter is a hyphen.

                 Now I have the data split into a String array, I can access
                 each piece easily by an index. */

            System.out.print(tokens[0]);
            System.out.print("    " + tokens.length);
            System.out.println("    " + tokens[tokens.length - 1]);
                /**
                 ** Remember The data in a text file is always a String
                 So, to use the numbers as numbers you need to convert
                 the data into integers. */

            int value = Integer.parseInt(tokens[0]) + Integer.parseInt(tokens[1]);
            System.out.println("The value of the first two cells of the String array"
                    + " added together is: " + value);

                /** Or I could loop through the array, and add all the values together

                 Or I could test the first and last values of each line to see
                 which is bigger or if they are the same */
            int firstValue = Integer.parseInt(tokens[0]);
            int lastValue = Integer.parseInt(tokens[tokens.length - 1]);
                /** Notice above I used the array's length minus 1 to access the last
                 cell instead of placing a 2 there. Either way works for the current
                 text file, but if the amount of data on each changed, using 2 would
                 cause an error.
                 I made variables, so you could see what I was doing more easily, but
                 you don't always need to. */

            if(firstValue == lastValue) {
                System.out.println("The first value and last value are the same "
                        + firstValue);
            }
            else if(firstValue > lastValue) {
                System.out.println(firstValue + " is greater than " + lastValue);
            }
            else System.out.println(lastValue + " is greater than " + firstValue);

            System.out.println();
        }

        scan.close(); // closes the Scanner
        System.out.println();

            /** won't restart at the beginning */
//		while(scan.hasNextLine()) {
//			System.out.println("reading the data a second time" + scan.nextLine());
//		}
//        scan.close();

            /** Create new Scanner or re-instantiate the old one */

		Scanner scan2 = new Scanner(file);
		while(scan2.hasNextLine()) {
			System.out.println(scan2.nextLine());
		}
		scan2.close();
		scan = new Scanner(file);
		while(scan.hasNextLine()) {
			System.out.println(scan.nextLine());
		}
		scan.close();


        /** WARNING - NEVER close the keyboard */

    }
}
