
public class Main {
    public static void main(String[] args) {

    }

    public int MaxVal(int[] list){
        int max = 0;
        for (int i = 0; i < list.length; i++) {
            max = Math.max(max, list[i]);
        }
        return max;
    }

}