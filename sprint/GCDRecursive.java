package sprint;

public class GCDRecursive {
    public static int gcd(int a, int b) {
		if (b == 0) {
			return a;
		}
		if (a == 0) {
			return b;
		}
		if (a < 0) {
			return gcd(-a, b);
		}
		if (b < 0) {
			return gcd(a, -b);
		}
		return gcd(b, a % b);
	}
}