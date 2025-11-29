package org.fourthline.cling.model;

import com.alipay.sdk.sys.a;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

public class XMLUtil {
    public static String documentToString(Document document) throws Exception {
        return documentToString(document, true);
    }

    public static String documentToString(Document document, boolean z) throws Exception {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<?xml version=\"1.0\" encoding=\"utf-8\" standalone=\"");
        stringBuilder.append(z ? "yes" : "no");
        stringBuilder.append("\"?>");
        z = stringBuilder.toString();
        stringBuilder = new StringBuilder();
        stringBuilder.append(z);
        stringBuilder.append(nodeToString(document.getDocumentElement(), new HashSet(), document.getDocumentElement().getNamespaceURI()));
        return stringBuilder.toString();
    }

    public static String documentToFragmentString(Document document) throws Exception {
        return nodeToString(document.getDocumentElement(), new HashSet(), document.getDocumentElement().getNamespaceURI());
    }

    protected static String nodeToString(Node node, Set<String> set, String str) throws Exception {
        StringBuilder stringBuilder = new StringBuilder();
        if (node == null) {
            return "";
        }
        if (node instanceof Element) {
            Object obj;
            Element element = (Element) node;
            stringBuilder.append("<");
            stringBuilder.append(element.getNodeName());
            Map hashMap = new HashMap();
            if (!(element.getPrefix() == null || set.contains(element.getPrefix()))) {
                hashMap.put(element.getPrefix(), element.getNamespaceURI());
            }
            String str2 = "=\"";
            String str3 = "\"";
            if (element.hasAttributes()) {
                NamedNodeMap attributes = element.getAttributes();
                for (int i = 0; i < attributes.getLength(); i++) {
                    Node item = attributes.item(i);
                    if (!item.getNodeName().startsWith("xmlns")) {
                        if (!(item.getPrefix() == null || set.contains(item.getPrefix()))) {
                            hashMap.put(item.getPrefix(), element.getNamespaceURI());
                        }
                        stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
                        stringBuilder.append(item.getNodeName());
                        stringBuilder.append(str2);
                        stringBuilder.append(item.getNodeValue());
                        stringBuilder.append(str3);
                    }
                }
            }
            if (!(str == null || hashMap.containsValue(str) || str.equals(element.getParentNode().getNamespaceURI()))) {
                stringBuilder.append(" xmlns=\"");
                stringBuilder.append(str);
                stringBuilder.append(str3);
            }
            for (Entry entry : hashMap.entrySet()) {
                stringBuilder.append(" xmlns:");
                stringBuilder.append((String) entry.getKey());
                stringBuilder.append(str2);
                stringBuilder.append((String) entry.getValue());
                stringBuilder.append(str3);
                set.add(entry.getKey());
            }
            str = element.getChildNodes();
            for (int i2 = 0; i2 < str.getLength(); i2++) {
                if (str.item(i2).getNodeType() != (short) 2) {
                    obj = null;
                    break;
                }
            }
            obj = 1;
            if (obj == null) {
                String str4 = ">";
                stringBuilder.append(str4);
                for (int i3 = 0; i3 < str.getLength(); i3++) {
                    stringBuilder.append(nodeToString(str.item(i3), set, str.item(i3).getNamespaceURI()));
                }
                stringBuilder.append("</");
                stringBuilder.append(element.getNodeName());
                stringBuilder.append(str4);
            } else {
                stringBuilder.append("/>");
            }
            for (String str5 : hashMap.keySet()) {
                set.remove(str5);
            }
        } else if (node.getNodeValue() != null) {
            stringBuilder.append(encodeText(node.getNodeValue(), node instanceof Attr));
        }
        return stringBuilder.toString();
    }

    public static String encodeText(String str) {
        return encodeText(str, true);
    }

    public static String encodeText(String str, boolean z) {
        str = str.replaceAll(a.b, "&amp;").replaceAll("<", "&lt;").replaceAll(">", "&gt;");
        return z ? str.replaceAll("'", "&apos;").replaceAll("\"", "&quot;") : str;
    }

    public static Element appendNewElement(Document document, Element element, Enum enumR) {
        return appendNewElement(document, element, enumR.toString());
    }

    public static Element appendNewElement(Document document, Element element, String str) {
        document = document.createElement(str);
        element.appendChild(document);
        return document;
    }

    public static Element appendNewElementIfNotNull(Document document, Element element, Enum enumR, Object obj) {
        return appendNewElementIfNotNull(document, element, enumR, obj, null);
    }

    public static Element appendNewElementIfNotNull(Document document, Element element, Enum enumR, Object obj, String str) {
        return appendNewElementIfNotNull(document, element, enumR.toString(), obj, str);
    }

    public static Element appendNewElementIfNotNull(Document document, Element element, String str, Object obj) {
        return appendNewElementIfNotNull(document, element, str, obj, null);
    }

    public static Element appendNewElementIfNotNull(Document document, Element element, String str, Object obj, String str2) {
        return obj == null ? element : appendNewElement(document, element, str, obj, str2);
    }

    public static Element appendNewElement(Document document, Element element, String str, Object obj) {
        return appendNewElement(document, element, str, obj, null);
    }

    public static Element appendNewElement(Document document, Element element, String str, Object obj, String str2) {
        if (str2 != null) {
            str = document.createElementNS(str2, str);
        } else {
            str = document.createElement(str);
        }
        if (obj != null) {
            str.appendChild(document.createTextNode(obj.toString()));
        }
        element.appendChild(str);
        return str;
    }

    public static String getTextContent(Node node) {
        StringBuffer stringBuffer = new StringBuffer();
        node = node.getChildNodes();
        for (int i = 0; i < node.getLength(); i++) {
            Node item = node.item(i);
            if (item.getNodeType() == (short) 3) {
                stringBuffer.append(item.getNodeValue());
            }
        }
        return stringBuffer.toString();
    }
}
