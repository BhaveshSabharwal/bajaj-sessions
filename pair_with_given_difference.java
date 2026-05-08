public boolean findPair(int[] arr, int difference) {
    Set<Integer> set = new HashSet<>();

    for (int num : arr) {
        if (set.contains(num - difference) || set.contains(num + difference)) {
            return true;
        }
        set.add(num);
    }

    return false;
}
