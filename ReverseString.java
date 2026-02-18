public class ReverseString {
    public static String reveString(String str){
        String result = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            result += str.charAt(i);
        }
        return result;
    }

    public static void main(String[] args) {
        String name = "Agastya Aansh";
        String result[] = reveString(name).split(" ");
        System.out.println("Reverse String......");
        for (int i = result.length-1; i >= 0; i--) {
            System.out.print(result[i] + " ");
        }
        System.out.println();
    }
}
