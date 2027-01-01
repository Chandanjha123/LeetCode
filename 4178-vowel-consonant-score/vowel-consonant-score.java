class Solution {
    public int vowelConsonantScore(String s) {
       HashSet<Character> vowels = new HashSet<>(Set.of('a', 'e', 'i','o','u')); 
       HashSet<Character> consonants = new HashSet<>(Set.of('b', 'c', 'd','f','g','h','j','k','l','m','n','p','q','r','s','t','v','w','x','y','z')); 
       int vowel=0;
       int consonant=0;
       int score=0;

       for(char c:s.toCharArray()){
        if(vowels.contains(c)){
            vowel++;
        }
        if(consonants.contains(c)){
            consonant++;
        }
       }
       if(consonant>0){
        score=(int)Math.floor(vowel/consonant);
       }
       return score;
    }
}