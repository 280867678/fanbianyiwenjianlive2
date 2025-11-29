package org.dom4j.tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.dom4j.Attribute;
import org.dom4j.Branch;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.IllegalAddException;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;

public class DefaultElement extends AbstractElement {
    private static final transient DocumentFactory DOCUMENT_FACTORY = DocumentFactory.getInstance();
    private Object attributes;
    private Object content;
    private Branch parentBranch;
    private QName qname;

    public boolean supportsParent() {
        return true;
    }

    public DefaultElement(String str) {
        this.qname = DOCUMENT_FACTORY.createQName(str);
    }

    public DefaultElement(QName qName) {
        this.qname = qName;
    }

    public DefaultElement(QName qName, int i) {
        this.qname = qName;
        if (i > 1) {
            this.attributes = new ArrayList(i);
        }
    }

    public DefaultElement(String str, Namespace namespace) {
        this.qname = DOCUMENT_FACTORY.createQName(str, namespace);
    }

    public Element getParent() {
        Branch branch = this.parentBranch;
        return branch instanceof Element ? (Element) branch : null;
    }

    public void setParent(Element element) {
        if ((this.parentBranch instanceof Element) || element != null) {
            this.parentBranch = element;
        }
    }

    public Document getDocument() {
        Branch branch = this.parentBranch;
        if (branch instanceof Document) {
            return (Document) branch;
        }
        return branch instanceof Element ? ((Element) branch).getDocument() : null;
    }

    public void setDocument(Document document) {
        if ((this.parentBranch instanceof Document) || document != null) {
            this.parentBranch = document;
        }
    }

    public QName getQName() {
        return this.qname;
    }

    public void setQName(QName qName) {
        this.qname = qName;
    }

    public String getText() {
        Object obj = this.content;
        if (obj instanceof List) {
            return super.getText();
        }
        return obj != null ? getContentAsText(obj) : "";
    }

    public String getStringValue() {
        Object obj = this.content;
        if (obj instanceof List) {
            List<Node> list = (List) obj;
            int size = list.size();
            if (size > 0) {
                if (size == 1) {
                    return getContentAsStringValue(list.get(0));
                }
                StringBuilder stringBuilder = new StringBuilder();
                for (Node contentAsStringValue : list) {
                    String contentAsStringValue2 = getContentAsStringValue(contentAsStringValue);
                    if (contentAsStringValue2.length() > 0) {
                        stringBuilder.append(contentAsStringValue2);
                    }
                }
                return stringBuilder.toString();
            }
        } else if (obj != null) {
            return getContentAsStringValue(obj);
        }
        return "";
    }

    public Object clone() {
        DefaultElement defaultElement = (DefaultElement) super.clone();
        if (defaultElement != this) {
            defaultElement.content = null;
            defaultElement.attributes = null;
            defaultElement.appendAttributes(this);
            defaultElement.appendContent(this);
        }
        return defaultElement;
    }

    public Namespace getNamespaceForPrefix(String str) {
        if (str == null) {
            str = "";
        }
        if (str.equals(getNamespacePrefix())) {
            return getNamespace();
        }
        if (str.equals("xml")) {
            return Namespace.XML_NAMESPACE;
        }
        Namespace namespace;
        Object obj = this.content;
        if (obj instanceof List) {
            for (Node node : (List) obj) {
                if (node instanceof Namespace) {
                    Namespace namespace2 = (Namespace) node;
                    if (str.equals(namespace2.getPrefix())) {
                        return namespace2;
                    }
                }
            }
        } else if (obj instanceof Namespace) {
            namespace = (Namespace) obj;
            if (str.equals(namespace.getPrefix())) {
                return namespace;
            }
        }
        Element parent = getParent();
        if (parent != null) {
            namespace = parent.getNamespaceForPrefix(str);
            if (namespace != null) {
                return namespace;
            }
        }
        return str.length() <= null ? Namespace.NO_NAMESPACE : null;
    }

