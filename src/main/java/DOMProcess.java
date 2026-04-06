import org.w3c.dom.*;
import javax.xml.parsers.*;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.*;

public class DOMProcess {
    public static void main(String[] args) {
        String targetEthnicity = "HISPANIC";
        int limit = 10;

        List<BabyName> filteredNames = new ArrayList<>();

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(new File("Popular_Baby_Names_NY.xml"));
            doc.getDocumentElement().normalize();

            NodeList rowList = doc.getElementsByTagName("row");

            for (int i = 0; i < rowList.getLength(); i++) {
                Node node = rowList.item(i);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    if (element.getElementsByTagName("ethcty").getLength() > 0) {
                        String ethnicity = element.getElementsByTagName("ethcty").item(0).getTextContent().trim();

                        if (ethnicity.equalsIgnoreCase(targetEthnicity)) {
                            String name = element.getElementsByTagName("nm").item(0).getTextContent().trim();
                            String gender = element.getElementsByTagName("gndr").item(0).getTextContent().trim();
                            int count = Integer.parseInt(element.getElementsByTagName("cnt").item(0).getTextContent().trim());
                            int rank = Integer.parseInt(element.getElementsByTagName("rnk").item(0).getTextContent().trim());

                            filteredNames.add(new BabyName(name, gender, count, rank));
                        }
                    }
                }
            }

            Collections.sort(filteredNames);

            if (filteredNames.size() > limit) {
                filteredNames = filteredNames.subList(0, limit);
            }

            Document newDoc = builder.newDocument();
            Element rootElement = newDoc.createElement("PopularNames");
            newDoc.appendChild(rootElement);

            for (BabyName bn : filteredNames) {
                Element babyElement = newDoc.createElement("Baby");
                rootElement.appendChild(babyElement);

                Element nameElement = newDoc.createElement("Name");
                nameElement.appendChild(newDoc.createTextNode(bn.getName()));
                babyElement.appendChild(nameElement);

                Element genderElement = newDoc.createElement("Gender");
                genderElement.appendChild(newDoc.createTextNode(bn.getGender()));
                babyElement.appendChild(genderElement);

                Element countElement = newDoc.createElement("Count");
                countElement.appendChild(newDoc.createTextNode(String.valueOf(bn.getCount())));
                babyElement.appendChild(countElement);

                Element rankElement = newDoc.createElement("Rank");
                rankElement.appendChild(newDoc.createTextNode(String.valueOf(bn.getRank())));
                babyElement.appendChild(rankElement);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            DOMSource source = new DOMSource(newDoc);
            StreamResult result = new StreamResult(new File("FilteredNames.xml"));
            transformer.transform(source, result);

            System.out.println("Етап завершено. Файл FilteredNames.xml успішно створено!");

            System.out.println("\n/// Дані з нового файлу FilteredNames.xml ///");
            Document createdDoc = builder.parse(new File("FilteredNames.xml"));
            createdDoc.getDocumentElement().normalize();

            NodeList newBabyList = createdDoc.getElementsByTagName("Baby");
            for (int i = 0; i < newBabyList.getLength(); i++) {
                Node nNode = newBabyList.item(i);
                if (nNode.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) nNode;
                    System.out.println("Ім'я: " + eElement.getElementsByTagName("Name").item(0).getTextContent() +
                            ", Гендер: " + eElement.getElementsByTagName("Gender").item(0).getTextContent() +
                            ", Кількість: " + eElement.getElementsByTagName("Count").item(0).getTextContent() +
                            ", Рейтинг: " + eElement.getElementsByTagName("Rank").item(0).getTextContent());
                }
            }

        } catch (Exception e) {
            System.out.println("Виникла помилка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}