
public class recursion {
	static int i=0;
	int fibo(int n) {
		i++;
		if(n<=1) {
			return 1;
		}
		return fibo(n-1)+fibo(n-2);	
	}
	public static void main(String[] args) {
		recursion r=new recursion();
		int f=r.fibo(20);
		System.out.println(i);
		System.out.println("Fibanoci: "+f);
	}
}
