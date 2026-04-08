import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordCheckerTest {

  @Test
  void shouldReturnFalseWhenProvidedAnEmptyPassword() {
    // arrange
    PasswordChecker checker = new PasswordChecker();

    // act
    boolean result = checker.validatePassword("");

    // assert
    assertFalse(result);
  }

  @Test
  void shouldReturnFalseWhenHasTextAndNoDigits(){
    // arrange
    PasswordChecker checker = new PasswordChecker();

    // act
    boolean result = checker.validatePassword("notEmptyYay");

    // assert
    assertFalse(result);
  }

  @Test
  void shouldReturnFalseWhenHasDigitsAndNoText(){
    // arrange
    PasswordChecker checker = new PasswordChecker();

    // act
    boolean result = checker.validatePassword("00000");

    // assert
    assertFalse(result);
  }

  @Test
  void shouldReturnTrueWhenHasTextAndDigits(){
    // arrange
    PasswordChecker checker = new PasswordChecker();

    // act
    boolean result = checker.validatePassword("notEmptyYay0");

    // assert
    assertTrue(result);
  }

  //Longer than 8 characters but no letters

  @Test
  void shouldReturnFalse9CharsNoLetters(){
    // arrange
    PasswordChecker checker = new PasswordChecker();

    // act
    boolean result = checker.validatePassword("======12=");

    // assert
    assertFalse(result);
  }

  //Longer than 8 characters but no numbers
  @Test
  void shouldReturnFalse9CharsNoNumbers(){
    // arrange
    PasswordChecker checker = new PasswordChecker();

    // act
    boolean result = checker.validatePassword("iamlonggg");

    // assert
    assertFalse(result);
  }
  //Numbers and letters but less than 8 characters
//  Numbers but no letters and less than 8 characters
//  Letters but no numbers and less than 8 characters
  @Test
  void shouldReturnFalseNumbersAndLettersButLessThan8Char(){
    // arrange
    PasswordChecker checker = new PasswordChecker();

    // act
    boolean result = checker.validatePassword("short01");

    // assert
    assertFalse(result);

    // act
    result = checker.validatePassword("999");

    // assert
    assertFalse(result);

    // act
    result = checker.validatePassword("aaa");

    // assert
    assertFalse(result);
  }
}
