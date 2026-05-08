public static int[] rotateLeft(int d, int[] arr) {
    int n = arr.length;
    d = d % n;
    int[] result = new int[n];

    for (int i = 0; i < n; i++) {
        result[i] = arr[(i + d) % n];
    }

    return result;
}
