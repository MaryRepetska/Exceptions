import org.junit.Test;

public class Main {

    public static void main(String[] args) {
    }

    @Test
    public void regUser() {
        UserRegistration registration = new UserRegistration();

        try {
            registration.registerUser(19);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage() + "Помилка реєстрації");
        }
        try {
            registration.registerUser(13);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage() + "Помилка реєстрації");
        }
    }

    @Test
    public void mathException() {
        int x = 10;
        int s = 0;
        int a = 12;
        int b = 6;
        try {
            int result2 = a / b;
            System.out.println(result2);
            int result = x / s;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("mistake");
        }
    }

    @Test
    public void pointerExcep() {

        String[] fruit = new String[3];
        fruit[0] = "apple";
        fruit[1] = null;
        fruit[2] = " pear";

        try {
            System.out.println(fruit[1].length());
        } catch (NullPointerException e) {
            System.out.println("помилка. Елемент масиву є null");
        }
    }

    @Test
    public void myException() {
        UserRegistration registration = new UserRegistration();
        String password = "qwe";
        try {
            registration.passwordSize(password);
        } catch (WeakPasswordException w) {
            System.out.println("Помилка" + w.getMessage());
        } finally {
            System.out.println("Надійний пароль");
        }

    }
}