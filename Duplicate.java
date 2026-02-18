import java.util.HashSet;

public class Duplicate {
    public static int findDuplicate(int[] arr){
        HashSet<Integer> hashSet = new HashSet<>();

        for(int num : arr){
            if(hashSet.contains(num)){
                return num;
            }
            hashSet.add(num);
        }

        return -1;
    }

    public static void findAllDuplicates(int[] arr) {
        HashSet<Integer> seen = new HashSet<>();
        HashSet<Integer> duplicates = new HashSet<>();

        for (int num : arr) {
            if (seen.contains(num)) {
                duplicates.add(num);
            } else {
                seen.add(num);
            }
        }

        if (duplicates.isEmpty()) {
            System.out.println("No duplicates found");
        } else {
            System.out.println("Duplicate elements: " + duplicates);
            System.out.println("Jo Unique hai" + seen);
        }
    }

    public static void main(String[] args) {
        int arr[] = {13,1,2,3,13,2,1,21,27};

        System.out.println(findDuplicate(arr));
        findAllDuplicates(arr);
    }
}
