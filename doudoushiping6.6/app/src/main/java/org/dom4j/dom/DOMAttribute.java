package org.dom4j.dom;

import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.QName;
import org.dom4j.tree.DefaultAttribute;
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
public class DOMAttribute extends DefaultAttribute implements Attr {
    @Override // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public Node getParentNode() {
        return null;
    }

    @Override // org.w3c.dom.Attr
    public boolean getSpecified() {
        return true;
    }

    public DOMAttribute(QName qName) {
        super(qName);
    }

    public DOMAttribute(QName qName, String str) {
        super(qName, str);
    }

    public DOMAttribute(AbstractC20395i iVar, QName qName, String str) {
        super(iVar, qName, str);
    }

    public boolean supports(String str, String str2) {
        return C20388b.m6707a(this, str, str2);
    }

    @Override // org.dom4j.tree.AbstractAttribute, org.dom4j.AbstractC20362a, org.w3c.dom.Node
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
    public String getNodeValue() throws DOMException {
        return C20388b.m6691d(this);
    }

    @Override // org.w3c.dom.Node
    public void setNodeValue(String str) throws DOMException {
        C20388b.m6698b(this, str);
    }

    @Override // org.w3c.dom.Node
    public NodeList getChildNodes() {
        return C20388b.m6689f(this);
    }

    @Override // org.w3c.dom.Node
    public Node getFirstChild() {
        return C20388b.m6688g(this);
    }

    @Override // org.w3c.dom.Node
    public Node getLastChild() {
        return C20388b.m6687h(this);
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
    public Document getOwnerDocument() {
        return C20388b.m6683l(this);
    }

    @Override // org.w3c.dom.Node
    public Node insertBefore(Node node, Node node2) throws DOMException {
        m6732a(node);
        return C20388b.m6705a(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node replaceChild(Node node, Node node2) throws DOMException {
        m6732a(node);
        return C20388b.m6695b(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node removeChild(Node node) throws DOMException {
        return C20388b.m6706a((AbstractC20441m) this, node);
    }

    @Override // org.w3c.dom.Node
    public Node appendChild(Node node) throws DOMException {
        m6732a(node);
        return C20388b.m6696b((AbstractC20441m) this, node);
    }

    /* renamed from: a */
    private void m6732a(Node node) throws DOMException {
        short nodeType = node.getNodeType();
        if (nodeType != 3 && nodeType != 5) {
            throw new DOMException((short) 3, "The node cannot be a child of attribute");
        }
    }

    @Override // org.w3c.dom.Node
    public boolean hasChildNodes() {
        return C20388b.m6682m(this);
    }

    @Override // org.w3c.dom.Node
    public Node cloneNode(boolean z) {
        return C20388b.m6704a(this, z);
    }

    @Override // org.w3c.dom.Node
    public void normalize() {
        C20388b.m6681n(this);
    }

    @Override // org.w3c.dom.Node
    public boolean isSupported(String str, String str2) {
        return C20388b.m6697b(this, str, str2);
    }

    @Override // org.w3c.dom.Node
    public boolean hasAttributes() {
        return C20388b.m6680o(this);
    }

    @Override // org.w3c.dom.Attr
    public Element getOwnerElement() {
        return C20388b.m6678q(getParent());
    }

    @Override // org.w3c.dom.Attr
    public TypeInfo getSchemaTypeInfo() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Attr
    public boolean isId() {
        C20388b.m6721a();
        return false;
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
        return getValue();
    }

    @Override // org.w3c.dom.Node
    public void setTextContent(String str) throws DOMException {
        setValue(str);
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
