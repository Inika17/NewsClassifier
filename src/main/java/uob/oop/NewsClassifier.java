package uob.oop;

import java.text.DecimalFormat;

public class NewsClassifier {
    public String[] myHTMLs;
    public String[] myStopWords = new String[127];
    public String[] newsTitles;
    public String[] newsContents;
    public String[] newsCleanedContent;
    public double[][] newsTFIDF;

    private final String TITLE_GROUP1 = "Osiris-Rex's sample from asteroid Bennu will reveal secrets of our solar system";
    private final String TITLE_GROUP2 = "Bitcoin slides to five-month low amid wider sell-off";

    public Toolkit myTK;

    public NewsClassifier() {
        myTK = new Toolkit();
        myHTMLs = myTK.loadHTML();
        myStopWords = myTK.loadStopWords();

        loadData();
    }

    public static void main(String[] args) {
        NewsClassifier myNewsClassifier = new NewsClassifier();

        myNewsClassifier.newsCleanedContent = myNewsClassifier.preProcessing();

        myNewsClassifier.newsTFIDF = myNewsClassifier.calculateTFIDF(myNewsClassifier.newsCleanedContent);

        //Change the _index value to calculate similar based on a different news article.
        double[][] doubSimilarity = myNewsClassifier.newsSimilarity(0);

        System.out.println(myNewsClassifier.resultString(doubSimilarity, 10));

        String strGroupingResults = myNewsClassifier.groupingResults(myNewsClassifier.TITLE_GROUP1, myNewsClassifier.TITLE_GROUP2);
        System.out.println(strGroupingResults);
    }

    public void loadData() {
        //TODO 4.1 - 2 marks
        String[] newsTitlesArray = new String[myHTMLs.length];
        String[] newsContentsArray = new String[myHTMLs.length];
        for (int i = 0; i < myHTMLs.length;i++) {
            newsTitlesArray[i] = HtmlParser.getNewsTitle(myHTMLs[i]);
            newsContentsArray[i] = HtmlParser.getNewsContent(myHTMLs[i]);
        }
        newsTitles = newsTitlesArray;
        newsContents = newsContentsArray;
    }

    public String[] preProcessing() {
        String[] myCleanedContent = null;
        //TODO 4.2 - 5 marks
        myCleanedContent = new String[newsContents.length];
        for (int i = 0; i < newsContents.length; i++) {
            myCleanedContent[i] = NLP.textCleaning(newsContents[i]);
            myCleanedContent[i] = NLP.textLemmatization(myCleanedContent[i]);
            myCleanedContent[i] = NLP.removeStopWords(myCleanedContent[i],myStopWords);
        }


        return myCleanedContent;
    }

    public double[][] calculateTFIDF(String[] _cleanedContents) {
        String[] vocabularyList = buildVocabulary(_cleanedContents);
        double[][] myTFIDF = null;

        //TODO 4.3 - 10 marks
        int N = _cleanedContents.length;
        int V = vocabularyList.length;
        double[] TF = new double[V];
        double[] IDF = new double[V];
        myTFIDF = new double[N][V];
        String t;
        double tAppearances;
        double articlestisin;
        double numWordsInArticle;
        String[] wordsInArticle = null;
        //loops through each article contents
        for (int i = 0; i < N; i++) {
            //separates article into individual words
            wordsInArticle = new String[_cleanedContents[i].trim().split("\\s").length];
            wordsInArticle = _cleanedContents[i].trim().split("\\s");
            //finds total number of words in article
            numWordsInArticle = wordsInArticle.length;
            //loops through each word in article
            for (int j = 0; j < V; j++) {
                tAppearances = 0;
                articlestisin = 0;
                //loops through each word in vocab list
                t = vocabularyList[j];
                for (int k = 0; k < numWordsInArticle; k++) {
                    //compares
                    if (wordsInArticle[k].equals(t)) {
                        tAppearances++;
                    }
                }
                for (String article : _cleanedContents) {
                    String[] individualWordsInArticle = article.trim().split("\\s");
                    int index = 0;
                    while (index < individualWordsInArticle.length) {
                        if (t.equals(individualWordsInArticle[index])) {
                            articlestisin++;
                            break;
                        } else {
                            index++;
                        }
                    }
                }
                TF[j] = tAppearances / numWordsInArticle;
                IDF[j] = Math.log(N / (articlestisin)) + 1;
                myTFIDF[i][j] = TF[j] * IDF[j];
            }
        }
        return myTFIDF;
    }

