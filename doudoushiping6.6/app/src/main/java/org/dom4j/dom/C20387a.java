package org.dom4j.dom;

import org.w3c.dom.Attr;
import org.w3c.dom.DOMException;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;

/* renamed from: org.dom4j.dom.a */
/* loaded from: classes.dex */
public class C20387a implements NamedNodeMap {

    /* renamed from: a */
    private DOMElement f62774a;

    public C20387a(DOMElement dOMElement) {
        this.f62774a = dOMElement;
    }

    /* renamed from: a */
    public void m6722a() throws DOMException {
        C20388b.m6721a();
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node getNamedItem(String str) {
        return this.f62774a.getAttributeNode(str);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node setNamedItem(Node node) throws DOMException {
        if (node instanceof Attr) {
            return this.f62774a.setAttributeNode((Attr) node);
        }
        throw new DOMException((short) 9, "Node is not an Attr: " + node);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node removeNamedItem(String str) throws DOMException {
        Attr attributeNode = this.f62774a.getAttributeNode(str);
        if (attributeNode != null) {
            return this.f62774a.removeAttributeNode(attributeNode);
        }
        throw new DOMException((short) 8, "No attribute named " + str);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node item(int i) {
        return C20388b.m6677r(this.f62774a.attribute(i));
    }

    @Override // org.w3c.dom.NamedNodeMap
    public int getLength() {
        return this.f62774a.attributeCount();
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node getNamedItemNS(String str, String str2) {
        return this.f62774a.getAttributeNodeNS(str, str2);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node setNamedItemNS(Node node) throws DOMException {
        if (node instanceof Attr) {
            return this.f62774a.setAttributeNodeNS((Attr) node);
        }
        throw new DOMException((short) 9, "Node is not an Attr: " + node);
    }

    @Override // org.w3c.dom.NamedNodeMap
    public Node removeNamedItemNS(String str, String str2) throws DOMException {
        Attr attributeNodeNS = this.f62774a.getAttributeNodeNS(str, str2);
        return attributeNodeNS != null ? this.f62774a.removeAttributeNode(attributeNodeNS) : attributeNodeNS;
    }
}
