package org.dom4j.dom;

import java.util.ArrayList;
import java.util.List;
import org.dom4j.Attribute;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;
import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.TypeInfo;
import org.w3c.dom.UserDataHandler;

public class DOMElement extends DefaultElement implements Element {
    private static final DocumentFactory DOCUMENT_FACTORY = DOMDocumentFactory.getInstance();

    public String getNodeValue() throws DOMException {
        return null;
    }

    public void setNodeValue(String str) throws DOMException {
    }

    public DOMElement(String str) {
        super(str);
    }

    public DOMElement(QName qName) {
        super(qName);
    }

    public DOMElement(QName qName, int i) {
        super(qName, i);
    }

    public DOMElement(String str, Namespace namespace) {
        super(str, namespace);
    }

    public boolean supports(String str, String str2) {
        return DOMNodeHelper.supports(this, str, str2);
    }

    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    public String getPrefix() {
        return getQName().getNamespacePrefix();
    }

    public void setPrefix(String str) throws DOMException {
        DOMNodeHelper.setPrefix(this, str);
    }

    public String getLocalName() {
        return getQName().getName();
    }

    public String getNodeName() {
        return getName();
    }

    public Node getParentNode() {
        return DOMNodeHelper.getParentNode(this);
    }

    public NodeList getChildNodes() {
        return DOMNodeHelper.createNodeList(content());
    }

    public Node getFirstChild() {
        return DOMNodeHelper.asDOMNode(node(0));
    }

    public Node getLastChild() {
        return DOMNodeHelper.asDOMNode(node(nodeCount() - 1));
    }

    public Node getPreviousSibling() {
        return DOMNodeHelper.getPreviousSibling(this);
    }

    public Node getNextSibling() {
        return DOMNodeHelper.getNextSibling(this);
    }

    public NamedNodeMap getAttributes() {
        return new DOMAttributeNodeMap(this);
    }

    public Document getOwnerDocument() {
        return DOMNodeHelper.getOwnerDocument(this);
    }

    public Node insertBefore(Node node, Node node2) throws DOMException {
        checkNewChildNode(node);
        return DOMNodeHelper.insertBefore(this, node, node2);
    }

    public Node replaceChild(Node node, Node node2) throws DOMException {
        checkNewChildNode(node);
        return DOMNodeHelper.replaceChild(this, node, node2);
    }

    public Node removeChild(Node node) throws DOMException {
        return DOMNodeHelper.removeChild(this, node);
    }

    public Node appendChild(Node node) throws DOMException {
        checkNewChildNode(node);
        return DOMNodeHelper.appendChild(this, node);
    }

    private void checkNewChildNode(Node node) throws DOMException {
        node = node.getNodeType();
        if (node != 1 && node != 3 && node != 8 && node != 7 && node != 4) {
            if (node != 5) {
                throw new DOMException((short) 3, "Given node cannot be a child of element");
            }
        }
    }

    public boolean hasChildNodes() {
        return nodeCount() > 0;
    }

    public Node cloneNode(boolean z) {
        return DOMNodeHelper.cloneNode(this, z);
    }

    public boolean isSupported(String str, String str2) {
        return DOMNodeHelper.isSupported(this, str, str2);
    }

    public boolean hasAttributes() {
        return DOMNodeHelper.hasAttributes(this);
    }

    public String getTagName() {
        return getName();
    }

    public String getAttribute(String str) {
        str = attributeValue(str);
        return str != null ? str : "";
    }

    public void setAttribute(String str, String str2) throws DOMException {
        addAttribute(str, str2);
    }

    public void removeAttribute(String str) throws DOMException {
        str = attribute(str);
        if (str != null) {
            remove(str);
        }
    }

    public Attr getAttributeNode(String str) {
        return DOMNodeHelper.asDOMAttr(attribute(str));
    }

    public Attr setAttributeNode(Attr attr) throws DOMException {
        if (isReadOnly()) {
            throw new DOMException((short) 7, "No modification allowed");
        }
        Attr attribute = attribute(attr);
        if (attribute != attr) {
            if (attr.getOwnerElement() == null) {
                attr = createAttribute(attr);
                if (attribute != null) {
                    attribute.detach();
                }
                add(attr);
            } else {
                throw new DOMException((short) 10, "Attribute is already in use");
            }
        }
        return DOMNodeHelper.asDOMAttr(attribute);
    }

    public Attr removeAttributeNode(Attr attr) throws DOMException {
        attr = attribute(attr);
        if (attr != null) {
            attr.detach();
            return DOMNodeHelper.asDOMAttr(attr);
        }
        throw new DOMException((short) 8, "No such attribute");
    }

    public String getAttributeNS(String str, String str2) {
        str = attribute(str, str2);
        if (str != null) {
            str = str.getValue();
            if (str != null) {
                return str;
            }
        }
        return "";
    }

    public void setAttributeNS(String str, String str2, String str3) throws DOMException {
        Attribute attribute = attribute(str, str2);
        if (attribute != null) {
            attribute.setValue(str3);
        } else {
            addAttribute(getQName(str, str2), str3);
        }
    }

