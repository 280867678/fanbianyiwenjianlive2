package org.seamless.xml;

import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Collection;
import javax.xml.namespace.QName;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import org.seamless.xml.AbstractC21513c;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* renamed from: org.seamless.xml.c */
/* loaded from: classes.dex */
public abstract class AbstractC21513c<CHILD extends AbstractC21513c, PARENT extends AbstractC21513c> {
    private Element element;
    private final XPath xpath;
    public final AbstractC21513c<CHILD, PARENT>.AbstractC21515b<PARENT> PARENT_BUILDER = createParentBuilder(this);
    public final AbstractC21513c<CHILD, PARENT>.AbstractC21514a<CHILD> CHILD_BUILDER = createChildBuilder(this);

    protected abstract AbstractC21513c<CHILD, PARENT>.AbstractC21514a<CHILD> createChildBuilder(AbstractC21513c cVar);

    protected abstract AbstractC21513c<CHILD, PARENT>.AbstractC21515b<PARENT> createParentBuilder(AbstractC21513c cVar);

    protected String prefix(String str) {
        return str;
    }

    public AbstractC21513c(XPath xPath, Element element) {
        this.xpath = xPath;
        this.element = element;
    }

    public Element getW3CElement() {
        return this.element;
    }

    public String getElementName() {
        return getW3CElement().getNodeName();
    }

    public String getContent() {
        return getW3CElement().getTextContent();
    }

    public AbstractC21513c<CHILD, PARENT> setContent(String str) {
        getW3CElement().setTextContent(str);
        return this;
    }

    public String getAttribute(String str) {
        String attribute = getW3CElement().getAttribute(str);
        if (attribute.length() > 0) {
            return attribute;
        }
        return null;
    }

    public AbstractC21513c setAttribute(String str, String str2) {
        getW3CElement().setAttribute(str, str2);
        return this;
    }

    public PARENT getParent() {
        return (PARENT) this.PARENT_BUILDER.build((Element) getW3CElement().getParentNode());
    }

