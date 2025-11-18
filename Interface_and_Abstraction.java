interface AgeValidator {
    void checkAge(int age) throws InvalidAgeException;
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class AgeCheck implements AgeValidator {
    public void checkAge(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Invalid Age!");
        System.out.println("Valid Age");
    }
}

public class Main {
    public static void main(String[] args) {
        AgeValidator validator = new AgeCheck();
        try {
            validator.checkAge(15);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
}
