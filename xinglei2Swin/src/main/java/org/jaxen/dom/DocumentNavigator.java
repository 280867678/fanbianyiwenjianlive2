package org.jaxen.dom;

import java.util.HashMap;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.xml.parsers.DocumentBuilderFactory;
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
import org.w3c.dom.ProcessingInstruction;

public class DocumentNavigator extends DefaultNavigator {
    private static final DocumentNavigator SINGLETON = new DocumentNavigator();
    private static final long serialVersionUID = 8460943068889528115L;

    abstract class NodeIterator implements Iterator {
        private Node node;

        protected abstract Node getFirstNode(Node node);

        protected abstract Node getNextNode(Node node);

        public NodeIterator(Node node) {
            this.node = getFirstNode(node);
            while (isXPathNode(this.node) == null) {
                this.node = getNextNode(this.node);
            }
        }

        public boolean hasNext() {
            return this.node != null;
        }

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

        public void remove() {
            throw new UnsupportedOperationException();
        }

        private boolean isXPathNode(Node node) {
            if (node == null) {
                return true;
            }
            node = node.getNodeType();
            if (!(node == 5 || node == 6)) {
                switch (node) {
                    case 10:
                    case 11:
                    case 12:
                        break;
                    default:
                        return true;
                }
            }
            return null;
        }
    }

    private static class AttributeIterator implements Iterator {
        private int lastAttribute = -1;
        private NamedNodeMap map;
        private int pos;

        AttributeIterator(Node node) {
            this.map = node.getAttributes();
            this.pos = null;
            node = this.map.getLength() - 1;
            while (node >= null) {
                if ("http://www.w3.org/2000/xmlns/".equals(this.map.item(node).getNamespaceURI())) {
                    node--;
                } else {
                    this.lastAttribute = node;
                    return;
                }
            }
        }

        public boolean hasNext() {
            return this.pos <= this.lastAttribute;
        }

        public Object next() {
            NamedNodeMap namedNodeMap = this.map;
            int i = this.pos;
            this.pos = i + 1;
            Object item = namedNodeMap.item(i);
            if (item != null) {
                return "http://www.w3.org/2000/xmlns/".equals(item.getNamespaceURI()) ? next() : item;
            } else {
                throw new NoSuchElementException();
            }
        }

        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static Navigator getInstance() {
        return SINGLETON;
    }

