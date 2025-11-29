package org.jaxen.dom;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import org.jaxen.DefaultNavigator;
import org.jaxen.FunctionCallException;
import org.jaxen.JaxenConstants;
import org.jaxen.Navigator;
import org.jaxen.XPath;
import org.jaxen.saxpath.SAXPathException;
import org.w3c.dom.Attr;
import org.w3c.dom.Document;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.ProcessingInstruction;
import org.xml.sax.SAXException;

/* loaded from: classes14.dex */
public class DocumentNavigator extends DefaultNavigator {
    private static final DocumentNavigator SINGLETON = new DocumentNavigator();
    private static final long serialVersionUID = 8460943068889528115L;

    public static Navigator getInstance() {
        return SINGLETON;
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Iterator getChildAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) { // from class: org.jaxen.dom.DocumentNavigator.1
            private final /* synthetic */ DocumentNavigator this$0;

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getFirstNode(Node node) {
                return node.getFirstChild();
            }

            {
                this.this$0 = this;
            }

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getNextNode(Node node) {
                return node.getNextSibling();
            }
        };
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Iterator getParentAxisIterator(Object obj) {
        Node node = (Node) obj;
        if (node.getNodeType() == 2) {
            return new NodeIterator(this, node) { // from class: org.jaxen.dom.DocumentNavigator.2
                private final /* synthetic */ DocumentNavigator this$0;

                @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
                protected Node getNextNode(Node node2) {
                    return null;
                }

                @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
                protected Node getFirstNode(Node node2) {
                    return ((Attr) node2).getOwnerElement();
                }

                {
                    this.this$0 = this;
                }
            };
        }
        return new NodeIterator(this, node) { // from class: org.jaxen.dom.DocumentNavigator.3
            private final /* synthetic */ DocumentNavigator this$0;

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getNextNode(Node node2) {
                return null;
            }

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getFirstNode(Node node2) {
                return node2.getParentNode();
            }

            {
                this.this$0 = this;
            }
        };
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Object getParentNode(Object obj) {
        Node node = (Node) obj;
        if (node.getNodeType() == 2) {
            return ((Attr) node).getOwnerElement();
        }
        return node.getParentNode();
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Iterator getFollowingSiblingAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) { // from class: org.jaxen.dom.DocumentNavigator.4
            private final /* synthetic */ DocumentNavigator this$0;

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getFirstNode(Node node) {
                return getNextNode(node);
            }

            {
                this.this$0 = this;
            }

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getNextNode(Node node) {
                return node.getNextSibling();
            }
        };
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Iterator getPrecedingSiblingAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) { // from class: org.jaxen.dom.DocumentNavigator.5
            private final /* synthetic */ DocumentNavigator this$0;

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getFirstNode(Node node) {
                return getNextNode(node);
            }

            {
                this.this$0 = this;
            }

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getNextNode(Node node) {
                return node.getPreviousSibling();
            }
        };
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Iterator getFollowingAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) { // from class: org.jaxen.dom.DocumentNavigator.6
            private final /* synthetic */ DocumentNavigator this$0;

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getFirstNode(Node node) {
                if (node == null) {
                    return null;
                }
                Node nextSibling = node.getNextSibling();
                return nextSibling == null ? getFirstNode(node.getParentNode()) : nextSibling;
            }

            {
                this.this$0 = this;
            }

            @Override // org.jaxen.dom.DocumentNavigator.NodeIterator
            protected Node getNextNode(Node node) {
                if (node == null) {
                    return null;
                }
                Node firstChild = node.getFirstChild();
                if (firstChild == null) {
                    firstChild = node.getNextSibling();
                }
                return firstChild == null ? getFirstNode(node.getParentNode()) : firstChild;
            }
        };
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Iterator getAttributeAxisIterator(Object obj) {
        if (isElement(obj)) {
            return new AttributeIterator((Node) obj);
        }
        return JaxenConstants.EMPTY_ITERATOR;
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Iterator getNamespaceAxisIterator(Object obj) {
        if (!isElement(obj)) {
            return JaxenConstants.EMPTY_ITERATOR;
        }
        HashMap hashMap = new HashMap();
        Node node = (Node) obj;
        for (Node node2 = node; node2 != null; node2 = node2.getParentNode()) {
            String namespaceURI = node2.getNamespaceURI();
            if (namespaceURI != null && !"".equals(namespaceURI)) {
                String prefix = node2.getPrefix();
                if (!hashMap.containsKey(prefix)) {
                    hashMap.put(prefix, new NamespaceNode(node, prefix, namespaceURI));
                }
            }
            if (node2.hasAttributes()) {
                NamedNodeMap attributes = node2.getAttributes();
                int length = attributes.getLength();
                for (int i = 0; i < length; i++) {
                    Attr attr = (Attr) attributes.item(i);
                    String namespaceURI2 = attr.getNamespaceURI();
                    if (!"http://www.w3.org/2000/xmlns/".equals(namespaceURI2) && namespaceURI2 != null) {
                        String prefix2 = attr.getPrefix();
                        NamespaceNode namespaceNode = new NamespaceNode(node, prefix2, namespaceURI2);
                        if (!hashMap.containsKey(prefix2)) {
                            hashMap.put(prefix2, namespaceNode);
                        }
                    }
                }
                for (int i2 = 0; i2 < length; i2++) {
                    Attr attr2 = (Attr) attributes.item(i2);
                    if ("http://www.w3.org/2000/xmlns/".equals(attr2.getNamespaceURI())) {
                        NamespaceNode namespaceNode2 = new NamespaceNode(node, attr2);
                        String nodeName = namespaceNode2.getNodeName();
                        if (!hashMap.containsKey(nodeName)) {
                            hashMap.put(nodeName, namespaceNode2);
                        }
                    }
                }
            }
        }
        hashMap.put("xml", new NamespaceNode(node, "xml", "http://www.w3.org/XML/1998/namespace"));
        NamespaceNode namespaceNode3 = (NamespaceNode) hashMap.get("");
        if (namespaceNode3 != null && namespaceNode3.getNodeValue().length() == 0) {
            hashMap.remove("");
        }
        return hashMap.values().iterator();
    }

    @Override // org.jaxen.Navigator
    public XPath parseXPath(String str) throws SAXPathException {
        return new DOMXPath(str);
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Object getDocumentNode(Object obj) {
        return isDocument(obj) ? obj : ((Node) obj).getOwnerDocument();
    }

    @Override // org.jaxen.Navigator
    public String getElementNamespaceUri(Object obj) {
        try {
            Node node = (Node) obj;
            if (node.getNodeType() == 1) {
                return node.getNamespaceURI();
            }
            return null;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // org.jaxen.Navigator
    public String getElementName(Object obj) {
        if (!isElement(obj)) {
            return null;
        }
        Node node = (Node) obj;
        String localName = node.getLocalName();
        return localName == null ? node.getNodeName() : localName;
    }

    @Override // org.jaxen.Navigator
    public String getElementQName(Object obj) {
        try {
            Node node = (Node) obj;
            if (node.getNodeType() == 1) {
                return node.getNodeName();
            }
            return null;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // org.jaxen.Navigator
    public String getAttributeNamespaceUri(Object obj) {
        try {
            Node node = (Node) obj;
            if (node.getNodeType() == 2) {
                return node.getNamespaceURI();
            }
            return null;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // org.jaxen.Navigator
    public String getAttributeName(Object obj) {
        if (!isAttribute(obj)) {
            return null;
        }
        Node node = (Node) obj;
        String localName = node.getLocalName();
        return localName == null ? node.getNodeName() : localName;
    }

    @Override // org.jaxen.Navigator
    public String getAttributeQName(Object obj) {
        try {
            Node node = (Node) obj;
            if (node.getNodeType() == 2) {
                return node.getNodeName();
            }
            return null;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    @Override // org.jaxen.Navigator
    public boolean isDocument(Object obj) {
        return (obj instanceof Node) && ((Node) obj).getNodeType() == 9;
    }

    @Override // org.jaxen.Navigator
    public boolean isNamespace(Object obj) {
        return obj instanceof NamespaceNode;
    }

    @Override // org.jaxen.Navigator
    public boolean isElement(Object obj) {
        return (obj instanceof Node) && ((Node) obj).getNodeType() == 1;
    }

    @Override // org.jaxen.Navigator
    public boolean isAttribute(Object obj) {
        if (obj instanceof Node) {
            Node node = (Node) obj;
            if (node.getNodeType() == 2 && !"http://www.w3.org/2000/xmlns/".equals(node.getNamespaceURI())) {
                return true;
            }
        }
        return false;
    }

    @Override // org.jaxen.Navigator
    public boolean isComment(Object obj) {
        return (obj instanceof Node) && ((Node) obj).getNodeType() == 8;
    }

    @Override // org.jaxen.Navigator
    public boolean isText(Object obj) {
        if (!(obj instanceof Node)) {
            return false;
        }
        short nodeType = ((Node) obj).getNodeType();
        return nodeType == 3 || nodeType == 4;
    }

    @Override // org.jaxen.Navigator
    public boolean isProcessingInstruction(Object obj) {
        return (obj instanceof Node) && ((Node) obj).getNodeType() == 7;
    }

    @Override // org.jaxen.Navigator
    public String getElementStringValue(Object obj) {
        if (isElement(obj)) {
            return getStringValue((Node) obj, new StringBuffer()).toString();
        }
        return null;
    }

    private StringBuffer getStringValue(Node node, StringBuffer stringBuffer) {
        if (isText(node)) {
            stringBuffer.append(node.getNodeValue());
        } else {
            NodeList childNodes = node.getChildNodes();
            int length = childNodes.getLength();
            for (int i = 0; i < length; i++) {
                getStringValue(childNodes.item(i), stringBuffer);
            }
        }
        return stringBuffer;
    }

    @Override // org.jaxen.Navigator
    public String getAttributeStringValue(Object obj) {
        if (isAttribute(obj)) {
            return ((Node) obj).getNodeValue();
        }
        return null;
    }

    @Override // org.jaxen.Navigator
    public String getTextStringValue(Object obj) {
        if (isText(obj)) {
            return ((Node) obj).getNodeValue();
        }
        return null;
    }

    @Override // org.jaxen.Navigator
    public String getCommentStringValue(Object obj) {
        if (isComment(obj)) {
            return ((Node) obj).getNodeValue();
        }
        return null;
    }

    @Override // org.jaxen.Navigator
    public String getNamespaceStringValue(Object obj) {
        if (isNamespace(obj)) {
            return ((NamespaceNode) obj).getNodeValue();
        }
        return null;
    }

    @Override // org.jaxen.Navigator
    public String getNamespacePrefix(Object obj) {
        if (isNamespace(obj)) {
            return ((NamespaceNode) obj).getLocalName();
        }
        return null;
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public String translateNamespacePrefixToUri(String str, Object obj) {
        Iterator namespaceAxisIterator = getNamespaceAxisIterator(obj);
        while (namespaceAxisIterator.hasNext()) {
            NamespaceNode namespaceNode = (NamespaceNode) namespaceAxisIterator.next();
            if (str.equals(namespaceNode.getNodeName())) {
                return namespaceNode.getNodeValue();
            }
        }
        return null;
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Object getDocument(String str) throws FunctionCallException {
        try {
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            return newInstance.newDocumentBuilder().parse(str);
        } catch (IOException e) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("I/O error in document() function: ");
            stringBuffer.append(e.getMessage());
            throw new FunctionCallException(stringBuffer.toString(), e);
        } catch (ParserConfigurationException e2) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append("JAXP setup error in document() function: ");
            stringBuffer2.append(e2.getMessage());
            throw new FunctionCallException(stringBuffer2.toString(), e2);
        } catch (SAXException e3) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append("XML error in document() function: ");
            stringBuffer3.append(e3.getMessage());
            throw new FunctionCallException(stringBuffer3.toString(), e3);
        }
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public String getProcessingInstructionTarget(Object obj) {
        if (isProcessingInstruction(obj)) {
            return ((ProcessingInstruction) obj).getTarget();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj);
        stringBuffer.append(" is not a processing instruction");
        throw new ClassCastException(stringBuffer.toString());
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public String getProcessingInstructionData(Object obj) {
        if (isProcessingInstruction(obj)) {
            return ((ProcessingInstruction) obj).getData();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj);
        stringBuffer.append(" is not a processing instruction");
        throw new ClassCastException(stringBuffer.toString());
    }

    /* loaded from: classes14.dex */
    abstract class NodeIterator implements Iterator {
        private Node node;

        protected abstract Node getFirstNode(Node node);

        protected abstract Node getNextNode(Node node);

        public NodeIterator(Node node) {
            this.node = getFirstNode(node);
            while (!isXPathNode(this.node)) {
                this.node = getNextNode(this.node);
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.node != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            Node node = this.node;
            if (node != null) {
                this.node = getNextNode(node);
                while (!isXPathNode(this.node)) {
                    this.node = getNextNode(this.node);
                }
                return node;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private boolean isXPathNode(Node node) {
            if (node == null) {
                return true;
            }
            short nodeType = node.getNodeType();
            if (nodeType == 5 || nodeType == 6) {
                return false;
            }
            switch (nodeType) {
                case 10:
                case 11:
                case 12:
                    return false;
                default:
                    return true;
            }
        }
    }

    /* loaded from: classes14.dex */
    private static class AttributeIterator implements Iterator {
        private int lastAttribute;
        private NamedNodeMap map;
        private int pos = 0;

        AttributeIterator(Node node) {
            this.lastAttribute = -1;
            this.map = node.getAttributes();
            for (int length = this.map.getLength() - 1; length >= 0; length--) {
                if (!"http://www.w3.org/2000/xmlns/".equals(this.map.item(length).getNamespaceURI())) {
                    this.lastAttribute = length;
                    return;
                }
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.pos <= this.lastAttribute;
        }

        @Override // java.util.Iterator
        public Object next() {
            NamedNodeMap namedNodeMap = this.map;
            int i = this.pos;
            this.pos = i + 1;
            Node item = namedNodeMap.item(i);
            if (item != null) {
                return "http://www.w3.org/2000/xmlns/".equals(item.getNamespaceURI()) ? next() : item;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    @Override // org.jaxen.DefaultNavigator, org.jaxen.Navigator
    public Object getElementById(Object obj, String str) {
        Document document = (Document) getDocumentNode(obj);
        if (document != null) {
            return document.getElementById(str);
        }
        return null;
    }
}
