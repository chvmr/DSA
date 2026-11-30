import java.util.*;
class Main {
    static void mergeSort(int a[], int low, int high){
        if(low<high){
            int mid = (low + high) / 2;
            mergeSort(a, low, mid);
            mergeSort(a, mid + 1, high);
            merge(a, low, mid, high);
        }
    }
    static void merge(int a[], int low, int mid, int high) {
        int temp[] = new int[high - low + 1];
        int i = low;
        int j = mid + 1;
        int k = 0;
        while(i <= mid && j <= high) {
            if(a[i] <= a[j]) {
                temp[k] = a[i];
                i++;
            }
            else {
                temp[k] = a[j];
                j++;
            }
            k++;
        }
        while(i <= mid) {
            temp[k] = a[i];
            i++;
            k++;
        }
        while(j <= high) {
            temp[k] = a[j];
            j++;
            k++;
        }
        for(i = low; i <= high; i++) {
            a[i] = temp[i - low];
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[] = new int[n];
        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        mergeSort(a, 0, n - 1);
        for(int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}