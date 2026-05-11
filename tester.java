public class tester {
    public static void main(String[] args) {
        int[] arr = {70, 80, 90};
        boolean[] flags = {true, false, true};
        B b1 = new B(arr, flags);
        arr[0] = 0;
        System.out.println(b1);

    }
}
