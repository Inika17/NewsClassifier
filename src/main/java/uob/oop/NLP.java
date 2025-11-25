package uob.oop;

public class NLP {
    /***
     * Clean the given (_content) text by removing all the characters that are not 'a'-'z', '0'-'9' and white space.
     * @param _content Text that need to be cleaned.
     * @return The cleaned text.
     */
    public static String textCleaning(String _content) {
        StringBuilder sbContent = new StringBuilder();
        //TODO Task 2.1 - 3 marks
        char[] _contentArr = _content.toLowerCase().toCharArray();
        for (char c : _contentArr) {
            if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') || (c == ' ')) {
                sbContent.append(c);
            }
        }
        return sbContent.toString().trim();
    }

    /***
     * Text lemmatization. Delete 'ing', 'ed', 'es' and 's' from the end of the word.
     * @param _content Text that need to be lemmatized.
     * @return Lemmatized text.
     */
    public static String textLemmatization(String _content) {
        StringBuilder sbContent = new StringBuilder();
        //TODO Task 2.2 - 3 marks
        String[] words = _content.split("\\s");

        for (String l : words) {
            if (l.endsWith("ing")) {
                l = l.substring(0, l.length() - 3);
                sbContent.append(l + " ");
            } else if (l.endsWith("ed") || l.endsWith("es")) {
                l = l.substring(0, l.length() - 2);
                sbContent.append(l + " ");
            } else if (l.endsWith("s")) {
                l = l.substring(0, l.length() - 1);
                sbContent.append(l + " ");
            } else {
                sbContent.append(l + " ");
            }
        }

        return sbContent.toString().trim();
    }

    /***
     * Remove stop-words from the text.
     * @param _content The original text.
     * @param _stopWords An array that contains stop-words.
     * @return Modified text.
     */
    public static String removeStopWords(String _content, String[] _stopWords) {
        StringBuilder sbConent = new StringBuilder();
        //TODO Task 2.3 - 3 marks
        String[] words = _content.split("\\s", 0);
        boolean wordInStopWords;
        for (String w : words) {
            wordInStopWords = false;
            for (String s : _stopWords) {
                if (w.compareTo(s) == 0) {
                    wordInStopWords = true;
                    break;
                }
            }
            if (wordInStopWords == false) {
                sbConent.append(w + " ");
            }
        }
        return sbConent.toString().trim();
    }
}