    public void removeAttributeNS(String str, String str2) throws DOMException {
        str = attribute(str, str2);
        if (str != null) {
            remove(str);
        }
    }

    public Attr getAttributeNodeNS(String str, String str2) {
        str = attribute(str, str2);
        if (str != null) {
            DOMNodeHelper.asDOMAttr(str);
        }
        return null;
    }

    public Attr setAttributeNodeNS(Attr attr) throws DOMException {
        org.dom4j.Node attribute = attribute(attr.getNamespaceURI(), attr.getLocalName());
        if (attribute != null) {
            attribute.setValue(attr.getValue());
        } else {
            attribute = createAttribute(attr);
            add(attribute);
        }
        return DOMNodeHelper.asDOMAttr(attribute);
    }

    public NodeList getElementsByTagName(String str) {
        List arrayList = new ArrayList();
        DOMNodeHelper.appendElementsByTagName(arrayList, this, str);
        return DOMNodeHelper.createNodeList(arrayList);
    }

    public NodeList getElementsByTagNameNS(String str, String str2) {
        List arrayList = new ArrayList();
        DOMNodeHelper.appendElementsByTagNameNS(arrayList, this, str, str2);
        return DOMNodeHelper.createNodeList(arrayList);
    }

    public boolean hasAttribute(String str) {
        return attribute(str) != null ? true : null;
    }

    public boolean hasAttributeNS(String str, String str2) {
        return attribute(str, str2) != null ? true : null;
    }

    protected DocumentFactory getDocumentFactory() {
        DocumentFactory documentFactory = getQName().getDocumentFactory();
        return documentFactory != null ? documentFactory : DOCUMENT_FACTORY;
    }

    protected Attribute attribute(Attr attr) {
        return attribute(DOCUMENT_FACTORY.createQName(attr.getLocalName(), attr.getPrefix(), attr.getNamespaceURI()));
    }

    protected Attribute attribute(String str, String str2) {
        List<Attribute> attributeList = attributeList();
        attributeList.size();
        for (Attribute attribute : attributeList) {
            if (str2.equals(attribute.getName()) && (((str == null || str.length() == 0) && (attribute.getNamespaceURI() == null || attribute.getNamespaceURI().length() == 0)) || (str != null && str.equals(attribute.getNamespaceURI())))) {
                return attribute;
            }
        }
        return null;
    }

    protected Attribute createAttribute(Attr attr) {
        QName createQName;
        String localName = attr.getLocalName();
        if (localName != null) {
            createQName = getDocumentFactory().createQName(localName, attr.getPrefix(), attr.getNamespaceURI());
        } else {
            createQName = getDocumentFactory().createQName(attr.getName());
        }
        return new DOMAttribute(createQName, attr.getValue());
    }

    protected QName getQName(String str, String str2) {
        String substring;
        int indexOf = str2.indexOf(58);
        if (indexOf >= 0) {
            substring = str2.substring(0, indexOf);
            str2 = str2.substring(indexOf + 1);
        } else {
            substring = "";
        }
        return getDocumentFactory().createQName(str2, substring, str);
    }

    public TypeInfo getSchemaTypeInfo() {
        DOMNodeHelper.notSupported();
        return null;
    }

    public void setIdAttribute(String str, boolean z) throws DOMException {
        DOMNodeHelper.notSupported();
    }

    public void setIdAttributeNS(String str, String str2, boolean z) throws DOMException {
        DOMNodeHelper.notSupported();
    }

    public void setIdAttributeNode(Attr attr, boolean z) throws DOMException {
        DOMNodeHelper.notSupported();
    }

    public String getBaseURI() {
        DOMNodeHelper.notSupported();
        return null;
    }

    public short compareDocumentPosition(Node node) throws DOMException {
        DOMNodeHelper.notSupported();
        return null;
    }

    public String getTextContent() throws DOMException {
        DOMNodeHelper.notSupported();
        return null;
    }

    public void setTextContent(String str) throws DOMException {
        DOMNodeHelper.notSupported();
    }

    public boolean isSameNode(Node node) {
        return DOMNodeHelper.isNodeSame(this, node);
    }

    public String lookupPrefix(String str) {
        DOMNodeHelper.notSupported();
        return null;
    }

    public boolean isDefaultNamespace(String str) {
        DOMNodeHelper.notSupported();
        return null;
    }

    public String lookupNamespaceURI(String str) {
        DOMNodeHelper.notSupported();
        return null;
    }

    public boolean isEqualNode(Node node) {
        return DOMNodeHelper.isNodeEquals(this, node);
    }

    public Object getFeature(String str, String str2) {
        DOMNodeHelper.notSupported();
        return null;
    }

    public Object setUserData(String str, Object obj, UserDataHandler userDataHandler) {
        DOMNodeHelper.notSupported();
        return null;
    }

    public Object getUserData(String str) {
        DOMNodeHelper.notSupported();
        return null;
    }
}
