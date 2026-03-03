package assign01;

/**
 * This class represents a simple row or column vector of numbers. In a row
 * vector, the numbers are written horizontally (i.e., along the columns). In a
 * column vector, the numbers are written vertically (i.e., along the rows).
 * 
 * @author CS 2420 course staff and Noah Stremme (STUDENT: Replace the ?? with your first
 *         and last name.)
 * @version August 22, 2024
 */
public class MathVector {

	// 2D array to hold the numbers of the vector, either along the columns or rows
	private double[][] data;
	// set to true for a row vector and false for a column vector
	private boolean isRowVector;
	// count of elements in the vector
	private int vectorSize;

	/**
	 * Creates a new row or column vector. For a row vector, the input array is
	 * expected to have 1 row and a positive number of columns, and this number of
	 * columns represents the vector's length. For a column vector, the input array
	 * is expected to have 1 column and a positive number of rows, and this number
	 * of rows represents the vector's length.
	 * 
	 * @param data - a 2D array to hold the numbers of the vector
	 * @throws IllegalArgumentException if the numbers of rows and columns in the
	 *                                  input 2D array is not compatible with a row
	 *                                  or column vector
	 */
	public MathVector(double[][] data) {
		if(data.length == 0)
			throw new IllegalArgumentException("Number of rows must be positive.");
		if(data[0].length == 0)
			throw new IllegalArgumentException("Number of columns must be positive.");

		if(data.length == 1) {
			// This is a row vector with length = number of columns.
			this.isRowVector = true;
			this.vectorSize = data[0].length;
		}
		else if(data[0].length == 1) {
			for(int i = 1; i < data.length; i++)
				if(data[i].length != 1)
					throw new IllegalArgumentException("For each row, the number of columns must be 1.");
			// This is a column vector with length = number of rows.
			this.isRowVector = false;
			this.vectorSize = data.length;
		}
		else
			throw new IllegalArgumentException("Either the number of rows or the number of columns must be 1.");

		// Create the array and copy data over.
		if(this.isRowVector)
			this.data = new double[1][vectorSize];
		else
			this.data = new double[vectorSize][1];
		for(int i = 0; i < this.data.length; i++) {
			for(int j = 0; j < this.data[0].length; j++) {
				this.data[i][j] = data[i][j];
			}
		}
	}

	/**
	 * Generates a textual representation of this vector.
	 * 
	 * For example, "1.0 2.0 3.0 4.0 5.0" for a sample row vector of length 5 and
	 * "1.0\n2.0\n3.0\n4.0\n5.0" for a sample column vector of length 5. In both
	 * cases, notice the lack of a newline or space after the last number.
	 * 
	 * @return textual representation of this vector
	 */
	public String toString() {
		// Create String Builder
		StringBuilder sb = new StringBuilder();

		for (int row = 0; data.length > row; row++) {
			for (int col = 0; data[row].length > col; col++) {
				sb.append(data[row][col]);
				// Add space if there are more elements
				if (col < data[row].length - 1)
					sb.append(" ");
			}

			if (row < data.length - 1) {
				sb.append("\n");
			}
		}
		return sb.toString();
	}

	/**
	 * Determines whether this vector is "equal to" another vector, where equality
	 * is defined as both vectors being row (or both being column), having the same
	 * vector length, and containing the same numbers in the same positions.
	 * 
	 * @param other - another vector to compare
	 * @return true if this vector is equivalent to other, false otherwise
	 */
	public boolean equals(Object other) {
		// Check if other is a MathVector
		if(!(other instanceof MathVector))
			return false;

		// Turn other into a MathVector
		MathVector otherVec = (MathVector) other;

		// Checks dimensions
		if(data.length != otherVec.data.length) {
			return false;
		}

		// Loops through each row and column and compares values
		for (int i = 0; data.length > i; i++) {
			if (data[i].length != otherVec.data[i].length) {
				return false;
			}
			for (int j = 0; j < data[i].length; j++) {
				if (Double.compare(data[i][j], otherVec.data[i][j]) != 0) {
					return false;
				}
			}
		}

		return true;
	}
	
