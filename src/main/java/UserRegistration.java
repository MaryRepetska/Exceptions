

public class UserRegistration {

    public void registerUser(int age) throws InvalidAgeException {
        if (age < 18) {
            throw new InvalidAgeException("Для реєстрації вік повинен бути не менше 18" + " ");
        } else {
            System.out.println("Користувач зареєстрований");
        }
    }

    public void passwordSize(String password) throws WeakPasswordException {

        if (password.length() < 4) {
            throw new WeakPasswordException("Закороткий пароль, придумай довший");
        }
        System.out.println("Надійний пароль");
    }
}
