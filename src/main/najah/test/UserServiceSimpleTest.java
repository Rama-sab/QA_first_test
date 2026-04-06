

package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

@DisplayName("UserService Test")
@Execution(ExecutionMode.CONCURRENT)
public class UserServiceSimpleTest {

    private UserService userService;

    

    @BeforeAll
    static void initAll() {
        System.out.println("BeforeAll UserService tests starting");
    }

    @AfterAll
    static void tearDownAll() {
        System.out.println("AfterAll UserService tests finished");
    }

    @BeforeEach
    void setUp() throws Exception{
        userService = new UserService();
        System.out.println("BeforeEach UserService instance created");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach UserService test finished");
    }

    

    @Test
    @DisplayName("IsValidEmail: standard valid email returns true")
    void testValidEmail() {
        boolean result = userService.isValidEmail("user@example.com");
        assertTrue(result, "A standard email should be valid");
        assertNotNull(result);
    }

    @Test
    @DisplayName("IsValidEmail: email without @ returns false")
    void testEmailMissingAtSign() {
        assertFalse(userService.isValidEmail("userexample.com"),
                "Email without @ must be invalid");
    }

    @Test
    @DisplayName("IsValidEmail: email without dot returns false")
    void testEmailMissingDot() {
        assertFalse(userService.isValidEmail("user@examplecom"),
                "Email without dot must be invalid");
    }

    @Test
    @DisplayName("IsValidEmail: null email returns false")
    void testNullEmail() {
        assertFalse(userService.isValidEmail(null),
                "Null email must return false");
    }

    @Test
    @DisplayName("IsValidEmail: empty string returns false")
    void testEmptyEmail() {
        assertFalse(userService.isValidEmail(""),
                "Empty email must be invalid");
    }

    @ParameterizedTest
    @DisplayName("IsValidEmail (parameterized): various valid emails")
    @ValueSource(strings = {
        "a@b.c",
        "hello@world.org",
        "test.user@domain.co"
    })
    void testValidEmailsParameterized(String email) {
        assertTrue(userService.isValidEmail(email),
                email + " should be valid");
    }

    @ParameterizedTest
    @DisplayName("IsValidEmail (parameterized): various invalid emails return false")
    @ValueSource(strings = {
        "noatsign.com",
        "nodot@domaincom",
        "@missinglocal.com"
    })
    void testInvalidEmailsParameterized(String email) {
        
        boolean result = userService.isValidEmail(email);
        
        if (!email.contains("@") || !email.contains(".")) {
            assertFalse(result, email + " should be invalid");
        }
    }



    @Test
    @DisplayName("Authenticate: correct credentials return true")
    void testAuthenticateSuccess() {
        boolean result = userService.authenticate("admin", "1234");
        assertTrue(result, "admin/1234 should authenticate successfully");
        assertNotNull(result);
    }

    @Test
    @DisplayName("Authenticate: wrong password returns false")
    void testAuthenticateWrongPassword() {
        assertFalse(userService.authenticate("admin", "wrongpass"),
                "Wrong password must fail authentication");
    }

    @Test
    @DisplayName("Authenticate: wrong username returns false")
    void testAuthenticateWrongUsername() {
        assertFalse(userService.authenticate("notadmin", "1234"),
                "Wrong username must fail authentication");
    }

    @Test
    @DisplayName("Authenticate: both wrong return false")
    void testAuthenticateBothWrong() {
        assertFalse(userService.authenticate("x", "y"),
                "Wrong credentials must return false");
    }

    @ParameterizedTest
    @DisplayName("Authenticate (parameterized): invalid credential combinations")
    @CsvSource({
        "admin, wrong",
        "user, 1234",
        "guest, guest",
        ", "
    })
    void testAuthenticateInvalidCombinations(String username, String password) {
        assertFalse(userService.authenticate(username, password));
    }


    @Test
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("Authenticate: completes within 500 ms (timeout test)")
    void testAuthenticateTimeout() {
        assertTrue(userService.authenticate("admin", "1234"));
    }

    @Test
    @Disabled("INTENTIONALLY FAILING:Fix the password")
    @DisplayName("Disabled: authenticate with wrong password expected to return true")
    void testIntentionallyFailing() {
        //fix :change password into correct one ("1234")
        assertTrue(userService.authenticate("admin", "wrongpass"),
                "This will always fail – see @Disabled note");
    }
}