    public Iterator getChildAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) {
            private final /* synthetic */ DocumentNavigator this$0;

            protected Node getFirstNode(Node node) {
                return node.getFirstChild();
            }

            protected Node getNextNode(Node node) {
                return node.getNextSibling();
            }
        };
    }

    public Iterator getParentAxisIterator(Object obj) {
        Node node = (Node) obj;
        return node.getNodeType() == (short) 2 ? new NodeIterator(this, node) {
            private final /* synthetic */ DocumentNavigator this$0;

            protected Node getNextNode(Node node) {
                return null;
            }

            protected Node getFirstNode(Node node) {
                return ((Attr) node).getOwnerElement();
            }
        } : new NodeIterator(this, node) {
            private final /* synthetic */ DocumentNavigator this$0;

            protected Node getNextNode(Node node) {
                return null;
            }

            protected Node getFirstNode(Node node) {
                return node.getParentNode();
            }
        };
    }

    public Object getParentNode(Object obj) {
        Node node = (Node) obj;
        if (node.getNodeType() == (short) 2) {
            return ((Attr) node).getOwnerElement();
        }
        return node.getParentNode();
    }

    public Iterator getFollowingSiblingAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) {
            private final /* synthetic */ DocumentNavigator this$0;

            protected Node getFirstNode(Node node) {
                return getNextNode(node);
            }

            protected Node getNextNode(Node node) {
                return node.getNextSibling();
            }
        };
    }

    public Iterator getPrecedingSiblingAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) {
            private final /* synthetic */ DocumentNavigator this$0;

            protected Node getFirstNode(Node node) {
                return getNextNode(node);
            }

            protected Node getNextNode(Node node) {
                return node.getPreviousSibling();
            }
        };
    }

    public Iterator getFollowingAxisIterator(Object obj) {
        return new NodeIterator(this, (Node) obj) {
            private final /* synthetic */ DocumentNavigator this$0;

            protected Node getFirstNode(Node node) {
                if (node == null) {
                    return null;
                }
                Node nextSibling = node.getNextSibling();
                return nextSibling == null ? getFirstNode(node.getParentNode()) : nextSibling;
            }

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

    public Iterator getAttributeAxisIterator(Object obj) {
        if (isElement(obj)) {
            return new AttributeIterator((Node) obj);
        }
        return JaxenConstants.EMPTY_ITERATOR;
    }

    public Iterator getNamespaceAxisIterator(Object obj) {
        if (!isElement(obj)) {
            return JaxenConstants.EMPTY_ITERATOR;
        }
        String str;
        String namespaceURI;
        HashMap hashMap = new HashMap();
        Node node = (Node) obj;
        Node node2 = node;
        while (true) {
            str = "";
            if (node2 == null) {
                break;
            }
            namespaceURI = node2.getNamespaceURI();
            if (!(namespaceURI == null || str.equals(namespaceURI))) {
                str = node2.getPrefix();
                if (!hashMap.containsKey(str)) {
                    hashMap.put(str, new NamespaceNode(node, str, namespaceURI));
                }
            }
            if (node2.hasAttributes()) {
                String str2;
                NamespaceNode namespaceNode;
                NamedNodeMap attributes = node2.getAttributes();
                int length = attributes.getLength();
                int i = 0;
                while (true) {
                    str2 = "http://www.w3.org/2000/xmlns/";
                    if (i >= length) {
                        break;
                    }
                    Attr attr = (Attr) attributes.item(i);
                    String namespaceURI2 = attr.getNamespaceURI();
                    if (!str2.equals(namespaceURI2)) {
                        if (namespaceURI2 != null) {
                            str2 = attr.getPrefix();
                            namespaceNode = new NamespaceNode(node, str2, namespaceURI2);
                            if (!hashMap.containsKey(str2)) {
                                hashMap.put(str2, namespaceNode);
                            }
                        }
                    }
                    i++;
                }
                for (int i2 = 0; i2 < length; i2++) {
                    Attr attr2 = (Attr) attributes.item(i2);
                    if (str2.equals(attr2.getNamespaceURI())) {
                        namespaceNode = new NamespaceNode(node, attr2);
                        String nodeName = namespaceNode.getNodeName();
                        if (!hashMap.containsKey(nodeName)) {
                            hashMap.put(nodeName, namespaceNode);
                        }
                    }
                }
            }
            node2 = node2.getParentNode();
        }
        namespaceURI = "xml";
        hashMap.put(namespaceURI, new NamespaceNode(node, namespaceURI, "http://www.w3.org/XML/1998/namespace"));
        NamespaceNode namespaceNode2 = (NamespaceNode) hashMap.get(str);
        if (namespaceNode2 != null && namespaceNode2.getNodeValue().length() == null) {
            hashMap.remove(str);
        }
        return hashMap.values().iterator();
    }

    public XPath parseXPath(String str) throws SAXPathException {
        return new DOMXPath(str);
    }

    public Object getDocumentNode(Object obj) {
        if (isDocument(obj)) {
            return obj;
        }
        return ((Node) obj).getOwnerDocument();
    }

    public java.lang.String getElementNamespaceUri(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r3 = (org.w3c.dom.Node) r3;	 Catch:{ ClassCastException -> 0x000e }
        r0 = r3.getNodeType();	 Catch:{ ClassCastException -> 0x000e }
        r1 = 1;	 Catch:{ ClassCastException -> 0x000e }
        if (r0 != r1) goto L_0x000e;	 Catch:{ ClassCastException -> 0x000e }
    L_0x0009:
        r3 = r3.getNamespaceURI();	 Catch:{ ClassCastException -> 0x000e }
        return r3;
    L_0x000e:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.DocumentNavigator.getElementNamespaceUri(java.lang.Object):java.lang.String");
    }

    public String getElementName(Object obj) {
        if (!isElement(obj)) {
            return null;
        }
        Node node = (Node) obj;
        String localName = node.getLocalName();
        if (localName == null) {
            localName = node.getNodeName();
        }
        return localName;
    }

    public java.lang.String getElementQName(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r3 = (org.w3c.dom.Node) r3;	 Catch:{ ClassCastException -> 0x000e }
        r0 = r3.getNodeType();	 Catch:{ ClassCastException -> 0x000e }
        r1 = 1;	 Catch:{ ClassCastException -> 0x000e }
        if (r0 != r1) goto L_0x000e;	 Catch:{ ClassCastException -> 0x000e }
    L_0x0009:
        r3 = r3.getNodeName();	 Catch:{ ClassCastException -> 0x000e }
        return r3;
    L_0x000e:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.DocumentNavigator.getElementQName(java.lang.Object):java.lang.String");
    }

    public java.lang.String getAttributeNamespaceUri(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r3 = (org.w3c.dom.Node) r3;	 Catch:{ ClassCastException -> 0x000e }
        r0 = r3.getNodeType();	 Catch:{ ClassCastException -> 0x000e }
        r1 = 2;	 Catch:{ ClassCastException -> 0x000e }
        if (r0 != r1) goto L_0x000e;	 Catch:{ ClassCastException -> 0x000e }
    L_0x0009:
        r3 = r3.getNamespaceURI();	 Catch:{ ClassCastException -> 0x000e }
        return r3;
    L_0x000e:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.DocumentNavigator.getAttributeNamespaceUri(java.lang.Object):java.lang.String");
    }

    public String getAttributeName(Object obj) {
        if (!isAttribute(obj)) {
            return null;
        }
        Node node = (Node) obj;
        String localName = node.getLocalName();
        if (localName == null) {
            localName = node.getNodeName();
        }
        return localName;
    }

    public java.lang.String getAttributeQName(java.lang.Object r3) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r2 = this;
        r3 = (org.w3c.dom.Node) r3;	 Catch:{ ClassCastException -> 0x000e }
        r0 = r3.getNodeType();	 Catch:{ ClassCastException -> 0x000e }
        r1 = 2;	 Catch:{ ClassCastException -> 0x000e }
        if (r0 != r1) goto L_0x000e;	 Catch:{ ClassCastException -> 0x000e }
    L_0x0009:
        r3 = r3.getNodeName();	 Catch:{ ClassCastException -> 0x000e }
        return r3;
    L_0x000e:
        r3 = 0;
        return r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.dom.DocumentNavigator.getAttributeQName(java.lang.Object):java.lang.String");
    }

    public boolean isDocument(Object obj) {
        return ((obj instanceof Node) && ((Node) obj).getNodeType() == 9) ? true : null;
    }

    public boolean isNamespace(Object obj) {
        return obj instanceof NamespaceNode;
    }

    public boolean isElement(Object obj) {
        return (obj instanceof Node) && ((Node) obj).getNodeType() == 1;
    }

    public boolean isAttribute(Object obj) {
        if (obj instanceof Node) {
            Node node = (Node) obj;
            if (node.getNodeType() == (short) 2) {
                if ("http://www.w3.org/2000/xmlns/".equals(node.getNamespaceURI()) == null) {
                    return true;
                }
            }
        }
        return null;
    }

    public boolean isComment(Object obj) {
        return ((obj instanceof Node) && ((Node) obj).getNodeType() == 8) ? true : null;
    }

    public boolean isText(Object obj) {
        if (!(obj instanceof Node)) {
            return false;
        }
        obj = ((Node) obj).getNodeType();
        if (obj == 3 || obj == 4) {
            return true;
        }
        return false;
    }

    public boolean isProcessingInstruction(Object obj) {
        return ((obj instanceof Node) && ((Node) obj).getNodeType() == 7) ? true : null;
    }

    public String getElementStringValue(Object obj) {
        return isElement(obj) ? getStringValue((Node) obj, new StringBuffer()).toString() : null;
    }

    private StringBuffer getStringValue(Node node, StringBuffer stringBuffer) {
        if (isText(node)) {
            stringBuffer.append(node.getNodeValue());
        } else {
            node = node.getChildNodes();
            int length = node.getLength();
            for (int i = 0; i < length; i++) {
                getStringValue(node.item(i), stringBuffer);
            }
        }
        return stringBuffer;
    }

    public String getAttributeStringValue(Object obj) {
        return isAttribute(obj) ? ((Node) obj).getNodeValue() : null;
    }

    public String getTextStringValue(Object obj) {
        return isText(obj) ? ((Node) obj).getNodeValue() : null;
    }

    public String getCommentStringValue(Object obj) {
        return isComment(obj) ? ((Node) obj).getNodeValue() : null;
    }

    public String getNamespaceStringValue(Object obj) {
        return isNamespace(obj) ? ((NamespaceNode) obj).getNodeValue() : null;
    }

    public String getNamespacePrefix(Object obj) {
        return isNamespace(obj) ? ((NamespaceNode) obj).getLocalName() : null;
    }

    public String translateNamespacePrefixToUri(String str, Object obj) {
        obj = getNamespaceAxisIterator(obj);
        while (obj.hasNext()) {
            NamespaceNode namespaceNode = (NamespaceNode) obj.next();
            if (str.equals(namespaceNode.getNodeName())) {
                return namespaceNode.getNodeValue();
            }
        }
        return null;
    }

    public Object getDocument(String str) throws FunctionCallException {
        StringBuffer stringBuffer;
        try {
            DocumentBuilderFactory newInstance = DocumentBuilderFactory.newInstance();
            newInstance.setNamespaceAware(true);
            return newInstance.newDocumentBuilder().parse(str);
        } catch (String str2) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("JAXP setup error in document() function: ");
            stringBuffer.append(str2.getMessage());
            throw new FunctionCallException(stringBuffer.toString(), str2);
        } catch (String str22) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("XML error in document() function: ");
            stringBuffer.append(str22.getMessage());
            throw new FunctionCallException(stringBuffer.toString(), str22);
        } catch (String str222) {
            stringBuffer = new StringBuffer();
            stringBuffer.append("I/O error in document() function: ");
            stringBuffer.append(str222.getMessage());
            throw new FunctionCallException(stringBuffer.toString(), str222);
        }
    }

    public String getProcessingInstructionTarget(Object obj) {
        if (isProcessingInstruction(obj)) {
            return ((ProcessingInstruction) obj).getTarget();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj);
        stringBuffer.append(" is not a processing instruction");
        throw new ClassCastException(stringBuffer.toString());
    }

    public String getProcessingInstructionData(Object obj) {
        if (isProcessingInstruction(obj)) {
            return ((ProcessingInstruction) obj).getData();
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(obj);
        stringBuffer.append(" is not a processing instruction");
        throw new ClassCastException(stringBuffer.toString());
    }

    public Object getElementById(Object obj, String str) {
        Document document = (Document) getDocumentNode(obj);
        return document != null ? document.getElementById(str) : null;
    }
}