    public Namespace getNamespaceForURI(String str) {
        if (str != null) {
            if (str.length() > 0) {
                if (str.equals(getNamespaceURI())) {
                    return getNamespace();
                }
                Object obj = this.content;
                if (obj instanceof List) {
                    for (Node node : (List) obj) {
                        if (node instanceof Namespace) {
                            Namespace namespace = (Namespace) node;
                            if (str.equals(namespace.getURI())) {
                                return namespace;
                            }
                        }
                    }
                } else if (obj instanceof Namespace) {
                    Namespace namespace2 = (Namespace) obj;
                    if (str.equals(namespace2.getURI())) {
                        return namespace2;
                    }
                }
                Element parent = getParent();
                if (parent != null) {
                    return parent.getNamespaceForURI(str);
                }
                return null;
            }
        }
        return Namespace.NO_NAMESPACE;
    }

    public List<Namespace> declaredNamespaces() {
        List createResultList = createResultList();
        Object obj = this.content;
        if (obj instanceof List) {
            for (Node node : (List) obj) {
                if (node instanceof Namespace) {
                    createResultList.addLocal((Namespace) node);
                }
            }
        } else if (obj instanceof Namespace) {
            createResultList.addLocal((Namespace) obj);
        }
        return createResultList;
    }

    public List<Namespace> additionalNamespaces() {
        Object obj = this.content;
        if (obj instanceof List) {
            List<Node> list = (List) obj;
            List createResultList = createResultList();
            for (Node node : list) {
                if (node instanceof Namespace) {
                    Namespace namespace = (Namespace) node;
                    if (!namespace.equals(getNamespace())) {
                        createResultList.addLocal(namespace);
                    }
                }
            }
            return createResultList;
        } else if (!(obj instanceof Namespace)) {
            return createEmptyList();
        } else {
            Namespace namespace2 = (Namespace) obj;
            if (namespace2.equals(getNamespace())) {
                return createEmptyList();
            }
            return createSingleResultList(namespace2);
        }
    }

