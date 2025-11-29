package org.dom4j.dom;

import java.util.ArrayList;
import org.dom4j.AbstractC20395i;
import org.dom4j.AbstractC20441m;
import org.dom4j.DocumentFactory;
import org.dom4j.tree.DefaultDocument;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.Comment;
import org.w3c.dom.DOMConfiguration;
import org.w3c.dom.DOMException;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentFragment;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.EntityReference;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;
import org.w3c.dom.UserDataHandler;

/* loaded from: classes.dex */
public class DOMDocument extends DefaultDocument implements Document {

    /* renamed from: n */
    private static final DOMDocumentFactory f62771n = (DOMDocumentFactory) DOMDocumentFactory.getInstance();

    @Override // org.w3c.dom.Node
    public NamedNodeMap getAttributes() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public String getNodeName() {
        return "#document";
    }

    @Override // org.w3c.dom.Node
    public String getNodeValue() throws DOMException {
        return null;
    }

    @Override // org.w3c.dom.Node
    public Document getOwnerDocument() {
        return null;
    }

    @Override // org.w3c.dom.Node
    public void setNodeValue(String str) throws DOMException {
    }

    public DOMDocument() {
        m6729a();
    }

    public DOMDocument(String str) {
        super(str);
        m6729a();
    }

    public DOMDocument(DOMElement dOMElement) {
        super(dOMElement);
        m6729a();
    }

    public DOMDocument(DOMDocumentType dOMDocumentType) {
        super(dOMDocumentType);
        m6729a();
    }

    public DOMDocument(DOMElement dOMElement, DOMDocumentType dOMDocumentType) {
        super(dOMElement, dOMDocumentType);
        m6729a();
    }

    public DOMDocument(String str, DOMElement dOMElement, DOMDocumentType dOMDocumentType) {
        super(str, dOMElement, dOMDocumentType);
        m6729a();
    }

    /* renamed from: a */
    private void m6729a() {
        setDocumentFactory(f62771n);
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
    public Node insertBefore(Node node, Node node2) throws DOMException {
        m6728a(node);
        return C20388b.m6705a(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node replaceChild(Node node, Node node2) throws DOMException {
        m6728a(node);
        return C20388b.m6695b(this, node, node2);
    }

    @Override // org.w3c.dom.Node
    public Node removeChild(Node node) throws DOMException {
        return C20388b.m6706a((AbstractC20441m) this, node);
    }

    @Override // org.w3c.dom.Node
    public Node appendChild(Node node) throws DOMException {
        m6728a(node);
        return C20388b.m6696b((AbstractC20441m) this, node);
    }

    /* renamed from: a */
    private void m6728a(Node node) throws DOMException {
        short nodeType = node.getNodeType();
        if (nodeType != 1 && nodeType != 8 && nodeType != 7 && nodeType != 10) {
            throw new DOMException((short) 3, "Given node cannot be a child of document");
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

    @Override // org.w3c.dom.Document
    public NodeList getElementsByTagName(String str) {
        ArrayList arrayList = new ArrayList();
        C20388b.m6718a(arrayList, this, str);
        return C20388b.m6719a(arrayList);
    }

    @Override // org.w3c.dom.Document
    public NodeList getElementsByTagNameNS(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        C20388b.m6717a(arrayList, this, str, str2);
        return C20388b.m6719a(arrayList);
    }

    @Override // org.w3c.dom.Document
    public DocumentType getDoctype() {
        return C20388b.m6710a(getDocType());
    }

    @Override // org.w3c.dom.Document
    public DOMImplementation getImplementation() {
        if (getDocumentFactory() instanceof DOMImplementation) {
            return (DOMImplementation) getDocumentFactory();
        }
        return f62771n;
    }

    @Override // org.w3c.dom.Document
    public Element getDocumentElement() {
        return C20388b.m6678q(getRootElement());
    }

    @Override // org.w3c.dom.Document
    public Element createElement(String str) throws DOMException {
        return (Element) getDocumentFactory().createElement(str);
    }

    @Override // org.w3c.dom.Document
    public DocumentFragment createDocumentFragment() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public Text createTextNode(String str) {
        return (Text) getDocumentFactory().createText(str);
    }

    @Override // org.w3c.dom.Document
    public Comment createComment(String str) {
        return (Comment) getDocumentFactory().createComment(str);
    }

    @Override // org.w3c.dom.Document
    public CDATASection createCDATASection(String str) throws DOMException {
        return (CDATASection) getDocumentFactory().createCDATA(str);
    }

    @Override // org.w3c.dom.Document
    public ProcessingInstruction createProcessingInstruction(String str, String str2) throws DOMException {
        return (ProcessingInstruction) getDocumentFactory().createProcessingInstruction(str, str2);
    }

    @Override // org.w3c.dom.Document
    public Attr createAttribute(String str) throws DOMException {
        return (Attr) getDocumentFactory().createAttribute((AbstractC20395i) null, getDocumentFactory().createQName(str), "");
    }

    @Override // org.w3c.dom.Document
    public EntityReference createEntityReference(String str) throws DOMException {
        return (EntityReference) getDocumentFactory().createEntity(str, null);
    }

    @Override // org.w3c.dom.Document
    public Node importNode(Node node, boolean z) throws DOMException {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public Element createElementNS(String str, String str2) throws DOMException {
        return (Element) getDocumentFactory().createElement(getDocumentFactory().createQName(str2, str));
    }

    @Override // org.w3c.dom.Document
    public Attr createAttributeNS(String str, String str2) throws DOMException {
        return (Attr) getDocumentFactory().createAttribute((AbstractC20395i) null, getDocumentFactory().createQName(str2, str), (String) null);
    }

    @Override // org.w3c.dom.Document
    public Element getElementById(String str) {
        return C20388b.m6678q(elementByID(str));
    }

    @Override // org.dom4j.tree.DefaultDocument, org.dom4j.tree.AbstractNode
    protected DocumentFactory getDocumentFactory() {
        if (super.getDocumentFactory() == null) {
            return f62771n;
        }
        return super.getDocumentFactory();
    }

    @Override // org.w3c.dom.Document
    public String getInputEncoding() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public String getXmlEncoding() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public boolean getXmlStandalone() {
        C20388b.m6721a();
        return false;
    }

    @Override // org.w3c.dom.Document
    public void setXmlStandalone(boolean z) throws DOMException {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Document
    public String getXmlVersion() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public void setXmlVersion(String str) throws DOMException {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Document
    public boolean getStrictErrorChecking() {
        C20388b.m6721a();
        return false;
    }

    @Override // org.w3c.dom.Document
    public void setStrictErrorChecking(boolean z) {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Document
    public String getDocumentURI() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public void setDocumentURI(String str) {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Document
    public Node adoptNode(Node node) throws DOMException {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public DOMConfiguration getDomConfig() {
        C20388b.m6721a();
        return null;
    }

    @Override // org.w3c.dom.Document
    public void normalizeDocument() {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.Document
    public Node renameNode(Node node, String str, String str2) throws DOMException {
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
        C20388b.m6721a();
        return false;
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
