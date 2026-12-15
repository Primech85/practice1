import static org.junit.jupiter.api.Assertions.assertEquals;

import by.primech85.modul1.ReverseLetter;
import org.junit.jupiter.api.Test;

public class TestMain {
  private final ReverseLetter letter = new ReverseLetter();

  @Test
  void defaultLetter() {
    String str = "J@va the be$t!123";
    String result = letter.reverseLetter(str);
    assertEquals("t@eb eht av$J!123", result);
  }

  @Test
  void emptyLetter() {
    String str = "";
    String result = letter.reverseLetter(str);
    assertEquals(null, result);
  }

  @Test
  void nullLetter() {
    String str = null;
    String result = letter.reverseLetter(str);
    assertEquals(null, result);
  }

  @Test
  void oneSymbolLetter() {
    String str = "a";
    String result = letter.reverseLetter(str);
    assertEquals("a", result);
  }

  @Test
  void nothingLetter() {
    String str = "123 !@#";
    String result = letter.reverseLetter(str);
    assertEquals("123 !@#", result);
  }

  @Test
  void fullLetter() {
    String str = "abcd";
    String result = letter.reverseLetter(str);
    assertEquals("dcba", result);
  }

  @Test
  void registerLetter() {
    String str = "AbCd";
    String result = letter.reverseLetter(str);
    assertEquals("dCbA", result);
  }

  @Test
  void specialCharactersLetter() {
    String str = "123!J@va$456";
    String result = letter.reverseLetter(str);
    assertEquals("123!a@vJ$456", result);
  }
}
