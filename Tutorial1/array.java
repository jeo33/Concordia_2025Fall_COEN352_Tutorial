public class array {
    public static void main(String[] args) {
        int[] a = {1, 2, 3};

        System.out.println(a.length);

        change(a);

        System.out.println(a[0]);
    }

    static void change(int[] arr) {
        arr[0] = 100;
    }
}
