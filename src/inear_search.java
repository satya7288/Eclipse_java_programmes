
public class inear_search {

	public static void main(String[] args) {
		int[] arr= {10,50,20,30,6};
		int target=6;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==target) {
				System.out.println("search success"+i);
				break;
			}
		}
	}
}
