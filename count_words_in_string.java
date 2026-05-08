public int countWords(String str) {
    if (str == null || str.trim().length() == 0)
        return 0;

    String[] words = str.trim().split("\\s+");
    return words.length;
}