    public CHILD[] getChildren() {
        NodeList childNodes = getW3CElement().getChildNodes();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node item = childNodes.item(i);
            if (item.getNodeType() == 1) {
                arrayList.add(this.CHILD_BUILDER.build((Element) item));
            }
        }
        return (CHILD[]) ((AbstractC21513c[]) arrayList.toArray(this.CHILD_BUILDER.newChildrenArray(arrayList.size())));
    }

    public CHILD[] getChildren(String str) {
        Collection<CHILD> xPathChildElements = getXPathChildElements(this.CHILD_BUILDER, prefix(str));
        return (CHILD[]) ((AbstractC21513c[]) xPathChildElements.toArray(this.CHILD_BUILDER.newChildrenArray(xPathChildElements.size())));
    }

    public CHILD getRequiredChild(String str) throws ParserException {
        CHILD[] children = getChildren(str);
        if (children.length == 1) {
            return children[0];
        }
        throw new ParserException("Required single child element of '" + getElementName() + "' not found: " + str);
    }

    public CHILD[] findChildren(String str) {
        AbstractC21513c<CHILD, PARENT>.AbstractC21514a<CHILD> aVar = this.CHILD_BUILDER;
        Collection<CHILD> xPathChildElements = getXPathChildElements(aVar, "descendant::" + prefix(str));
        return (CHILD[]) ((AbstractC21513c[]) xPathChildElements.toArray(this.CHILD_BUILDER.newChildrenArray(xPathChildElements.size())));
    }

    public CHILD findChildWithIdentifier(String str) {
        AbstractC21513c<CHILD, PARENT>.AbstractC21514a<CHILD> aVar = this.CHILD_BUILDER;
        Collection<CHILD> xPathChildElements = getXPathChildElements(aVar, "descendant::" + prefix("*") + "[@id=\"" + str + "\"]");
        if (xPathChildElements.size() == 1) {
            return xPathChildElements.iterator().next();
        }
        return null;
    }

    public CHILD getFirstChild(String str) {
        AbstractC21513c<CHILD, PARENT>.AbstractC21514a<CHILD> aVar = this.CHILD_BUILDER;
        return getXPathChildElement(aVar, prefix(str) + "[1]");
    }

    public CHILD createChild(String str) {
        return createChild(str, null);
    }

    public CHILD createChild(String str, String str2) {
        CHILD child = (CHILD) this.CHILD_BUILDER.build(str2 == null ? getW3CElement().getOwnerDocument().createElement(str) : getW3CElement().getOwnerDocument().createElementNS(str2, str));
        getW3CElement().appendChild(child.getW3CElement());
        return child;
    }

    public CHILD appendChild(CHILD child, boolean z) {
        CHILD adoptOrImport = adoptOrImport(getW3CElement().getOwnerDocument(), child, z);
        getW3CElement().appendChild(adoptOrImport.getW3CElement());
        return adoptOrImport;
    }

    public CHILD replaceChild(CHILD child, CHILD child2, boolean z) {
        CHILD adoptOrImport = adoptOrImport(getW3CElement().getOwnerDocument(), child2, z);
        getW3CElement().replaceChild(adoptOrImport.getW3CElement(), child.getW3CElement());
        return adoptOrImport;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void replaceEqualChild(AbstractC21513c cVar, String str) {
        CHILD findChildWithIdentifier = findChildWithIdentifier(str);
        findChildWithIdentifier.getParent().replaceChild(findChildWithIdentifier, cVar.findChildWithIdentifier(str), true);
    }

    public void removeChild(CHILD child) {
        getW3CElement().removeChild(child.getW3CElement());
    }

    public void removeChildren() {
        NodeList childNodes = getW3CElement().getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            getW3CElement().removeChild(childNodes.item(i));
        }
    }

    protected CHILD adoptOrImport(Document document, CHILD child, boolean z) {
        if (document == null) {
            return child;
        }
        if (z) {
            return (CHILD) this.CHILD_BUILDER.build((Element) document.importNode(child.getW3CElement(), true));
        }
        return (CHILD) this.CHILD_BUILDER.build((Element) document.adoptNode(child.getW3CElement()));
    }

    public String toSimpleXMLString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<");
        sb.append(getElementName());
        NamedNodeMap attributes = getW3CElement().getAttributes();
        for (int i = 0; i < attributes.getLength(); i++) {
            Node item = attributes.item(i);
            sb.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            sb.append(item.getNodeName());
            sb.append("=\"");
            sb.append(item.getTextContent());
            sb.append("\"");
        }
        if (getContent().length() > 0) {
            sb.append(">");
            sb.append(getContent());
            sb.append("</");
            sb.append(getElementName());
            sb.append(">");
        } else {
            sb.append("/>");
        }
        return sb.toString();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append(getClass().getSimpleName());
        sb.append(") ");
        sb.append(getW3CElement() == null ? "UNBOUND" : getElementName());
        return sb.toString();
    }

    public XPath getXpath() {
        return this.xpath;
    }

    public Collection<PARENT> getXPathParentElements(AbstractC21513c<CHILD, PARENT>.AbstractC21515b<CHILD> bVar, String str) {
        return getXPathElements(bVar, str);
    }

    public Collection<CHILD> getXPathChildElements(AbstractC21513c<CHILD, PARENT>.AbstractC21515b<CHILD> bVar, String str) {
        return getXPathElements(bVar, str);
    }

    public PARENT getXPathParentElement(AbstractC21513c<CHILD, PARENT>.AbstractC21515b<PARENT> bVar, String str) {
        Node node = (Node) getXPathResult(getW3CElement(), str, XPathConstants.NODE);
        if (node == null || node.getNodeType() != 1) {
            return null;
        }
        return (PARENT) bVar.build((Element) node);
    }

    public CHILD getXPathChildElement(AbstractC21513c<CHILD, PARENT>.AbstractC21515b<CHILD> bVar, String str) {
        Node node = (Node) getXPathResult(getW3CElement(), str, XPathConstants.NODE);
        if (node == null || node.getNodeType() != 1) {
            return null;
        }
        return (CHILD) bVar.build((Element) node);
    }

    public Collection getXPathElements(AbstractC21515b bVar, String str) {
        ArrayList arrayList = new ArrayList();
        NodeList nodeList = (NodeList) getXPathResult(getW3CElement(), str, XPathConstants.NODESET);
        for (int i = 0; i < nodeList.getLength(); i++) {
            arrayList.add(bVar.build((Element) nodeList.item(i)));
        }
        return arrayList;
    }

    public String getXPathString(XPath xPath, String str) {
        return getXPathResult(getW3CElement(), str, null).toString();
    }

    public Object getXPathResult(String str, QName qName) {
        return getXPathResult(getW3CElement(), str, qName);
    }

    public Object getXPathResult(Node node, String str, QName qName) {
        try {
            if (qName == null) {
                return this.xpath.evaluate(str, node);
            }
            return this.xpath.evaluate(str, node, qName);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: org.seamless.xml.c$b */
    /* loaded from: classes.dex */
    public abstract class AbstractC21515b<T extends AbstractC21513c> {
        public AbstractC21513c element;

        public abstract T build(Element element);

        /* JADX INFO: Access modifiers changed from: protected */
        public AbstractC21515b(AbstractC21513c cVar) {
            this.element = cVar;
        }

        public T firstChildOrNull(String str) {
            AbstractC21513c firstChild = this.element.getFirstChild(str);
            if (firstChild != null) {
                return build(firstChild.getW3CElement());
            }
            return null;
        }
    }

    /* renamed from: org.seamless.xml.c$a */
    /* loaded from: classes.dex */
    public abstract class AbstractC21514a<T extends AbstractC21513c> extends AbstractC21513c<CHILD, PARENT>.AbstractC21515b<T> {
        public abstract T[] newChildrenArray(int i);

        /* JADX INFO: Access modifiers changed from: protected */
        public AbstractC21514a(AbstractC21513c cVar) {
            super(cVar);
        }

        public T[] getChildElements() {
            return buildArray(this.element.getChildren());
        }

        public T[] getChildElements(String str) {
            return buildArray(this.element.getChildren(str));
        }

        protected T[] buildArray(AbstractC21513c[] cVarArr) {
            T[] newChildrenArray = newChildrenArray(cVarArr.length);
            for (int i = 0; i < newChildrenArray.length; i++) {
                newChildrenArray[i] = build(cVarArr[i].getW3CElement());
            }
            return newChildrenArray;
        }
    }
}
