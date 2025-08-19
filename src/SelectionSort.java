
public class SelectionSort {
	public static void selectionSort() {
		int arr[] = {10,40,30,40,23};
		int minIndex;
		for(int i=0;i<arr.length;i++) {
			minIndex=i;
			for(int j=i+1;j<arr.length;j++) {
				if(arr[minIndex]>arr[j]) {
					minIndex=j;
				}
			}
			int temp=arr[minIndex];
			arr[minIndex]=arr[i];
			arr[i]=temp;
		}
		for(int num:arr) {
			System.out.print(num+" ");
		}
	}
	public static void main(String[] args) {
		selectionSort();
	}
}
