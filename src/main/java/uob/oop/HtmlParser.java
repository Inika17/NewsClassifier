package uob.oop;

public class HtmlParser {
    /***
     * Extract the title of the news from the _htmlCode.
     * @param _htmlCode Contains the full HTML string from a specific news. E.g. 01.htm.
     * @return Return the title if it's been found. Otherwise, return "Title not found!".
     */
    public static String getNewsTitle(String _htmlCode) {
        //TODO Task 1.1 - 5 marks
        int title_startPos = _htmlCode.indexOf("<title>");
        int title_endPos = _htmlCode.indexOf("</title>");
        if (title_startPos == -1 || title_endPos == -1) {
            return "Title not found!";
        } else {
            String extractTitle = _htmlCode.substring(title_startPos+7, title_endPos);
            title_endPos = extractTitle.indexOf(" |");
            if (title_endPos != -1) {
                extractTitle = extractTitle.substring(0, title_endPos);
            }
            return extractTitle;
        }
    }

    /***
     * Extract the content of the news from the _htmlCode.
     * @param _htmlCode Contains the full HTML string from a specific news. E.g. 01.htm.
     * @return Return the content if it's been found. Otherwise, return "Content not found!".
     */
    public static String getNewsContent(String _htmlCode) {
        //TODO Task 1.2 - 5 marks
        int content_startPos = _htmlCode.indexOf("\"articleBody\": \"");
        int content_endPos = _htmlCode.indexOf(" \",\"mainEntityOfPage");
        if (content_startPos == -1 ) {
            return "Content not found!";
        }else{
            String extractContent = _htmlCode.substring(content_startPos+16,content_endPos);
            return extractContent.toLowerCase();
        }
    }


}
