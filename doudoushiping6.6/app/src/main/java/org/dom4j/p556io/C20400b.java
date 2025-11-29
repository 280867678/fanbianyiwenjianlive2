package org.dom4j.p556io;

import java.util.ArrayList;
import javax.xml.XMLConstants;
import org.dom4j.AbstractC20368b;
import org.dom4j.AbstractC20392f;
import org.dom4j.AbstractC20395i;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.tree.C20460g;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* renamed from: org.dom4j.io.b */
/* loaded from: classes.dex */
public class C20400b {

    /* renamed from: a */
    private DocumentFactory f62832a;

    /* renamed from: b */
    private C20460g f62833b;

    public C20400b() {
        this.f62832a = DocumentFactory.getInstance();
        this.f62833b = new C20460g(this.f62832a);
    }

    public C20400b(DocumentFactory documentFactory) {
        this.f62832a = documentFactory;
        this.f62833b = new C20460g(documentFactory);
    }

    /* renamed from: a */
    public DocumentFactory m6502a() {
        return this.f62832a;
    }

    /* renamed from: a */
    public void m6499a(DocumentFactory documentFactory) {
        this.f62832a = documentFactory;
        this.f62833b.m6091a(this.f62832a);
    }

    /* renamed from: a */
    public AbstractC20392f m6498a(Document document) {
        if (document instanceof AbstractC20392f) {
            return (AbstractC20392f) document;
        }
        AbstractC20392f b = m6496b();
        m6494c();
        NodeList childNodes = document.getChildNodes();
        int length = childNodes.getLength();
        for (int i = 0; i < length; i++) {
            m6497a(childNodes.item(i), b);
        }
        return b;
    }

    /* renamed from: a */
    protected void m6497a(Node node, AbstractC20368b bVar) {
        AbstractC20392f fVar;
        boolean z = bVar instanceof AbstractC20395i;
        AbstractC20395i iVar = null;
        if (z) {
            fVar = null;
            iVar = (AbstractC20395i) bVar;
        } else {
            fVar = (AbstractC20392f) bVar;
        }
        switch (node.getNodeType()) {
            case 1:
                m6495b(node, bVar);
                return;
            case 2:
            case 9:
            default:
                System.out.println("WARNING: Unknown DOM node type: " + ((int) node.getNodeType()));
                return;
            case 3:
                iVar.addText(node.getNodeValue());
                return;
            case 4:
                iVar.addCDATA(node.getNodeValue());
                return;
            case 5:
                Node firstChild = node.getFirstChild();
                if (firstChild != null) {
                    iVar.addEntity(node.getNodeName(), firstChild.getNodeValue());
                    return;
                } else {
                    iVar.addEntity(node.getNodeName(), "");
                    return;
                }
            case 6:
                iVar.addEntity(node.getNodeName(), node.getNodeValue());
                return;
            case 7:
                if (z) {
                    ((AbstractC20395i) bVar).addProcessingInstruction(node.getNodeName(), node.getNodeValue());
                    return;
                } else {
                    ((AbstractC20392f) bVar).addProcessingInstruction(node.getNodeName(), node.getNodeValue());
                    return;
                }
            case 8:
                if (z) {
                    ((AbstractC20395i) bVar).addComment(node.getNodeValue());
                    return;
                } else {
                    ((AbstractC20392f) bVar).addComment(node.getNodeValue());
                    return;
                }
            case 10:
                DocumentType documentType = (DocumentType) node;
                fVar.addDocType(documentType.getName(), documentType.getPublicId(), documentType.getSystemId());
                return;
        }
    }

    /* renamed from: b */
    protected void m6495b(Node node, AbstractC20368b bVar) {
        Node namedItem;
        int b = this.f62833b.m6089b();
        String namespaceURI = node.getNamespaceURI();
        node.getPrefix();
        NamedNodeMap attributes = node.getAttributes();
        if (!(attributes == null || namespaceURI != null || (namedItem = attributes.getNamedItem(XMLConstants.XMLNS_ATTRIBUTE)) == null)) {
            namespaceURI = namedItem.getNodeValue();
        }
        AbstractC20395i addElement = bVar.addElement(this.f62833b.m6094a(namespaceURI, node.getLocalName(), node.getNodeName()));
        if (attributes != null) {
            int length = attributes.getLength();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                Node item = attributes.item(i);
                String nodeName = item.getNodeName();
                if (nodeName.startsWith(XMLConstants.XMLNS_ATTRIBUTE)) {
                    addElement.add(this.f62833b.m6086b(m6501a(nodeName), item.getNodeValue()));
                } else {
                    arrayList.add(item);
                }
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                Node node2 = (Node) arrayList.get(i2);
                addElement.addAttribute(this.f62833b.m6094a(node2.getNamespaceURI(), node2.getLocalName(), node2.getNodeName()), node2.getNodeValue());
            }
        }
        NodeList childNodes = node.getChildNodes();
        int length2 = childNodes.getLength();
        for (int i3 = 0; i3 < length2; i3++) {
            m6497a(childNodes.item(i3), addElement);
        }
        while (this.f62833b.m6089b() > b) {
            this.f62833b.m6098a();
        }
    }

    /* renamed from: a */
    protected Namespace m6500a(String str, String str2) {
        return m6502a().createNamespace(str, str2);
    }

    /* renamed from: b */
    protected AbstractC20392f m6496b() {
        return m6502a().createDocument();
    }

    /* renamed from: c */
    protected void m6494c() {
        this.f62833b.m6083c();
        if (!this.f62833b.m6084b(Namespace.XML_NAMESPACE)) {
            this.f62833b.m6090a(Namespace.XML_NAMESPACE);
        }
    }

    /* renamed from: a */
    private String m6501a(String str) {
        int indexOf = str.indexOf(58, 5);
        return indexOf != -1 ? str.substring(indexOf + 1) : "";
    }
}
