// 1. Double Number Pyramid //

class Demo{
 public static void main (String []args){
	int n = 4;
	for (int i = 1; i < n*2; i++){
	int p = 1;
	int a = i-n;
	 for (int j = 1; j <= n; j++){
		if (i + j <= n || a > 0){
		System.out.print (" ");
		    a --;
	}
		else{
		System.out.print(p +" ");
			p ++;
	}
		  }
	System.out.println();
		}
	}
}

// TC = O(n^2)
// SC = O(1)