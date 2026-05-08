public int[] intersection(int[] nums1, int[] nums2) {
    Set<Integer> set1 = new HashSet<>(Arrays.asList(Arrays.stream(nums1).boxed().toArray(Integer[]::new)));
    Set<Integer> result = new HashSet<>();

    for (int num : nums2) {
        if (set1.contains(num)) {
            result.add(num);
        }
    }

    return result.stream().mapToInt(Integer::intValue).toArray();
}
