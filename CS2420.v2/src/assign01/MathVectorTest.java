package assign01;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * This tester class assesses the correctness of the MathVector class.
 * 
 * IMPORTANT NOTE: The tests provided to get you started rely heavily on a 
 *                 correctly implemented equals method.  Be careful of false
 *                 positives (i.e., tests that pass because your equals method
 *                 incorrectly returns true). 
 * 
 * @author CS 2420 course staff and Noah Stremme
 * @version August 22, 2024
 */
public class MathVectorTest {
	
	private MathVector rowVec, unitVec, colVec;

	@BeforeEach
	public void setUp() throws Exception {
		// Creates a row vector with three elements: 3.0, 1.0, 2.0
		rowVec = new MathVector(new double[][]{{3, 1, 2}});
		
		// Creates a row vector with three elements: 1.0, 1.0, 1.0
		unitVec = new MathVector(new double[][]{{1, 1, 1}});
		
		// Creates a column vector with five elements: -11.0, 2.5, 36.0, -3.4, 7.1
		colVec = new MathVector(new double[][]{{-11}, {2.5}, {36}, {-3.4}, {7.1}});		
	}
	
	@Test
	public void createVectorFromMatrix() {
	  double arr[][] = {{1, 2}, {3, 4}};
	  assertThrows(IllegalArgumentException.class, () -> { new MathVector(arr); });
	}
	
	@Test
	public void createVectorFromJaggedArray() {
	  double arr[][] = {{1}, {2}, {3}, {4, 5}, {6}, {7}};
	  assertThrows(IllegalArgumentException.class, () -> { new MathVector(arr); });
	}
	
	@Test
	public void smallColVectorToString() {
		String expected = "-11.0\n2.5\n36.0\n-3.4\n7.1";
		assertEquals(expected, colVec.toString());		
	}
	
	@Test
	public void smallRowVectorEquality() {
		assertTrue(rowVec.equals(new MathVector(new double[][]{{3, 1, 2}})));
	}
	
	@Test
	public void smallRowVectorInequality() {
		assertFalse(rowVec.equals(unitVec));
	}
	
	@Test
	public void scaleSmallColVector() {
		MathVector expected = new MathVector(new double[][]{{-27.5}, {6.25}, {90}, {-8.5}, {17.75}});
		colVec.scale(2.5);
		assertTrue(expected.equals(colVec));
	}

	@Test
	public void scaleWithZeroFactor() {
		MathVector vec = new MathVector(new double[][]{{3.0, 4.0}});
		MathVector expected = new MathVector(new double[][]{{0.0, 0.0}});
		vec.scale(0.0);
		assertTrue(expected.equals(vec));
	}

	@Test
	public void scaleWithNegativeFactor() {
		MathVector vec = new MathVector(new double[][]{{-3.0, 4.0}});
		MathVector expected = new MathVector(new double[][]{{6.0, -8.0}});
		vec.scale(-2.0);
		assertTrue(expected.equals(vec));
	}
	
	@Test
	public void transposeSmallRowVector() {
		MathVector expected = new MathVector(new double[][]{{3}, {1}, {2}});
		assertTrue(expected.equals(rowVec.transpose()));
	}

	@Test
	public void transposeZeroVector() {
		MathVector zeroVec = new MathVector(new double[][]{{0.0, 0.0}});
		MathVector expected = new MathVector(new double[][]{{0.0}, {0.0}});
		assertTrue(expected.equals(zeroVec.transpose()));
	}
	
	@Test
	public void addRowAndColVectors() {
	  assertThrows(IllegalArgumentException.class, () -> { rowVec.add(colVec); });
	}
	
	@Test
	public void addSmallRowVectors() {
		MathVector expected = new MathVector(new double[][]{{4, 2, 3}});
		assertTrue(expected.equals(rowVec.add(unitVec)));		
	}

	@Test
	public void addZeroVectors() {
		MathVector vec = new MathVector(new double[][]{{3.0, 4.0}});
		MathVector zeroVec = new MathVector(new double[][]{{0.0, 0.0}});
		assertTrue(vec.equals(vec.add(zeroVec)));
	}

@Test
	public void addNegativeValues() {
		MathVector vec1 = new MathVector(new double[][]{{-8.0, 4.0}});
		MathVector vec2 = new MathVector(new double[][]{{5.0, -1.0}});
		MathVector expected = new MathVector(new double[][]{{-3.0, 3.0}});
		assertTrue(expected.equals(vec1.add(vec2)));
	}

	@Test
	public void dotProductSmallRowVectors() {
		assertEquals(3.0 * 1.0 + 1.0 * 1.0 + 2.0 * 1.0, rowVec.dotProduct(unitVec));		
	}

	@Test
	public void dotProductZeroVector() {
		MathVector vec = new MathVector(new double[][] {{3.0, 4.0}});
		MathVector zeroVec = new MathVector(new double[][]{{0.0, 0.0}});
    	assertEquals(0.0, vec.dotProduct(zeroVec));
	}

	@Test
	public void dotProductNegativeValues() {
		MathVector vec1 = new MathVector(new double[][]{{-8.0, 11.0}});
		MathVector vec2 = new MathVector(new double[][]{{3.0, -9.0}});
		assertEquals((-8.0 * 3.0) + (11.0 * -9.0), vec1.dotProduct(vec2));
	}
	
	@Test
	public void smallRowVectorMagnitude() {
		assertEquals(Math.sqrt(3.0 * 3.0 + 1.0 * 1.0 + 2.0 * 2.0), rowVec.magnitude());		
	}
	
	@Test
	public void smallRowVectorNormalize() {
		double length = Math.sqrt(3.0 * 3.0 + 1.0 * 1.0 + 2.0 * 2.0);
		MathVector expected = new MathVector(new double[][]{{3.0 / length, 1.0 / length, 2.0 / length}});
		rowVec.normalize();
		assertTrue(expected.equals(rowVec));		
	}

	@Test
	public void testNormalizeNegativeValues() {
		double length = Math.sqrt(-3.0 * -3.0 + -4.0 * -4.0);
		MathVector expected = new MathVector(new double[][]{{-3.0 / length, -4.0 / length}});
		MathVector vec = new MathVector(new double[][]{{-3.0, -4.0}});
		vec.normalize();
		assertTrue(expected.equals(vec));
	}

	@Test
	public void testNormalizeMixedValues() {
		double length = Math.sqrt(5.0 * 5.0 + (-4.0) * (-4.0));
		MathVector expected = new MathVector(new double[][]{{5.0 / length, -4.0 / length}});
		MathVector vec = new MathVector(new double[][]{{5.0, -4.0}});
		vec.normalize();
		assertTrue(expected.equals(vec));
	}

	@Test
	public void testNormalizeSameValues() {
		double length = Math.sqrt(83.0 * 83.0 + 83.0 * 83.0);
		MathVector expected = new MathVector(new double[][]{{83.0 / length, 83.0 / length}});
		MathVector vec = new MathVector(new double[][]{{83.0, 83.0}});
		vec.normalize();
		assertTrue(expected.equals(vec));
	}	
}