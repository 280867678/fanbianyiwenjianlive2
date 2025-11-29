package org.dom4j.dom;

import org.dom4j.AbstractC20382c;
import org.dom4j.AbstractC20384d;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.tree.DefaultCDATA;
import org.w3c.dom.CDATASection;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Text;
import org.w3c.dom.UserDataHandler;

/* loaded from: classes.dex */
public class DOMCDATA extends DefaultCDATA implements CDATASection {
    @Override // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public String getNodeName() {
        return "#cdata-section";
    }

    public DOMCDATA(String str) {
        super(str);
    }

    public DOMCDATA(AbstractC20395i iVar, String str) {
        super(iVar, str);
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
        return C20388b.m6699b((AbstractC20441m) this);
    }

    @Override // org.w3c.dom.Node
    public void setPrefix(String str) throws DOMException {
        C20388b.m6708a((AbstractC20441m) this, str);
    }

    @Override // org.w3c.dom.Node
    public String getLocalName() {
        return C20388b.m6692c((AbstractC20441m) this);
    }

    @Override // org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
        return C20388b.m6691d(this);
    }

    @Override // org.w3c.dom.Node
    public void setNodeValue(String str) throws DOMException {
        C20388b.m6698b((AbstractC20441m) this, str);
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
        m6731a(node);
        return C20388b.m6705a(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node replaceChild(Node node, Node node2) throws DOMException {
        m6731a(node);
        return C20388b.m6695b(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node removeChild(Node node) throws DOMException {
        return C20388b.m6706a((AbstractC20441m) this, node);
    }

    @Override // org.w3c.dom.Node
    public Node appendChild(Node node) throws DOMException {
        m6731a(node);
        return C20388b.m6696b((AbstractC20441m) this, node);
    }

    /* renamed from: a */
    private void m6731a(Node node) throws DOMException {
        throw new DOMException((short) 3, "CDATASection nodes cannot have children");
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

    @Override // org.w3c.dom.CharacterData
    public String getData() throws DOMException {
        return C20388b.m6716a((AbstractC20384d) this);
    }

    @Override // org.w3c.dom.CharacterData
    public void setData(String str) throws DOMException {
        C20388b.m6712a((AbstractC20384d) this, str);
    }

    @Override // org.w3c.dom.CharacterData
    public int getLength() {
        return C20388b.m6702b((AbstractC20384d) this);
    }

    @Override // org.w3c.dom.CharacterData
    public String substringData(int i, int i2) throws DOMException {
        return C20388b.m6715a(this, i, i2);
    }

    @Override // org.w3c.dom.CharacterData
    public void appendData(String str) throws DOMException {
        C20388b.m6700b((AbstractC20384d) this, str);
    }

    @Override // org.w3c.dom.CharacterData
    public void insertData(int i, String str) throws DOMException {
        C20388b.m6713a(this, i, str);
    }

    @Override // org.w3c.dom.CharacterData
    public void deleteData(int i, int i2) throws DOMException {
        C20388b.m6701b(this, i, i2);
    }

    @Override // org.w3c.dom.CharacterData
    public void replaceData(int i, int i2, String str) throws DOMException {
        C20388b.m6714a(this, i, i2, str);
    }

    @Override // org.w3c.dom.Text
    public Text splitText(int i) throws DOMException {
        if (!isReadOnly()) {
            String text = getText();
            int length = text != null ? text.length() : 0;
            if (i < 0 || i >= length) {
                throw new DOMException((short) 1, "No text at offset: " + i);
            }
            String substring = text.substring(0, i);
            String substring2 = text.substring(i);
            setText(substring);
            AbstractC20395i parent = getParent();
            AbstractC20382c createCDATA = createCDATA(substring2);
            if (parent != null) {
                parent.add(createCDATA);
            }
            return C20388b.m6693c((AbstractC20384d) createCDATA);
        }
        throw new DOMException((short) 7, "CharacterData node is read only: " + this);
    }

    protected AbstractC20382c createCDATA(String str) {
        return new DOMCDATA(str);
    }

    @Override // org.w3c.dom.Text
    public boolean isElementContentWhitespace() {
        C20388b.m6721a();
        return false;
    }

    @Override // org.w3c.dom.Text
    public String getWholeText() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Text
    public Text replaceWholeText(String str) throws DOMException {
        C20388b.m6721a();
        return null;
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
