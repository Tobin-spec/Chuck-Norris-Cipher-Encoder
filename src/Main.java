import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean run = true;

        do {
            System.out.println("Please input operation (encode/decode/exit):");
            String input = scanner.nextLine();
            switch (input){
                case "encode":
                    // call the encode operation
                    System.out.println("Input string:");
                    String inputString = scanner.nextLine();
                    System.out.println("Encoded string:" + "\n" + encode(inputString) + "\n");
                    break;
                case "decode":
                    // call the decode operation
                    System.out.println("Input encoded string:");
                    String encodedInput = scanner.nextLine();
                    System.out.println(decode(encodedInput));
                    break;
                case "exit":
                    run = false;
                    System.out.println("Bye!");
                    break;
                default:
                    System.out.printf("There is no '%s' operation%n%n", input);
                    break;
            }
        } while(run);

        scanner.close();
    }

    public static String decode(String userInput) {
        String[] encryptedStr = userInput.split(" ");

        String decryptedBinary = "";

        for (int i = 0; i < encryptedStr.length - 1; i+=2) {
            if ("0".equals(encryptedStr[i])) {
                for (int j = 0; j < encryptedStr[i + 1].length(); j++) {
                    decryptedBinary += "1";
                }
            } else if ("00".equals(encryptedStr[i])){
                for (int j = 0; j < encryptedStr[i + 1].length(); j++) {
                    decryptedBinary += "0";
                }
            }
        }

        if (isInvalidInput(userInput) || decryptedBinary.length() % 7 != 0) {
            return "Encoded string is not valid.\n";
        }

        String decryptedCharacters = "";
        char decryptedChar;
        String temp = "";

        for (int i = 0; i < decryptedBinary.length(); i++) {
            temp += decryptedBinary.charAt(i);
            if (temp.length() == 7) {
                decryptedChar = (char) Integer.parseInt(String.valueOf(temp), 2);
                decryptedCharacters += decryptedChar;
                temp = "";
            }
        }

        return "Decoded string:" + "\n" + decryptedCharacters + "\n";
    }

    public static String encode(String userInput) {
        char[] inputString = userInput.toCharArray();

        String binaryString = "";
        String encodedString = "";

        for (char c : inputString) {
            binaryString += String.format(Integer.toBinaryString(c).length() < 7 ? "%d" + Integer.toBinaryString(c) : Integer.toBinaryString(c), 0);
        }
        char[] binaryArray = binaryString.toCharArray();
        for (int i = 0; i < binaryArray.length; i++) {
            if (binaryArray[i] == '0') {
                encodedString += "00 ";
            } else if (binaryArray[i] == '1') {
                encodedString += "0 ";
            }

            int j = i - 1;
            do {
                encodedString += "0";
                j++;
            }
            while (j + 1 < binaryArray.length && binaryArray[j] == binaryArray[j + 1]);
            encodedString += " ";
            i = j;
        }

        return encodedString;
    }

    public static boolean isInvalidInput(String userInput) {
        String allowedChars = "0 ";
        boolean isInvalid = false;

        for (int i = 0; i < userInput.length(); i++) {
            if(!allowedChars.contains(String.valueOf(userInput.charAt(i)))) {
                isInvalid = true;
            }
        }

        if (userInput.split(" ").length % 2 != 0) {
            isInvalid = true;
        }

        return isInvalid;
    }
}
