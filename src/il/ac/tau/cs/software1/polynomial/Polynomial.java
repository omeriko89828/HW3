package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	// coefficients[i] is the coefficient of x^i. The array always has at least one cell,
	// and it may end with zeros (so its length can be larger than degree + 1).
	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[] { 0.0 };
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		// A copy of our own, so that the caller cannot change this polynomial through the array
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = coefficients.length - 1; i > 0; i--) {
			if (coefficients[i] != 0) {
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n >= coefficients.length) {
			return 0.0;
		}
		return coefficients[n];
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n >= coefficients.length) {
			// Make room for x^n: the new cells in between are zeros
			double[] longer = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				longer[i] = coefficients[i];
			}
			coefficients = longer;
		}
		coefficients[n] = c;
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		int length = Math.max(getDegree(), polynomial.getDegree()) + 1;
		double[] sum = new double[length];
		for (int i = 0; i < length; i++) {
			sum[i] = getCoefficient(i) + polynomial.getCoefficient(i);
		}
		return new Polynomial(sum);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		int length = getDegree() + 1;
		double[] product = new double[length];
		for (int i = 0; i < length; i++) {
			product[i] = a * coefficients[i];
		}
		return new Polynomial(product);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double value = 0.0;
		double power = 1.0; // x^i
		for (int i = 0; i <= getDegree(); i++) {
			value += coefficients[i] * power;
			power *= x;
		}
		return value;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		int degree = getDegree();
		if (degree == 0) {
			// The derivative of a constant is the zero polynomial
			return new Polynomial();
		}
		double[] derivative = new double[degree];
		for (int i = 1; i <= degree; i++) {
			derivative[i - 1] = i * coefficients[i];
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first = getFirstDerivation();
		Polynomial second = first.getFirstDerivation();
		return first.computePolynomial(x) == 0 && second.computePolynomial(x) != 0;
	}
}
