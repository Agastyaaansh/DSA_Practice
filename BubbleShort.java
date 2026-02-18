public class BubbleShort {
 
    
    public static void bubbleSort(int num[]) {
        int n = num.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                // Ascending order
                if (num[j] > num[j + 1]) {
                    int temp = num[j];
                    num[j] = num[j + 1];
                    num[j + 1] = temp;
                }
            }
        }

        System.out.println("Bubble Sorting (Ascending)..............");
        for (int i : num) {
            System.out.print(i + " ");
        }
    }


    public static void main(String[] args) {
        int arr[] = {4,3,8,1,3,7,3,2,1};   
        bubbleSort(arr); 
    }
}
