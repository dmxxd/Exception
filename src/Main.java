import java.util.Scanner;

public class Main {
    // Исключение
    static class InvalidPasswordException extends RuntimeException {
        public InvalidPasswordException(String message) {
            super(message);
        }
    }

    // Проверка пароля
    static class PasswordChecker {
        public static void checkPassword(String password) {
            if (password.length() < 6) {
                throw new InvalidPasswordException("Пароль слишком короткий!");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите пароль:");
        String userPassword = sc.nextLine();

        try {
            PasswordChecker.checkPassword(userPassword);
            System.out.println("Пароль принят!");
        } catch (InvalidPasswordException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}