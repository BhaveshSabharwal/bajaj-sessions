public int subarraySum(int[] arr, int target) {
    Map<Integer, Integer> map = new HashMap<>();
    int sum = 0;
    int count = 0;
    map.put(0, 1);

    for (int num : arr) {
        sum += num;
        if (map.containsKey(sum - target)) {
            count += map.get(sum - target);
        }
        map.put(sum, map.getOrDefault(sum, 0) + 1);
    }

    return count;
}