    public String[] buildVocabulary(String[] _cleanedContents) {
        String[] arrayVocabulary = null;

        //TODO 4.4 - 10 marks
        int numOfWords = 0;
        for (int i = 0; i< _cleanedContents.length; i++){
            numOfWords = numOfWords + _cleanedContents[i].trim().split("\\s").length;
        }

        String[] _allWords = new String[numOfWords];
        int currentWord = 0;
        for (int i = 0; i< _cleanedContents.length; i++){
            for (String word:_cleanedContents[i].trim().split("\\s")){
                _allWords[currentWord] = word;
                currentWord = currentWord + 1;
            }
        }
        String[] tempArrayVocabulary = new String[numOfWords];
        boolean inVocabList;
        int index = 0;
        for (int i = 0; i<numOfWords; i++) {
            int j=0;
            inVocabList = false;
            while (tempArrayVocabulary[j] != null){
                if (_allWords[i].equals(tempArrayVocabulary[j])) {
                    inVocabList = true;
                }
                j++;
            }
            if (inVocabList == false) {
                tempArrayVocabulary[index] = _allWords[i];
                index = index + 1;
            }
        }
        arrayVocabulary = new String[index];
        for (int i = 0; i<index; i++){
            arrayVocabulary[i] = tempArrayVocabulary[i];
        }
        return arrayVocabulary;

    }

    public double[][] newsSimilarity(int _newsIndex) {
        double[][] mySimilarity = null;

        //TODO 4.5 - 15 marks
        int numOfArticles = myHTMLs.length;
        mySimilarity = new double[numOfArticles][1];
        Vector _vNews = new Vector(newsTFIDF[_newsIndex]);
        for (int i = 0; i<numOfArticles; i++) {
            Vector _v2News = new Vector(newsTFIDF[i]);
            Double CS = _vNews.cosineSimilarity(_v2News);
            mySimilarity[i][0] = CS;
        }
        double temp;
        for (int i = 0; i < numOfArticles; i++)   //Holds each Array element
        {
            for (int j = i+1; j < numOfArticles; j++)    //compares with remaining Array elements
            {
                if(mySimilarity[i][0] < mySimilarity[j][0]) //Compare and swap
                {
                    temp = mySimilarity[i][0];
                    mySimilarity[i][0] = mySimilarity[j][0];
                    mySimilarity[j][0] = temp;
                }
            }
        }
        return mySimilarity;
    }

    public String groupingResults(String _firstTitle, String _secondTitle) {
        int[] arrayGroup1 = null, arrayGroup2 = null;

        //TODO 4.6 - 15 marks


        return resultString(arrayGroup1, arrayGroup2);
    }

    public String resultString(double[][] _similarityArray, int _groupNumber) {
        StringBuilder mySB = new StringBuilder();
        DecimalFormat decimalFormat = new DecimalFormat("#.#####");
        for (int j = 0; j < _groupNumber; j++) {
            for (int k = 0; k < _similarityArray[j].length; k++) {
                if (k == 0) {
                    mySB.append((int) _similarityArray[j][k]).append(" ");
                } else {
                    String formattedCS = decimalFormat.format(_similarityArray[j][k]);
                    mySB.append(formattedCS).append(" ");
                }
            }
            mySB.append(newsTitles[(int) _similarityArray[j][0]]).append("\r\n");
        }
        mySB.delete(mySB.length() - 2, mySB.length());
        return mySB.toString();
    }

    public String resultString(int[] _firstGroup, int[] _secondGroup) {
        StringBuilder mySB = new StringBuilder();
        mySB.append("There are ").append(_firstGroup.length).append(" news in Group 1, and ").append(_secondGroup.length).append(" in Group 2.\r\n").append("=====Group 1=====\r\n");

        for (int i : _firstGroup) {
            mySB.append("[").append(i + 1).append("] - ").append(newsTitles[i]).append("\r\n");
        }
        mySB.append("=====Group 2=====\r\n");
        for (int i : _secondGroup) {
            mySB.append("[").append(i + 1).append("] - ").append(newsTitles[i]).append("\r\n");
        }

        mySB.delete(mySB.length() - 2, mySB.length());
        return mySB.toString();
    }

}
