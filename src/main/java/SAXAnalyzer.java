import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.util.TreeSet;

public class SAXAnalyzer {
    public static void main(String[] args) {
        try {
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();

            TreeSet<String> allTags = new TreeSet<>();
            TreeSet<String> ethnicGroups = new TreeSet<>();

            DefaultHandler handler = new DefaultHandler() {
                String currentTag = "";

                @Override
                public void startElement(String uri, String localName, String qName, Attributes attributes) {
                    allTags.add(qName);
                    currentTag = qName;
                }

                @Override
                public void characters(char[] ch, int start, int length) {
                    String value = new String(ch, start, length).trim();
                    if (currentTag.equals("ethcty") && !value.isEmpty()) {
                        ethnicGroups.add(value);
                    }
                }

                @Override
                public void endElement(String uri, String localName, String qName) {
                    currentTag = "";
                }
            };

            saxParser.parse("Popular_Baby_Names_NY.xml", handler);

            System.out.println("/// Всі теги в документі ///");
            allTags.forEach(System.out::println);

            System.out.println("\n/// Всі національні групи ///");
            ethnicGroups.forEach(System.out::println);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}