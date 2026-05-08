public static int countingValleys(int steps, String path) {
    int level = 0;
    int valleys = 0;

    for (char c : path.toCharArray()) {
        int previousLevel = level;
        if (c == 'U') {
            level++;
        } else {
            level--;
        }

        if (previousLevel == -1 && level == 0) {
            valleys++;
        }
    }

    return valleys;
}
