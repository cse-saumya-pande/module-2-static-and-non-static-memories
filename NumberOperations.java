class NumberOperations
{
	public int square(int n){
		return n*n;
	}

	public int cube(int n){
		return n*n*n;
	}

	public double sqrt(int n) {
	    double low = 0, high = n, mid;
	    double eps = 1e-6;

	    while (high - low > eps) {
	        mid = (low + high) / 2;
	        if (mid * mid > n)
	            high = mid;
	        else
	            low = mid;
	    }
	    return (low + high) / 2;
	}

	public double cbrt(int n) {
	    double low = 0, high = n, mid;
	    double eps = 1e-6;

	    if (n < 0) {
	        low = n;
	        high = 0;
	    }

	    while (high - low > eps) {
	        mid = (low + high) / 2;
	        if (mid * mid * mid > n)
	            high = mid;
	        else
	            low = mid;
	    }
	    return (low + high) / 2;
	}	
	public void operations(int n)
	{
		System.out.println()
	}
}