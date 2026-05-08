public List<String> wordBreak(String s, List<String> wordDict) {
    Map<String, List<String>> memo = new HashMap<>();
    return backtrack(s, wordDict, memo);
}

private List<String> backtrack(String s, List<String> wordDict, Map<String, List<String>> memo) {
    if (memo.containsKey(s)) {
        return memo.get(s);
    }

    List<String> result = new ArrayList<>();

    if (s.length() == 0) {
        result.add("");
        return result;
    }

    for (String word : wordDict) {
        if (s.startsWith(word)) {
            String remaining = s.substring(word.length());
            List<String> subResults = backtrack(remaining, wordDict, memo);
            for (String sub : subResults) {
                result.add(word + (sub.length() > 0 ? " " + sub : ""));
            }
        }
    }

    memo.put(s, result);
    return result;
}
