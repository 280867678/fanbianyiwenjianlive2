package org.jaxen.xom;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import nu.xom.Attribute;
import nu.xom.Builder;
import nu.xom.Comment;
import nu.xom.Document;
import nu.xom.Element;
import nu.xom.Node;
import nu.xom.NodeFactory;
import nu.xom.ParentNode;
import nu.xom.ProcessingInstruction;
import nu.xom.Text;
import org.jaxen.BaseXPath;
import org.jaxen.DefaultNavigator;
import org.jaxen.FunctionCallException;
import org.jaxen.JaxenConstants;
import org.jaxen.UnsupportedAxisException;
import org.jaxen.XPath;
import org.jaxen.saxpath.SAXPathException;
import org.jaxen.util.SingleObjectIterator;

public class DocumentNavigator extends DefaultNavigator {
    private static final long serialVersionUID = 3159311338575942877L;

    private static abstract class IndexIterator implements Iterator {
        private int end = -1;
        private Object o = null;
        private int pos = 0;

        public abstract Object get(Object obj, int i);

        public IndexIterator(Object obj, int i, int i2) {
            this.o = obj;
            this.pos = i;
            this.end = i2;
        }

        public boolean hasNext() {
            return this.pos < this.end;
        }

        public Object next() {
            Object obj = this.o;
            int i = this.pos;
            this.pos = i + 1;
            return get(obj, i);
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    private static class XPathNamespace {
        private Element element;
        private String prefix;
        private String uri;

        public XPathNamespace(Element element, String str, String str2) {
            this.element = element;
            this.uri = str;
            this.prefix = str2;
        }

        public Element getElement() {
            return this.element;
        }

        public String getNamespaceURI() {
            return this.uri;
        }

        public String getNamespacePrefix() {
            return this.prefix;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[xmlns:");
            stringBuffer.append(this.prefix);
            stringBuffer.append("=\"");
            stringBuffer.append(this.uri);
            stringBuffer.append("\", element=");
            stringBuffer.append(this.element.getLocalName());
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }

    public boolean isAttribute(Object obj) {
        return obj instanceof Attribute;
    }

    public boolean isComment(Object obj) {
        return obj instanceof Comment;
    }

    public boolean isDocument(Object obj) {
        return obj instanceof Document;
    }

    public boolean isElement(Object obj) {
        return obj instanceof Element;
    }

    public boolean isNamespace(Object obj) {
        return obj instanceof XPathNamespace;
    }

    public boolean isProcessingInstruction(Object obj) {
        return obj instanceof ProcessingInstruction;
    }

    public boolean isText(Object obj) {
        return obj instanceof Text;
    }

    public String getAttributeName(Object obj) {
        return isAttribute(obj) ? ((Attribute) obj).getLocalName() : null;
    }

    public String getAttributeNamespaceUri(Object obj) {
        return isAttribute(obj) ? ((Attribute) obj).getNamespaceURI() : null;
    }

    public String getAttributeQName(Object obj) {
        return isAttribute(obj) ? ((Attribute) obj).getQualifiedName() : null;
    }

    public String getAttributeStringValue(Object obj) {
        return isAttribute(obj) ? ((Attribute) obj).getValue() : null;
    }

    public String getCommentStringValue(Object obj) {
        return isComment(obj) ? ((Comment) obj).getValue() : null;
    }

    public String getElementName(Object obj) {
        return isElement(obj) ? ((Element) obj).getLocalName() : null;
    }

    public String getElementNamespaceUri(Object obj) {
        return isElement(obj) ? ((Element) obj).getNamespaceURI() : null;
    }

    public String getElementQName(Object obj) {
        return isElement(obj) ? ((Element) obj).getQualifiedName() : null;
    }

    public String getElementStringValue(Object obj) {
        return obj instanceof Node ? ((Node) obj).getValue() : null;
    }

    public String getNamespacePrefix(Object obj) {
        if (isElement(obj)) {
            return ((Element) obj).getNamespacePrefix();
        }
        if (isAttribute(obj)) {
            return ((Attribute) obj).getNamespacePrefix();
        }
        return obj instanceof XPathNamespace ? ((XPathNamespace) obj).getNamespacePrefix() : null;
    }

    public String getNamespaceStringValue(Object obj) {
        if (isElement(obj)) {
            return ((Element) obj).getNamespaceURI();
        }
        if (isAttribute(obj)) {
            return ((Attribute) obj).getNamespaceURI();
        }
        return obj instanceof XPathNamespace ? ((XPathNamespace) obj).getNamespaceURI() : null;
    }

    public String getTextStringValue(Object obj) {
        return obj instanceof Text ? ((Text) obj).getValue() : null;
    }

    public Object getDocument(String str) throws FunctionCallException {
        try {
            return new Builder(new NodeFactory()).build(str);
        } catch (String str2) {
            throw new FunctionCallException(str2);
        }
    }

    public Object getDocumentNode(Object obj) {
        obj = obj instanceof ParentNode ? (ParentNode) obj : obj instanceof Node ? ((Node) obj).getParent() : null;
        return obj.getDocument();
    }

    public Iterator getAttributeAxisIterator(Object obj) {
        if (isElement(obj)) {
            return new IndexIterator(this, obj, 0, ((Element) obj).getAttributeCount()) {
                private final /* synthetic */ DocumentNavigator this$0;

                public Object get(Object obj, int i) {
                    return ((Element) obj).getAttribute(i);
                }
            };
        }
        return JaxenConstants.EMPTY_ITERATOR;
    }

    public Iterator getChildAxisIterator(Object obj) {
        if (!isElement(obj)) {
            if (!(obj instanceof Document)) {
                return JaxenConstants.EMPTY_ITERATOR;
            }
        }
        return new IndexIterator(this, obj, 0, ((ParentNode) obj).getChildCount()) {
            private final /* synthetic */ DocumentNavigator this$0;

            public Object get(Object obj, int i) {
                return ((ParentNode) obj).getChild(i);
            }
        };
    }

    public Iterator getParentAxisIterator(Object obj) {
        obj = obj instanceof Node ? ((Node) obj).getParent() : isNamespace(obj) ? ((XPathNamespace) obj).getElement() : null;
        if (obj != null) {
            return new SingleObjectIterator(obj);
        }
        return null;
    }

    public Object getParentNode(Object obj) {
        return obj instanceof Node ? ((Node) obj).getParent() : null;
    }

    public Iterator getPrecedingAxisIterator(Object obj) throws UnsupportedAxisException {
        return super.getPrecedingAxisIterator(obj);
    }

    public Iterator getPrecedingSiblingAxisIterator(Object obj) throws UnsupportedAxisException {
        return super.getPrecedingSiblingAxisIterator(obj);
    }

    public String getProcessingInstructionData(Object obj) {
        return obj instanceof ProcessingInstruction ? ((ProcessingInstruction) obj).getValue() : null;
    }

    public String getProcessingInstructionTarget(Object obj) {
        return obj instanceof ProcessingInstruction ? ((ProcessingInstruction) obj).getTarget() : null;
    }

    public String translateNamespacePrefixToUri(String str, Object obj) {
        if (obj instanceof Element) {
            obj = (Element) obj;
        } else {
            if (!(obj instanceof ParentNode)) {
                if (obj instanceof Node) {
                    obj = (Element) ((Node) obj).getParent();
                } else if (obj instanceof XPathNamespace) {
                    obj = ((XPathNamespace) obj).getElement();
                }
            }
            obj = null;
        }
        if (obj != null) {
            return obj.getNamespaceURI(str);
        }
        return null;
    }

    public XPath parseXPath(String str) throws SAXPathException {
        return new BaseXPath(str, this);
    }

    private boolean addNamespaceForElement(Element element, String str, String str2, Map map) {
        if (str == null || str.length() <= 0 || map.containsKey(str2)) {
            return null;
        }
        map.put(str2, new XPathNamespace(element, str, str2));
        return true;
    }

    public Iterator getNamespaceAxisIterator(Object obj) {
        if (!isElement(obj)) {
            return JaxenConstants.EMPTY_ITERATOR;
        }
        Map hashMap = new HashMap();
        obj = (Element) obj;
        Element element = obj;
        while (obj instanceof Element) {
            element = (Element) obj;
            addNamespaceForElement(element, element.getNamespaceURI(), element.getNamespacePrefix(), hashMap);
            obj = element.getNamespaceDeclarationCount();
            for (int i = 0; i < obj; i++) {
                String namespacePrefix = element.getNamespacePrefix(i);
                addNamespaceForElement(element, element.getNamespaceURI(namespacePrefix), namespacePrefix, hashMap);
            }
            obj = element.getParent();
        }
        addNamespaceForElement(element, "http://www.w3.org/XML/1998/namespace", "xml", hashMap);
        return hashMap.values().iterator();
    }
}
