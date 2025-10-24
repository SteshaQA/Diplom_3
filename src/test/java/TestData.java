import com.github.javafaker.Faker;

public class TestData {

        public static Faker user = new Faker();

        public static final String EMAIL = user.internet().emailAddress();
        public static final String PASSWORD = user.regexify("[a-zA-Z0-9]{8}");
        public static final String NAME = user.name().firstName() + System.currentTimeMillis();

        public static String getEmail(){
            return user.internet().emailAddress();
        }

        public static String getPassword(){
            return user.regexify("[a-zA-Z0-9]{8}");
        }

        public static String getName(){
            return user.name().firstName() + System.currentTimeMillis();
        }

    }
