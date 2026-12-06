import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Checks digit sums at the boundaries of the documented int input range. */
class DigitSumBoundaryTest {

  /** The smallest int must work even though negating that entire value would overflow. */
  @Test
  void smallestIntegerIgnoresItsSignWithoutOverflow() {
    assertEquals(47, DigitSum.digitSum(Integer.MIN_VALUE));
  }

  /** The largest positive int must include every decimal digit. */
  @Test
  void largestIntegerIncludesEveryDigit() {
    assertEquals(46, DigitSum.digitSum(Integer.MAX_VALUE));
  }
}
