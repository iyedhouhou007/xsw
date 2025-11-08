import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

public class DomNavigator {

    public static void main(String args[]) {

        try { // Parser instance with JAXP

//            File fdom = new File("chevaux.xml");
//
//            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
//
//            DocumentBuilder builder = factory.newDocumentBuilder();
//
//// Document analysis
//
//            Document dom = builder.parse(fdom);
//
//            Node elementRacine = dom.getDocumentElement();

// Initialize the route with number 1

            add_last_element_to_file("data.xml", "idk", "pls mannn im tired");

// Serialize the document to the standard output

//            TransformerFactory fact = TransformerFactory.newInstance();
//
//            Transformer tr = fact.newTransformer();
//
//            Source input = new DOMSource(dom);
//
//            Result output = new StreamResult(System.out);

//            tr.transform(input, output);

        } catch (Exception e) {
            System.out.println("Error ! " + e.getMessage());

        }

    }

    private static int walk_tree(Node noeud, int numero) {

        String str = new String();

        numero++;


        String nodeName = noeud.getNodeName();
        String nodeValue = noeud.getNodeValue();

        System.out.printf("(%d)----- Name: %s |||||| Type: %s ||||| Value: %s\n", numero, nodeName, noeud.getNodeType(), nodeValue);

// Node numbering if it is of type texte

        if (noeud.getNodeType() == Node.TEXT_NODE) {

            str = "(" + numero + ") " + noeud.getNodeValue();

            noeud.setNodeValue(str);

        }

// Curve path if the node has threads

        if (noeud.hasChildNodes()) {

// Retrieve the list of threads of the current node (list of type NodeList)

            NodeList fils = noeud.getChildNodes();

// List path and cursory call

            for (int i = 0; i < fils.getLength(); i++)

                numero = walk_tree(fils.item(i), numero);

        }

        return numero;

    }


    private static int walk_tree_display_att(Node noeud, int numero) {
        numero++;
        String nodeName = noeud.getNodeName();

        if (noeud.hasAttributes()) {
            NamedNodeMap attributes = noeud.getAttributes();
            String attString = "[ ";
            for (int i = 0; i < attributes.getLength(); i++) {
                Node attribute = attributes.item(i);
                attString = attString + attribute.getNodeName() + " = " + attribute.getNodeValue() + ", ";
            }
            attString = attString + " ]";
            System.out.printf("(%d)----- Name: %s - attributes: %s \n", numero, nodeName, attString);
        }

        // Curve path if the node has threads
        if (noeud.hasChildNodes()) {
            // Retrieve the list of threads of the current node (list of type NodeList)
            NodeList fils = noeud.getChildNodes();
            // List path and cursory call
            for (int i = 0; i < fils.getLength(); i++)
                numero = walk_tree_display_att(fils.item(i), numero);
        }
        return numero;
    }

    private static int walk_tree_display_name(Node node, String targetName, int numero) {
        numero++;

        if (node.getNodeType() == Node.ELEMENT_NODE && node.getNodeName().equals(targetName)) {
            String value = node.getTextContent().trim();
            System.out.printf("(%d) Name: %s ||| Type: ELEMENT_NODE ||| Value: %s\n", numero, node.getNodeName(), value);
        }

        // Traverse child nodes
        if (node.hasChildNodes()) {
            NodeList children = node.getChildNodes();
            for (int i = 0; i < children.getLength(); i++) {
                numero = walk_tree_display_name(children.item(i), targetName, numero);
            }
        }

        return numero;
    }

    private static void add_last_element_to_file(String f, String E, String C) throws Exception {

        File fdom = new File(f);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        // Document analysis
        Document dom = builder.parse(fdom);
        Node elementRacine = dom.getDocumentElement();

        Node newElement = dom.createElement(E);
        newElement.setTextContent(C);
        elementRacine.appendChild(newElement);

        TransformerFactory fact = TransformerFactory.newInstance();
        Transformer tr = fact.newTransformer();

        DOMSource input = new DOMSource(dom);
        StreamResult output = new StreamResult(System.out);
        tr.transform(input, output);
    }
}