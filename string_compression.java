public int compress(char[] chars) {
    int index = 0;

    for (int i = 0; i < chars.length;) {
        char c = chars[i];
        int count = 0;

        while (i < chars.length && chars[i] == c) {
            count++;
            i++;
        }

        chars[index++] = c;

        if (count > 1) {
            String countStr = String.valueOf(count);
            for (char ch : countStr.toCharArray()) {
                chars[index++] = ch;
            }
        }
    }

    return index;
}
