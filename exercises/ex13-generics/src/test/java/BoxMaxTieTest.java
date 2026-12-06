import static org.junit.jupiter.api.Assertions.assertSame;

import org.junit.jupiter.api.Test;

/** Checks the documented choice of the first object when comparable values tie. */
class BoxMaxTieTest {

  /** Equal values in distinct objects must return the first argument, not just an equal value. */
  @Test
  void maxReturnsFirstObjectWhenValuesCompareEqually() {
    String first = new String("same");
    String second = new String("same");

    assertSame(first, Box.max(first, second));
  }
}