    public List<Namespace> additionalNamespaces(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            List<Node> list = (List) obj;
            List createResultList = createResultList();
            for (Node node : list) {
                if (node instanceof Namespace) {
                    Namespace namespace = (Namespace) node;
                    if (!str.equals(namespace.getURI())) {
                        createResultList.addLocal(namespace);
                    }
                }
            }
            return createResultList;
        }
        if (obj instanceof Namespace) {
            Namespace namespace2 = (Namespace) obj;
            if (str.equals(namespace2.getURI()) == null) {
                return createSingleResultList(namespace2);
            }
        }
        return createEmptyList();
    }

    public List<ProcessingInstruction> processingInstructions() {
        Object obj = this.content;
        if (obj instanceof List) {
            List<Node> list = (List) obj;
            List createResultList = createResultList();
            for (Node node : list) {
                if (node instanceof ProcessingInstruction) {
                    createResultList.addLocal((ProcessingInstruction) node);
                }
            }
            return createResultList;
        } else if (obj instanceof ProcessingInstruction) {
            return createSingleResultList((ProcessingInstruction) obj);
        } else {
            return createEmptyList();
        }
    }

    public List<ProcessingInstruction> processingInstructions(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            List<Node> list = (List) obj;
            List createResultList = createResultList();
            for (Node node : list) {
                if (node instanceof ProcessingInstruction) {
                    ProcessingInstruction processingInstruction = (ProcessingInstruction) node;
                    if (str.equals(processingInstruction.getName())) {
                        createResultList.addLocal(processingInstruction);
                    }
                }
            }
            return createResultList;
        }
        if (obj instanceof ProcessingInstruction) {
            ProcessingInstruction processingInstruction2 = (ProcessingInstruction) obj;
            if (str.equals(processingInstruction2.getName()) != null) {
                return createSingleResultList(processingInstruction2);
            }
        }
        return createEmptyList();
    }

    public ProcessingInstruction processingInstruction(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            for (Node node : (List) obj) {
                if (node instanceof ProcessingInstruction) {
                    ProcessingInstruction processingInstruction = (ProcessingInstruction) node;
                    if (str.equals(processingInstruction.getName())) {
                        return processingInstruction;
                    }
                }
            }
        } else if (obj instanceof ProcessingInstruction) {
            ProcessingInstruction processingInstruction2 = (ProcessingInstruction) obj;
            if (str.equals(processingInstruction2.getName()) != null) {
                return processingInstruction2;
            }
        }
        return null;
    }

    public boolean removeProcessingInstruction(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                Node node = (Node) it.next();
                if ((node instanceof ProcessingInstruction) && str.equals(((ProcessingInstruction) node).getName())) {
                    it.remove();
                    return true;
                }
            }
        } else if ((obj instanceof ProcessingInstruction) && str.equals(((ProcessingInstruction) obj).getName()) != null) {
            this.content = null;
            return true;
        }
        return null;
    }

    public Element element(String str) {
        Object obj = this.content;
        if (obj instanceof List) {
            for (Node node : (List) obj) {
                if (node instanceof Element) {
                    Element element = (Element) node;
                    if (str.equals(element.getName())) {
                        return element;
                    }
                }
            }
        } else if (obj instanceof Element) {
            Element element2 = (Element) obj;
            if (str.equals(element2.getName()) != null) {
                return element2;
            }
        }
        return null;
    }

    public Element element(QName qName) {
        Object obj = this.content;
        if (obj instanceof List) {
            for (Node node : (List) obj) {
                if (node instanceof Element) {
                    Element element = (Element) node;
                    if (qName.equals(element.getQName())) {
                        return element;
                    }
                }
            }
        } else if (obj instanceof Element) {
            Element element2 = (Element) obj;
            if (qName.equals(element2.getQName()) != null) {
                return element2;
            }
        }
        return null;
    }

    public Element element(String str, Namespace namespace) {
        return element(getDocumentFactory().createQName(str, namespace));
    }

    public void setContent(List<Node> list) {
        contentRemoved();
        if (list instanceof ContentListFacade) {
            list = ((ContentListFacade) list).getBackingList();
        }
        if (list == null) {
            this.content = null;
            return;
        }
        List createContentList = createContentList(list.size());
        for (Node node : list) {
            Node node2;
            Object parent = node2.getParent();
            if (!(parent == null || parent == this)) {
                node2 = (Node) node2.clone();
            }
            createContentList.add(node2);
            childAdded(node2);
        }
        this.content = createContentList;
    }

    public void clearContent() {
        if (this.content != null) {
            contentRemoved();
            this.content = null;
        }
    }

    public Node node(int i) {
        Node node = null;
        if (i < 0) {
            return null;
        }
        Object obj = this.content;
        if (obj instanceof List) {
            List list = (List) obj;
            if (i >= list.size()) {
                return null;
            }
            i = (Node) list.get(i);
        } else {
            if (i == 0) {
                node = (Node) obj;
            }
            i = node;
        }
        return i;
    }

    public int indexOf(Node node) {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).indexOf(node);
        }
        return (obj == null || obj.equals(node) == null) ? -1 : null;
    }

    public int nodeCount() {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        return obj != null ? 1 : 0;
    }

    public Iterator<Node> nodeIterator() {
        Object obj = this.content;
        if (obj instanceof List) {
            return ((List) obj).iterator();
        }
        if (obj != null) {
            return createSingleIterator((Node) obj);
        }
        return Collections.emptyList().iterator();
    }

    public List<Attribute> attributes() {
        return new ContentListFacade(this, attributeList());
    }

    public void setAttributes(List<Attribute> list) {
        if (list instanceof ContentListFacade) {
            list = ((ContentListFacade) list).getBackingList();
        }
        this.attributes = list;
    }

    public Iterator<Attribute> attributeIterator() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return ((List) obj).iterator();
        }
        if (obj != null) {
            return createSingleIterator((Attribute) obj);
        }
        return Collections.emptyList().iterator();
    }

    public Attribute attribute(int i) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (Attribute) ((List) obj).get(i);
        }
        return (obj == null || i != 0) ? 0 : (Attribute) obj;
    }

    public int attributeCount() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        return obj != null ? 1 : 0;
    }

    public Attribute attribute(String str) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            for (Attribute attribute : (List) obj) {
                if (str.equals(attribute.getName())) {
                    return attribute;
                }
            }
        } else if (obj != null) {
            Attribute attribute2 = (Attribute) obj;
            if (str.equals(attribute2.getName()) != null) {
                return attribute2;
            }
        }
        return null;
    }

    public Attribute attribute(QName qName) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            for (Attribute attribute : (List) obj) {
                if (qName.equals(attribute.getQName())) {
                    return attribute;
                }
            }
        } else if (obj != null) {
            Attribute attribute2 = (Attribute) obj;
            if (qName.equals(attribute2.getQName()) != null) {
                return attribute2;
            }
        }
        return null;
    }

    public Attribute attribute(String str, Namespace namespace) {
        return attribute(getDocumentFactory().createQName(str, namespace));
    }

    public void add(Attribute attribute) {
        if (attribute.getParent() != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The Attribute already has an existing parent \"");
            stringBuilder.append(attribute.getParent().getQualifiedName());
            stringBuilder.append("\"");
            throw new IllegalAddException(this, attribute, stringBuilder.toString());
        } else if (attribute.getValue() == null) {
            attribute = attribute(attribute.getQName());
            if (attribute != null) {
                remove(attribute);
            }
        } else {
            if (this.attributes == null) {
                this.attributes = attribute;
            } else {
                attributeList().add(attribute);
            }
            childAdded(attribute);
        }
    }

    public boolean remove(Attribute attribute) {
        Object obj = this.attributes;
        boolean z = true;
        if (obj instanceof List) {
            List list = (List) obj;
            boolean remove = list.remove(attribute);
            if (!remove) {
                Attribute attribute2 = attribute(attribute.getQName());
                if (attribute2 != null) {
                    list.remove(attribute2);
                }
            }
            z = remove;
        } else {
            if (obj != null) {
                if (attribute.equals(obj)) {
                    this.attributes = null;
                } else {
                    if (attribute.getQName().equals(((Attribute) obj).getQName())) {
                        this.attributes = null;
                    }
                }
            }
            z = false;
        }
        if (z) {
            childRemoved(attribute);
        }
        return z;
    }

    protected void addNewNode(Node node) {
        Object obj = this.content;
        if (obj == null) {
            this.content = node;
        } else if (obj instanceof List) {
            ((List) obj).add(node);
        } else {
            List createContentList = createContentList();
            createContentList.add((Node) obj);
            createContentList.add(node);
            this.content = createContentList;
        }
        childAdded(node);
    }

    protected boolean removeNode(Node node) {
        boolean z;
        Node node2 = this.content;
        if (node2 != null) {
            if (node2 == node) {
                this.content = null;
                z = true;
            } else if (node2 instanceof List) {
                z = ((List) node2).remove(node);
            }
            if (z) {
                childRemoved(node);
            }
            return z;
        }
        z = false;
        if (z) {
            childRemoved(node);
        }
        return z;
    }

    protected List<Node> contentList() {
        Object obj = this.content;
        if (obj instanceof List) {
            return (List) obj;
        }
        List<Node> createContentList = createContentList();
        if (obj != null) {
            createContentList.add((Node) obj);
        }
        this.content = createContentList;
        return createContentList;
    }

    protected List<Attribute> attributeList() {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj != null) {
            List<Attribute> createAttributeList = createAttributeList();
            createAttributeList.add((Attribute) obj);
            this.attributes = createAttributeList;
            return createAttributeList;
        }
        List<Attribute> createAttributeList2 = createAttributeList();
        this.attributes = createAttributeList2;
        return createAttributeList2;
    }

    protected List<Attribute> attributeList(int i) {
        Object obj = this.attributes;
        if (obj instanceof List) {
            return (List) obj;
        }
        if (obj != null) {
            i = createAttributeList(i);
            i.add((Attribute) obj);
            this.attributes = i;
            return i;
        }
        i = createAttributeList(i);
        this.attributes = i;
        return i;
    }

    protected void setAttributeList(List<Attribute> list) {
        this.attributes = list;
    }

    protected DocumentFactory getDocumentFactory() {
        DocumentFactory documentFactory = this.qname.getDocumentFactory();
        return documentFactory != null ? documentFactory : DOCUMENT_FACTORY;
    }
}
