package org.dom4j.dom;

import java.util.ArrayList;
import java.util.List;
import org.dom4j.AbstractC20362a;
import org.dom4j.AbstractC20441m;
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

/* loaded from: classes.dex */
public class DOMElement extends DefaultElement implements Element {

    /* renamed from: n */
    private static final DocumentFactory f62773n = DOMDocumentFactory.getInstance();

    @Override // org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
        return null;
    }

    @Override // org.w3c.dom.Node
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
        return C20388b.m6707a(this, str, str2);
    }

    @Override // org.dom4j.tree.AbstractElement, org.dom4j.AbstractC20395i, org.w3c.dom.Node
    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    @Override // org.w3c.dom.Node
    public String getPrefix() {
        return getQName().getNamespacePrefix();
    }

    @Override // org.w3c.dom.Node
    public void setPrefix(String str) throws DOMException {
        C20388b.m6708a(this, str);
    }

    @Override // org.w3c.dom.Node
    public String getLocalName() {
        return getQName().getName();
    }

    @Override // org.w3c.dom.Node
    public String getNodeName() {
        return getName();
    }

    @Override // org.w3c.dom.Node
    public Node getParentNode() {
        return C20388b.m6690e(this);
    }

    @Override // org.w3c.dom.Node
    public NodeList getChildNodes() {
        return C20388b.m6719a(content());
    }

    @Override // org.w3c.dom.Node
    public Node getFirstChild() {
        return C20388b.m6679p(node(0));
    }

    @Override // org.w3c.dom.Node
    public Node getLastChild() {
        return C20388b.m6679p(node(nodeCount() - 1));
    }

    @Override // org.w3c.dom.Node
    public Node getPreviousSibling() {
        return C20388b.m6686i(this);
    }

    @Override // org.w3c.dom.Node
    public Node getNextSibling() {
        return C20388b.m6685j(this);
    }

    @Override // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return new C20387a(this);
    }

    @Override // org.w3c.dom.Node
    public Document getOwnerDocument() {
        return C20388b.m6683l(this);
    }

    @Override // org.w3c.dom.Node
    public Node insertBefore(Node node, Node node2) throws DOMException {
        m6726a(node);
        return C20388b.m6705a(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node replaceChild(Node node, Node node2) throws DOMException {
        m6726a(node);
        return C20388b.m6695b(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node removeChild(Node node) throws DOMException {
        return C20388b.m6706a((AbstractC20441m) this, node);
    }

    @Override // org.w3c.dom.Node
    public Node appendChild(Node node) throws DOMException {
        m6726a(node);
        return C20388b.m6696b((AbstractC20441m) this, node);
    }

    /* renamed from: a */
    private void m6726a(Node node) throws DOMException {
        short nodeType = node.getNodeType();
        if (nodeType != 1 && nodeType != 3 && nodeType != 8 && nodeType != 7 && nodeType != 4 && nodeType != 5) {
            throw new DOMException((short) 3, "Given node cannot be a child of element");
        }
    }

    @Override // org.w3c.dom.Node
    public boolean hasChildNodes() {
        return nodeCount() > 0;
    }

    @Override // org.w3c.dom.Node
    public Node cloneNode(boolean z) {
        return C20388b.m6704a(this, z);
    }

    @Override // org.w3c.dom.Node
    public boolean isSupported(String str, String str2) {
        return C20388b.m6697b(this, str, str2);
    }

    @Override // org.w3c.dom.Node
    public boolean hasAttributes() {
        return C20388b.m6680o(this);
    }

    @Override // org.w3c.dom.Element
    public String getTagName() {
        return getName();
    }

    @Override // org.w3c.dom.Element
    public String getAttribute(String str) {
        String attributeValue = attributeValue(str);
        return attributeValue != null ? attributeValue : "";
    }

    @Override // org.w3c.dom.Element
    public void setAttribute(String str, String str2) throws DOMException {
        addAttribute(str, str2);
    }

    @Override // org.w3c.dom.Element
    public void removeAttribute(String str) throws DOMException {
        AbstractC20362a attribute = attribute(str);
        if (attribute != null) {
            remove(attribute);
        }
    }

    @Override // org.w3c.dom.Element
    public Attr getAttributeNode(String str) {
        return C20388b.m6677r(attribute(str));
    }

    @Override // org.w3c.dom.Element
    public Attr setAttributeNode(Attr attr) throws DOMException {
        if (!isReadOnly()) {
            AbstractC20362a attribute = attribute(attr);
            if (attribute != attr) {
                if (attr.getOwnerElement() == null) {
                    AbstractC20362a createAttribute = createAttribute(attr);
                    if (attribute != null) {
                        attribute.detach();
                    }
                    add(createAttribute);
                } else {
                    throw new DOMException((short) 10, "Attribute is already in use");
                }
            }
            return C20388b.m6677r(attribute);
        }
        throw new DOMException((short) 7, "No modification allowed");
    }

    @Override // org.w3c.dom.Element
    public Attr removeAttributeNode(Attr attr) throws DOMException {
        AbstractC20362a attribute = attribute(attr);
        if (attribute != null) {
            attribute.detach();
            return C20388b.m6677r(attribute);
        }
        throw new DOMException((short) 8, "No such attribute");
    }

    @Override // org.w3c.dom.Element
    public String getAttributeNS(String str, String str2) {
        String value;
        AbstractC20362a attribute = attribute(str, str2);
        return (attribute == null || (value = attribute.getValue()) == null) ? "" : value;
    }

    @Override // org.w3c.dom.Element
    public void setAttributeNS(String str, String str2, String str3) throws DOMException {
        AbstractC20362a attribute = attribute(str, str2);
        if (attribute != null) {
            attribute.setValue(str3);
        } else {
            addAttribute(getQName(str, str2), str3);
        }
    }

    @Override // org.w3c.dom.Element
    public void removeAttributeNS(String str, String str2) throws DOMException {
        AbstractC20362a attribute = attribute(str, str2);
        if (attribute != null) {
            remove(attribute);
        }
    }

    @Override // org.w3c.dom.Element
    public Attr getAttributeNodeNS(String str, String str2) {
        AbstractC20362a attribute = attribute(str, str2);
        if (attribute == null) {
            return null;
        }
        C20388b.m6677r(attribute);
        return null;
    }

    @Override // org.w3c.dom.Element
    public Attr setAttributeNodeNS(Attr attr) throws DOMException {
        AbstractC20362a attribute = attribute(attr.getNamespaceURI(), attr.getLocalName());
        if (attribute != null) {
            attribute.setValue(attr.getValue());
        } else {
            attribute = createAttribute(attr);
            add(attribute);
        }
        return C20388b.m6677r(attribute);
    }

    @Override // org.w3c.dom.Element
    public NodeList getElementsByTagName(String str) {
        ArrayList arrayList = new ArrayList();
        C20388b.m6718a(arrayList, this, str);
        return C20388b.m6719a(arrayList);
    }

    @Override // org.w3c.dom.Element
    public NodeList getElementsByTagNameNS(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        C20388b.m6717a(arrayList, this, str, str2);
        return C20388b.m6719a(arrayList);
    }

    @Override // org.w3c.dom.Element
    public boolean hasAttribute(String str) {
        return attribute(str) != null;
    }

    @Override // org.w3c.dom.Element
    public boolean hasAttributeNS(String str, String str2) {
        return attribute(str, str2) != null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.dom4j.tree.DefaultElement, org.dom4j.tree.AbstractElement, org.dom4j.tree.AbstractNode
    public DocumentFactory getDocumentFactory() {
        DocumentFactory documentFactory = getQName().getDocumentFactory();
        return documentFactory != null ? documentFactory : f62773n;
    }

    protected AbstractC20362a attribute(Attr attr) {
        return attribute(f62773n.createQName(attr.getLocalName(), attr.getPrefix(), attr.getNamespaceURI()));
    }

    protected AbstractC20362a attribute(String str, String str2) {
        List<AbstractC20362a> attributeList = attributeList();
        attributeList.size();
        for (AbstractC20362a aVar : attributeList) {
            if (str2.equals(aVar.getName()) && (((str == null || str.length() == 0) && (aVar.getNamespaceURI() == null || aVar.getNamespaceURI().length() == 0)) || (str != null && str.equals(aVar.getNamespaceURI())))) {
                return aVar;
            }
        }
        return null;
    }

    protected AbstractC20362a createAttribute(Attr attr) {
        QName qName;
        String localName = attr.getLocalName();
        if (localName != null) {
            qName = getDocumentFactory().createQName(localName, attr.getPrefix(), attr.getNamespaceURI());
        } else {
            qName = getDocumentFactory().createQName(attr.getName());
        }
        return new DOMAttribute(qName, attr.getValue());
    }

    protected QName getQName(String str, String str2) {
        String str3;
        int indexOf = str2.indexOf(58);
        if (indexOf >= 0) {
            str3 = str2.substring(0, indexOf);
            str2 = str2.substring(indexOf + 1);
        } else {
            str3 = "";
        }
        return getDocumentFactory().createQName(str2, str3, str);
    }

    @Override // org.w3c.dom.Element
    public TypeInfo getSchemaTypeInfo() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Element
    public void setIdAttribute(String str, boolean z) throws DOMException {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Element
    public void setIdAttributeNS(String str, String str2, boolean z) throws DOMException {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Element
    public void setIdAttributeNode(Attr attr, boolean z) throws DOMException {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Node
    public String getBaseURI() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Node
    public short compareDocumentPosition(Node node) throws DOMException {
        C20388b.m6721a();
        return (short) 0;
    }

    @Override // org.w3c.dom.Node
    public String getTextContent() throws DOMException {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Node
    public void setTextContent(String str) throws DOMException {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Node
    public boolean isSameNode(Node node) {
        return C20388b.m6694b((Node) this, node);
    }

    @Override // org.w3c.dom.Node
    public String lookupPrefix(String str) {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Node
    public boolean isDefaultNamespace(String str) {
        C20388b.m6721a();
        return false;
    }

    @Override // org.w3c.dom.Node
    public String lookupNamespaceURI(String str) {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Node
    public boolean isEqualNode(Node node) {
        return C20388b.m6703a((Node) this, node);
    }

    @Override // org.w3c.dom.Node
    public Object getFeature(String str, String str2) {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Node
    public Object setUserData(String str, Object obj, UserDataHandler userDataHandler) {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Node
    public Object getUserData(String str) {
        C20388b.m6721a();
        return null;
    }
}
