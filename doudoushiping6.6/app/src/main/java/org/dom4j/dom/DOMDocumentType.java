package org.dom4j.dom;

import org.dom4j.AbstractC20441m;
import org.dom4j.tree.DefaultDocumentType;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.UserDataHandler;

/* loaded from: classes.dex */
public class DOMDocumentType extends DefaultDocumentType implements DocumentType {
    @Override // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return null;
    }

    @Override // org.w3c.dom.DocumentType
    public NamedNodeMap getEntities() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
        return null;
    }

    @Override // org.w3c.dom.DocumentType
    public NamedNodeMap getNotations() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public void setNodeValue(String str) throws DOMException {
    }

    public DOMDocumentType() {
    }

    public DOMDocumentType(String str, String str2) {
        super(str, str2);
    }

    public DOMDocumentType(String str, String str2, String str3) {
        super(str, str2, str3);
    }

    public boolean supports(String str, String str2) {
        return C20388b.m6707a(this, str, str2);
    }

    @Override // org.w3c.dom.Node
    public String getNamespaceURI() {
        return C20388b.m6709a((AbstractC20441m) this);
    }

    @Override // org.w3c.dom.Node
    public String getPrefix() {
        return C20388b.m6699b(this);
    }

    @Override // org.w3c.dom.Node
    public void setPrefix(String str) throws DOMException {
        C20388b.m6708a(this, str);
    }

    @Override // org.w3c.dom.Node
    public String getLocalName() {
        return C20388b.m6692c(this);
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
        m6727a(node);
        return C20388b.m6705a(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node replaceChild(Node node, Node node2) throws DOMException {
        m6727a(node);
        return C20388b.m6695b(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node removeChild(Node node) throws DOMException {
        return C20388b.m6706a((AbstractC20441m) this, node);
    }

    @Override // org.w3c.dom.Node
    public Node appendChild(Node node) throws DOMException {
        m6727a(node);
        return C20388b.m6696b((AbstractC20441m) this, node);
    }

    /* renamed from: a */
    private void m6727a(Node node) throws DOMException {
        throw new DOMException((short) 3, "DocumentType nodes cannot have children");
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

    @Override // org.w3c.dom.DocumentType
    public String getPublicId() {
        return getPublicID();
    }

    @Override // org.w3c.dom.DocumentType
    public String getSystemId() {
        return getSystemID();
    }

    @Override // org.w3c.dom.DocumentType
    public String getInternalSubset() {
        return getElementName();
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
        C20388b.m6721a();
        return false;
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

    @Override // org.dom4j.tree.AbstractDocumentType, org.dom4j.tree.AbstractNode, org.dom4j.AbstractC20441m
    public short getNodeType() {
        C20388b.m6721a();
        return (short) 0;
    }
}
