import java.util.Scanner;

public class InteractiveTextCompressor {

    public static String compress(String input) {
        if (input == null || input.isEmpty()) {
            return input;
        }

        StringBuilder result = new StringBuilder();
        int count = 1;
        char currentChar = input.charAt(0);

        for (int i = 1; i < input.length(); i++) {
            char nextChar = input.charAt(i);

            if (nextChar == currentChar) {
                count++;
            } else {
                result.append(currentChar);
                if (count > 1) {
                    result.append(count);
                }
                currentChar = nextChar;
                count = 1;
            }
        }

        result.append(currentChar);
        if (count > 1) {
            result.append(count);
        }

        return result.toString();
    }

    public static String decompress(String compressed) {
        if (compressed == null || compressed.isEmpty()) {
            return compressed;
        }

        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < compressed.length()) {
            char currentChar = compressed.charAt(i);
            result.append(currentChar);
            i++;
            StringBuilder numberBuilder = new StringBuilder();
            while (i < compressed.length() && Character.isDigit(compressed.charAt(i))) {
                numberBuilder.append(compressed.charAt(i));
                i++;
            }

            if (numberBuilder.length() > 0) {
                int count = Integer.parseInt(numberBuilder.toString());
                for (int j = 1; j < count; j++) {
                    result.append(currentChar);
                }
            }
        }

        return result.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Выберите действие:");
            System.out.println("1 - Сжать текст");
            System.out.println("2 - Восстановить текст");
            System.out.println("3 - Выйти");
            System.out.print("Ваш выбор: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    compressText(scanner);
                    break;
                case "2":
                    decompressText(scanner);
                    break;
                case "3":
                    System.out.println("До свидания!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор! Пожалуйста, введите 1, 2 или 3.");
            }

            System.out.println();
        }
    }

    private static void compressText(Scanner scanner) {
        System.out.print("Введите текст для сжатия: ");
        String text = scanner.nextLine();

        if (text.isEmpty()) {
            System.out.println("Ошибка: введена пустая строка!");
            return;
        }

        String compressed = compress(text);
        System.out.println("Исходный текст:  " + text);
        System.out.println("Сжатый текст:    " + compressed);
    }

    private static void decompressText(Scanner scanner) {
        System.out.print("Введите сжатый текст для восстановления: ");
        String compressedText = scanner.nextLine();

        if (compressedText.isEmpty()) {
            System.out.println("Ошибка: введена пустая строка!");
            return;
        }

        try {
            String decompressed = decompress(compressedText);
            System.out.println("Сжатый текст:    " + compressedText);
            System.out.println("Восстановленный: " + decompressed);
        } catch (Exception e) {
            System.out.println("Ошибка: неверный формат сжатого текста!");
        }
    }
}