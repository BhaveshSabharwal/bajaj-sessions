public ArrayList<Integer> leaders(int n, int[] arr) {
    ArrayList<Integer> result = new ArrayList<>();
    int maxFromRight = Integer.MIN_VALUE;

    for (int i = n - 1; i >= 0; i--) {
        if (arr[i] >= maxFromRight) {
            result.add(arr[i]);
            maxFromRight = arr[i];
        }
    }

    Collections.reverse(result);
    return result;
}
