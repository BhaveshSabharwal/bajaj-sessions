public int countVowelsConsonants(String str) {
    int vowels = 0, consonants = 0;
    for (char c : str.toLowerCase().toCharArray()) {
        if (Character.isLetter(c)) {
            if ("aeiou".indexOf(c) >= 0) {
                vowels++;
            } else {
                consonants++;
            }
        }
    }
    return vowels * 100 + consonants;
}
