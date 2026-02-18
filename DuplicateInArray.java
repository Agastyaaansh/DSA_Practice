import java.util.HashMap;

class DuplicateInArray {
    public static void main(String[] args) {
        int arr[] = {4,3,8,1,3,7,3,2,1};
        duplicateInArray(arr);
    }

    public static void duplicateInArray(int num[]){
        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i = 0; i < num.length; i++) {
            map.put(num[i], map.getOrDefault(num[i], 0)+1);
        }

        System.out.println("Map Sorting .................");
        // System.out.println(map.keySet());
        System.out.println(map);

    }


}