	/**
	 * Updates this vector by using a given scaling factor to multiply each entry.
	 * 
	 * @param factor - the scaling factor
	 */
	public void scale(double factor) {

		// Loops through the MathVector data
		for (int row = 0; data.length > row; row++) {
			for (int col = 0; data[row].length > col; col++) {
				// Multiplies each element by the chosen scale factor
				data[row][col] = data[row][col] * factor;
			}
		}
	}

	/**
	 * Generates a new vector that is the transposed version of this vector.
	 * 
	 * @return transposed version of this vector
	 */
	public MathVector transpose() {

		// Creates values for row and column length
		int rows = data.length;
		int cols = data[0].length;

		// Creates a 2d array to hold transposed data
		double[][] transposedData = new double[cols][rows];

		// Loops through the MathVector data and transposes it
		for (int i = 0; rows > i; i++) {
			for (int j = 0; cols > j; j++) {
				transposedData[j][i] = data[i][j];
			}
		}

		return new MathVector(transposedData);
	}

	/**
	 * Generates a new vector representing the sum of this vector and another
	 * vector.
	 * 
	 * @param other - another vector to be added to this vector
	 * @throws IllegalArgumentException if the other vector and this vector are not
	 *                                  both row vectors of the same length or
	 *                                  column vectors of the same length
	 * @return sum of this vector and other
	 */
	public MathVector add(MathVector other) {
		
		// Creates values for row and column length of both this MathVector and the given other MathVector
		int rowsA = this.data.length;
		int colsA = this.data[0].length;
		int rowsB = other.data.length;
		int colsB = other.data[0].length;

		// Checks if the other vector and this vector are not both row vectors of the same length
		// or column vectors of the same length
		if (rowsA != rowsB || colsA != colsB) {
			throw new IllegalArgumentException("The vectors must be of the same type.");
		}

		// Creates a 2d array to hold the sum the data from both MathVectors
		double[][] sumData = new double[rowsA][colsA];

		// Loops through the MathVector, adds data from both, and stores it in sumData
		for (int i = 0; rowsA > i; i++) {
			for (int j = 0; colsA > j; j++) {
				sumData[i][j] = this.data[i][j] + other.data[i][j];
			}
		}
		return new MathVector(sumData);
	}

	/**
	 * Computes the dot product of this vector and another vector.
	 * 
	 * @param other - another vector to be combined with this vector to produce the
	 *              dot product
	 * @throws IllegalArgumentException if the other vector and this vector are not
	 *                                  both row vectors of the same length or
	 *                                  column vectors of the same length
	 * @return dot product of this vector and other
	 */
	public double dotProduct(MathVector other) {
		
		// Creates values for row and column length of both this MathVector and the given other MathVector
		int rowsA = this.data.length;
		int colsA = this.data[0].length;
		int rowsB = other.data.length;
		int colsB = other.data[0].length;

		// Checks if the other vector and this vector are not both row vectors of the same length
		// or column vectors of the same length
		if (rowsA != rowsB || colsA != colsB) {
			throw new IllegalArgumentException("The vectors must be of the same type.");
		}

		// Creates a double variable to hold the dot product
		double dotProduct = 0;

		// Loops through the MathVector data and multiplies the data from both MathVectors
		for (int i = 0; rowsA > i; i++) {
			for (int j = 0; colsA > j; j++) {
				dotProduct += this.data[i][j] * other.data[i][j];
			}
		}

		return dotProduct;
	}

	/**
	 * Computes this vector's magnitude (also known as a vector's length).
	 * 
	 * @return magnitude of this vector
	 */
	public double magnitude() {

		// Creates a double variable to hold the sum of squares
		double sumOfSquares = 0;

		// Loops through the MathVector data and squares each element
		for (int i = 0; data.length > i; i++) {
			for (int j = 0; data[0].length > j; j++) {
				sumOfSquares += Math.pow(this.data[i][j], 2);
			}
		}

		return Math.sqrt(sumOfSquares);
	}
	
	/**
	 * Updates this vector by using standardizing it (AKA normalization). 
	 */
	public void normalize() {

		// Creates a double variable to hold the magnitude
		double magnitude = this.magnitude();

		// Loops through the MathVector data and divides each element by the magnitude
		for (int i = 0; this.data.length > i; i++) {
			for (int j = 0; this.data[0].length > j; j++) {
				this.data[i][j] /= magnitude;
			}
		}
	}
}