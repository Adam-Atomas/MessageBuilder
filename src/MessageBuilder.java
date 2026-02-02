public class MessageBuilder {
    private String message;
    private int numWords;
    /**
     * Builds a message starting with the word specified by the
     * parameter and counts the number of words in the message,
     * as described in part (a)
     */
    public MessageBuilder(String startingWord)
    {
    message = startingWord;
    numWords = 1;
    String NextWord = getNextWord(startingWord);
    while (NextWord != null){
        message += " " + NextWord;
        numWords ++;
        NextWord = getNextWord(NextWord);
    }
    }

    public String getNextWord(String s)
    {        String[] tests = {"The", "book", "on", "the", "table", null, "good", "morning", "sunshine", null, "a", "b", "c", "d", "e", "f", "g", "h", null, "nice", "job", null, "yikes", null, "As", "soon", "as", "possible", null};
        for (int i = 0; i < tests.length; i++) {
            if (tests[i] != null) {
                if (tests[i].equals(s)) {
                    return tests[i + 1];
                }
            }
        }
        return null;
    }
    public String Message(){
        return message;
    }
    public int NumWords(){
        return numWords;
    }
    public String getAbbreviation()
    {
        String Abrev= message.substring(0,1);
        for (int i = 0; i <= message.length()-1; i++){
            String letter = message.substring(i, i+1);
            if (letter.equals(" ")){
                Abrev += message.substring(i+1, i+2);
            }
        }
        return Abrev;
    }

}
