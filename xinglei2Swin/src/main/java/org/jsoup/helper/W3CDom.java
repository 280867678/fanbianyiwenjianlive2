package org.jsoup.helper;

import com.alipay.sdk.packet.e;
import com.seven.movie.commonservice.pay.bean.rep.PayResultp;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Stack;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Comment;
import org.jsoup.nodes.DataNode;
import org.jsoup.nodes.DocumentType;
import org.jsoup.nodes.Node;
import org.jsoup.nodes.TextNode;
import org.jsoup.select.NodeTraversor;
import org.jsoup.select.NodeVisitor;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class W3CDom {
    protected DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

    protected static class W3CBuilder implements NodeVisitor {
        private static final String xmlnsKey = "xmlns";
        private static final String xmlnsPrefix = "xmlns:";
        private Element dest;
        private final Document doc;
        private final Stack<HashMap<String, String>> namespacesStack = new Stack();

        public W3CBuilder(Document document) {
            this.doc = document;
            this.namespacesStack.push(new HashMap());
        }

        public void head(Node node, int i) {
            i = this.namespacesStack;
            i.push(new HashMap((Map) i.peek()));
            if ((node instanceof org.jsoup.nodes.Element) != 0) {
                org.jsoup.nodes.Element element = (org.jsoup.nodes.Element) node;
                String str = (String) ((HashMap) this.namespacesStack.peek()).get(updateNamespaces(element));
                String tagName = element.tagName();
                if (str == null && tagName.contains(":")) {
                    i = this.doc.createElementNS("", tagName);
                } else {
                    i = this.doc.createElementNS(str, tagName);
                }
                copyAttributes(element, i);
                node = this.dest;
                if (node == null) {
                    this.doc.appendChild(i);
                } else {
                    node.appendChild(i);
                }
                this.dest = i;
            } else if ((node instanceof TextNode) != 0) {
                this.dest.appendChild(this.doc.createTextNode(((TextNode) node).getWholeText()));
            } else if ((node instanceof Comment) != 0) {
                this.dest.appendChild(this.doc.createComment(((Comment) node).getData()));
            } else if ((node instanceof DataNode) != 0) {
                this.dest.appendChild(this.doc.createTextNode(((DataNode) node).getWholeData()));
            }
        }

        public void tail(Node node, int i) {
            if (!((node instanceof org.jsoup.nodes.Element) == null || (this.dest.getParentNode() instanceof Element) == null)) {
                this.dest = (Element) this.dest.getParentNode();
            }
            this.namespacesStack.pop();
        }

        private void copyAttributes(Node node, Element element) {
            node = node.attributes().iterator();
            while (node.hasNext()) {
                Attribute attribute = (Attribute) node.next();
                String replaceAll = attribute.getKey().replaceAll("[^-a-zA-Z0-9_:.]", "");
                if (replaceAll.matches("[a-zA-Z_:][-a-zA-Z0-9_:.]*")) {
                    element.setAttribute(replaceAll, attribute.getValue());
                }
            }
        }

        private String updateNamespaces(org.jsoup.nodes.Element element) {
            Object obj;
            Iterator it = element.attributes().iterator();
            while (true) {
                obj = "";
                if (!it.hasNext()) {
                    break;
                }
                Attribute attribute = (Attribute) it.next();
                String key = attribute.getKey();
                if (!key.equals(xmlnsKey)) {
                    if (key.startsWith(xmlnsPrefix)) {
                        obj = key.substring(6);
                    }
                }
                ((HashMap) this.namespacesStack.peek()).put(obj, attribute.getValue());
            }
            int indexOf = element.tagName().indexOf(":");
            return indexOf > 0 ? element.tagName().substring(0, indexOf) : obj;
        }
    }

    public W3CDom() {
        this.factory.setNamespaceAware(true);
    }

    public static Document convert(org.jsoup.nodes.Document document) {
        return new W3CDom().fromJsoup(document);
    }

    public static String asString(Document document, Map<String, String> map) {
        try {
            Source dOMSource = new DOMSource(document);
            Writer stringWriter = new StringWriter();
            Result streamResult = new StreamResult(stringWriter);
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            if (map != null) {
                newTransformer.setOutputProperties(propertiesFromMap(map));
            }
            if (document.getDoctype() != null) {
                document = document.getDoctype();
                if (StringUtil.isBlank(document.getPublicId()) == null) {
                    newTransformer.setOutputProperty("doctype-public", document.getPublicId());
                }
                String str = "doctype-system";
                if (StringUtil.isBlank(document.getSystemId()) == null) {
                    newTransformer.setOutputProperty(str, document.getSystemId());
                } else if (!(document.getName().equalsIgnoreCase(PayResultp.HTML) == null || StringUtil.isBlank(document.getPublicId()) == null || StringUtil.isBlank(document.getSystemId()) == null)) {
                    newTransformer.setOutputProperty(str, "about:legacy-compat");
                }
            }
            newTransformer.transform(dOMSource, streamResult);
            return stringWriter.toString();
        } catch (Document document2) {
            throw new IllegalStateException(document2);
        }
    }

    static Properties propertiesFromMap(Map<String, String> map) {
        Properties properties = new Properties();
        properties.putAll(map);
        return properties;
    }

    public static HashMap<String, String> OutputHtml() {
        return methodMap(PayResultp.HTML);
    }

    public static HashMap<String, String> OutputXml() {
        return methodMap("xml");
    }

    private static HashMap<String, String> methodMap(String str) {
        HashMap<String, String> hashMap = new HashMap();
        hashMap.put(e.q, str);
        return hashMap;
    }

    public Document fromJsoup(org.jsoup.nodes.Document document) {
        Validate.notNull(document);
        try {
            DocumentBuilder newDocumentBuilder = this.factory.newDocumentBuilder();
            DOMImplementation dOMImplementation = newDocumentBuilder.getDOMImplementation();
            Document newDocument = newDocumentBuilder.newDocument();
            DocumentType documentType = document.documentType();
            if (documentType != null) {
                newDocument.appendChild(dOMImplementation.createDocumentType(documentType.name(), documentType.publicId(), documentType.systemId()));
            }
            newDocument.setXmlStandalone(true);
            convert(document, newDocument);
            return newDocument;
        } catch (org.jsoup.nodes.Document document2) {
            throw new IllegalStateException(document2);
        }
    }

    public void convert(org.jsoup.nodes.Document document, Document document2) {
        if (!StringUtil.isBlank(document.location())) {
            document2.setDocumentURI(document.location());
        }
        NodeTraversor.traverse(new W3CBuilder(document2), document.child(0));
    }

    public String asString(Document document) {
        return asString(document, null);
    }
}
