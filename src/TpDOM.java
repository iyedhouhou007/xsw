import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class TpDOM {

    static Document doc;

    public static void main(String[] args) throws Exception {

        TpDOM tpDOM = new TpDOM();
        tpDOM.readXML("chevaux.xml");


        System.out.println("------ category ---------");
        tpDOM.printCategory(doc.getDocumentElement());
        System.out.println("------ category ---------");
        System.out.println("\n------ horses ---------");
        tpDOM.printHorses(doc.getDocumentElement());
        System.out.println("------ horses ---------");

        System.out.println("\n------ origine ---------");
        tpDOM.printOrigin(doc.getDocumentElement());
        System.out.println("------ origine ---------");

        System.out.println("\n------ characteristics ---------");
        tpDOM.printCharacteristic(doc.getDocumentElement());
        System.out.println("------ characteristics ---------");

        System.out.println("-----------------------------------------------------");
        tpDOM.addNewHorse(doc.getDocumentElement());
    }

    public void readXML(String fn) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        doc = builder.parse(new File(fn));
    }

    public void writeXML() throws Exception {
        TransformerFactory fact = TransformerFactory.newInstance();
        Transformer tr = fact.newTransformer();

        DOMSource input = new DOMSource(doc);
        StreamResult output = new StreamResult(System.out);
        tr.transform(input, output);
    }

    public void writeXML(String fn) throws Exception {
        TransformerFactory fact = TransformerFactory.newInstance();
        Transformer tr = fact.newTransformer();

        DOMSource input = new DOMSource(doc);
        StreamResult output = new StreamResult(fn);
        tr.transform(input, output);
    }

    public void printCategory(Node node) throws Exception {

        NodeList list = node.getChildNodes();

        for (int i = 0; i < list.getLength(); i++) {
            Node child = list.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                // If it is a "cheval", print its "nom" attribute
                if (child.getNodeName().equals("catégorie")) {
                    Node attr = child.getAttributes().getNamedItem("nom");
                    System.out.println("category: " + attr.getNodeValue());

                }

                // Recursively check this child's children
                printCategory(child);
            }
        }
    }

    public void printHorses(Node node) throws Exception {

        NodeList children = node.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);

            // Check if the node is an element
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                // If it is a "cheval", print its "nom" attribute
                if (child.getNodeName().equals("cheval")) {
                    Node attr = child.getAttributes().getNamedItem("nom");
                    System.out.println("horse: " + attr.getNodeValue());

                }

                // Recursively check this child's children
                printHorses(child);
            }
        }
    }

    public void printOrigin(Node node) throws Exception {

        NodeList children = node.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);

            // Check if the node is an element
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                // If it is a "cheval", print its "nom" attribute
                if (child.getNodeName().equals("origine")) {
                    Node text = child.getFirstChild();
                    System.out.println("origine: " + text.getTextContent());

                }

                // Recursively check this child's children
                printOrigin(child);
            }
        }
    }

    public void printCharacteristic(Node node) throws Exception {

        NodeList children = node.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);

            // Check if the node is an element
            if (child.getNodeType() == Node.ELEMENT_NODE) {
                // If it is a "cheval", print its "nom" attribute
                if (child.getNodeName().equals("caractéristiques")) {
                    String character = "";
                    Node poids = child.getAttributes().getNamedItem("poids");
                    Node taille = child.getAttributes().getNamedItem("taille");

                    if (taille != null)
                        character += (taille + ", ");
                    if (poids != null)
                        character += (poids + ", ");

                    NodeList robes = child.getChildNodes();

                    String robsString = "[ ";

                    for (int j = 0; j < robes.getLength(); j++) {
                        Node robe = robes.item(j);
                        if (robe.getNodeType() == Node.ELEMENT_NODE) {
                            robsString += (robe.getTextContent() + ", ");
                        }
                    }
                    robsString += "]";
                    System.out.println(character + robsString);

                }

                // Recursively check this child's children
                printCharacteristic(child);
            }
        }
    }

    public void addNewRobeToHorseOne(Node node) throws Exception {
        NodeList children = node.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE && child.getNodeName().equals("catégorie")) {
                Node att = child.getAttributes().getNamedItem("nom");
                if ("selle".equals(att.getTextContent())) {
                    NodeList horses = child.getChildNodes();
                    Node firstHorse = horses.item(0);
                    for (int j = 0; j < horses.getLength(); j++) {
                        Node horse = horses.item(j);
                        if (horse.getNodeType() == Node.ELEMENT_NODE && horse.getNodeName().equals("cheval")) {
                            firstHorse = horses.item(j);
                            break;
                        }
                    }
                    NodeList horsesChildren = firstHorse.getChildNodes();
                    for (int j = 0; j < horsesChildren.getLength(); j++) {
                        Node horseChild = horsesChildren.item(j);
                        if (horseChild.getNodeType() == Node.ELEMENT_NODE) {
                            if (horseChild.getNodeName().equals("caractéristiques")) {
                                Element robeElement = doc.createElement("robe");
                                robeElement.setTextContent("new robe");
                                horseChild.appendChild(robeElement);
                            }
                        }
                    }
                }
            }
        }

        writeXML();
    }

    public void modifyHorse(Node node) throws Exception {
        NodeList children = node.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE && child.getNodeName().equals("catégorie")) {
                Node att = child.getAttributes().getNamedItem("nom");
                if ("trait".equals(att.getTextContent())) {
                    NodeList horses = child.getChildNodes();
                    Node targetHorse = horses.item(0);
                    for (int j = 0; j < horses.getLength(); j++) {
                        Node horse = horses.item(j);
                        if (horse.getNodeType() == Node.ELEMENT_NODE && horse.getNodeName().equals("cheval") && horse.getAttributes().getNamedItem("nom").getTextContent().equals("Percheron")) {
                            targetHorse = horses.item(j);
                            break;
                        }
                    }

                    NodeList horsesChildren = targetHorse.getChildNodes();
                    for (int j = 0; j < horsesChildren.getLength(); j++) {
                        Node horseChild = horsesChildren.item(j);
                        if (horseChild.getNodeType() == Node.ELEMENT_NODE) {
                            if (horseChild.getNodeName().equals("origine")) {
                                horseChild.setTextContent("Normandie");
                            }
                        }
                    }
                }
            }
        }
        writeXML();
    }

    public void addNewHorse(Node node) throws Exception {
        NodeList children = node.getChildNodes();

        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            if (child.getNodeType() == Node.ELEMENT_NODE && child.getNodeName().equals("catégorie")) {
                Node att = child.getAttributes().getNamedItem("nom");
                if ("trait".equals(att.getTextContent())) {
                    NodeList horses = child.getChildNodes();

                    // Percheron horse search
                    Node targetHorse = horses.item(0);
                    for (int j = 0; j < horses.getLength(); j++) {
                        Node horse = horses.item(j);
                        if (horse.getNodeType() == Node.ELEMENT_NODE && horse.getNodeName().equals("cheval") && horse.getAttributes().getNamedItem("nom").getTextContent().equals("Percheron")) {
                            targetHorse = horses.item(j);
                            break;
                        }
                    }

                    Node horsesParent = targetHorse.getParentNode();

                    Element newHorse = doc.createElement("cheval");
                    newHorse.setAttribute("nom", "Breton");


                    Element newHorseOrigin = doc.createElement("origine");
                    newHorseOrigin.setTextContent("Brittany");

                    Element newHorseChara = doc.createElement("caracteristiques");
                    newHorseChara.setAttribute("taille", "1.55");
                    newHorseChara.setAttribute("poids", "70");


                    Element newHorseRobe = doc.createElement("robe");
                    newHorseRobe.setTextContent("gris");

                    newHorseChara.appendChild(newHorseRobe);

                    newHorse.appendChild(newHorseOrigin);
                    newHorse.appendChild(newHorseChara);

                    horsesParent.insertBefore(newHorse, targetHorse);

                    for (int j = 0; i < horses.getLength(); j++) {
                        Node horse = horses.item(j);
                        if (horse.getNodeType() == Node.ELEMENT_NODE && horse.getNodeName().equals("cheval") && horse.getAttributes().getNamedItem("nom").getTextContent().equals("Comtois")) {
                            targetHorse = horses.item(j);
                            break;
                        }
                    }

                    horsesParent.removeChild(targetHorse);

                }
            }
        }
        writeXML("modified-chevaux.xml");
    }
}
