package org.dom4j.tree;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.dom4j.Attribute;
import org.dom4j.CDATA;
import org.dom4j.CharacterData;
import org.dom4j.Comment;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.IllegalAddException;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;
import org.dom4j.Text;
import org.dom4j.Visitor;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.xml.sax.Attributes;

public abstract class AbstractElement extends AbstractBranch implements Element {
    private static final DocumentFactory DOCUMENT_FACTORY = DocumentFactory.getInstance();
    protected static final boolean USE_STRINGVALUE_SEPARATOR = false;
    protected static final boolean VERBOSE_TOSTRING = false;

    protected abstract List<Attribute> attributeList();

    protected abstract List<Attribute> attributeList(int i);

    public short getNodeType() {
        return (short) 1;
    }

    public void setData(Object obj) {
    }

    public boolean isRootElement() {
        Document document = getDocument();
        return document != null && document.getRootElement() == this;
    }

    public void setName(String str) {
        setQName(getDocumentFactory().createQName(str));
    }

    public void setNamespace(Namespace namespace) {
        setQName(getDocumentFactory().createQName(getName(), namespace));
    }

    public String getXPathNameStep() {
        String namespaceURI = getNamespaceURI();
        if (namespaceURI != null) {
            if (namespaceURI.length() != 0) {
                namespaceURI = getNamespacePrefix();
                if (namespaceURI != null) {
                    if (namespaceURI.length() != 0) {
                        return getQualifiedName();
                    }
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("*[name()='");
                stringBuilder.append(getName());
                stringBuilder.append("']");
                return stringBuilder.toString();
            }
        }
        return getName();
    }

    public String getPath(Element element) {
        if (this == element) {
            return ".";
        }
        Object parent = getParent();
        String str = "/";
        if (parent == null) {
            element = new StringBuilder();
            element.append(str);
            element.append(getXPathNameStep());
            return element.toString();
        } else if (parent == element) {
            return getXPathNameStep();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(parent.getPath(element));
            stringBuilder.append(str);
            stringBuilder.append(getXPathNameStep());
            return stringBuilder.toString();
        }
    }

    public String getUniquePath(Element element) {
        Element parent = getParent();
        String str = "/";
        if (parent == null) {
            element = new StringBuilder();
            element.append(str);
            element.append(getXPathNameStep());
            return element.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (parent != element) {
            stringBuilder.append(parent.getUniquePath(element));
            stringBuilder.append(str);
        }
        stringBuilder.append(getXPathNameStep());
        element = parent.elements(getQName());
        if (element.size() > 1) {
            element = element.indexOf(this);
            if (element >= null) {
                stringBuilder.append("[");
                stringBuilder.append(Integer.toString(element + 1));
                stringBuilder.append("]");
            }
        }
        return stringBuilder.toString();
    }

    public String asXML() {
        try {
            Writer stringWriter = new StringWriter();
            XMLWriter xMLWriter = new XMLWriter(stringWriter, new OutputFormat());
            xMLWriter.write(this);
            xMLWriter.flush();
            return stringWriter.toString();
        } catch (IOException e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("IOException while generating textual representation: ");
            stringBuilder.append(e.getMessage());
            throw new RuntimeException(stringBuilder.toString());
        }
    }

    public void write(Writer writer) throws IOException {
        new XMLWriter(writer, new OutputFormat()).write(this);
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
        int attributeCount = attributeCount();
        for (int i = 0; i < attributeCount; i++) {
            visitor.visit(attribute(i));
        }
        attributeCount = nodeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            node(i2).accept(visitor);
        }
    }

    public String toString() {
        String namespaceURI = getNamespaceURI();
        String str = "/>]";
        String str2 = " attributes: ";
        String str3 = " [Element: <";
        if (namespaceURI == null || namespaceURI.length() <= 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(super.toString());
            stringBuilder.append(str3);
            stringBuilder.append(getQualifiedName());
            stringBuilder.append(str2);
            stringBuilder.append(attributeList());
            stringBuilder.append(str);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(super.toString());
        stringBuilder2.append(str3);
        stringBuilder2.append(getQualifiedName());
        stringBuilder2.append(" uri: ");
        stringBuilder2.append(namespaceURI);
        stringBuilder2.append(str2);
        stringBuilder2.append(attributeList());
        stringBuilder2.append(str);
        return stringBuilder2.toString();
    }

    public Namespace getNamespace() {
        return getQName().getNamespace();
    }

    public String getName() {
        return getQName().getName();
    }

    public String getNamespacePrefix() {
        return getQName().getNamespacePrefix();
    }

    public String getNamespaceURI() {
        return getQName().getNamespaceURI();
    }

    public String getQualifiedName() {
        return getQName().getQualifiedName();
    }

    public Object getData() {
        return getText();
    }

    public Node node(int i) {
        if (i >= 0) {
            List contentList = contentList();
            if (i >= contentList.size()) {
                return null;
            }
            Node node = (Node) contentList.get(i);
            if (node != null) {
                return node;
            }
        }
        return null;
    }

    public int indexOf(Node node) {
        return contentList().indexOf(node);
    }

    public int nodeCount() {
        return contentList().size();
    }

    public Iterator<Node> nodeIterator() {
        return contentList().iterator();
    }

    public Element element(String str) {
        for (Node node : contentList()) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (str.equals(element.getName())) {
                    return element;
                }
            }
        }
        return null;
    }

    public Element element(QName qName) {
        for (Node node : contentList()) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (qName.equals(element.getQName())) {
                    return element;
                }
            }
        }
        return null;
    }

    public Element element(String str, Namespace namespace) {
        return element(getDocumentFactory().createQName(str, namespace));
    }

    public List<Element> elements() {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof Element) {
                createResultList.addLocal((Element) node);
            }
        }
        return createResultList;
    }

    public List<Element> elements(String str) {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (str.equals(element.getName())) {
                    createResultList.addLocal(element);
                }
            }
        }
        return createResultList;
    }

    public List<Element> elements(QName qName) {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof Element) {
                Element element = (Element) node;
                if (qName.equals(element.getQName())) {
                    createResultList.addLocal(element);
                }
            }
        }
        return createResultList;
    }

    public List<Element> elements(String str, Namespace namespace) {
        return elements(getDocumentFactory().createQName(str, namespace));
    }

    public Iterator<Element> elementIterator() {
        return elements().iterator();
    }

    public Iterator<Element> elementIterator(String str) {
        return elements(str).iterator();
    }

    public Iterator<Element> elementIterator(QName qName) {
        return elements(qName).iterator();
    }

    public Iterator<Element> elementIterator(String str, Namespace namespace) {
        return elementIterator(getDocumentFactory().createQName(str, namespace));
    }

    public List<Attribute> attributes() {
        return new ContentListFacade(this, attributeList());
    }

    public Iterator<Attribute> attributeIterator() {
        return attributeList().iterator();
    }

    public Attribute attribute(int i) {
        return (Attribute) attributeList().get(i);
    }

    public int attributeCount() {
        return attributeList().size();
    }

    public Attribute attribute(String str) {
        for (Attribute attribute : attributeList()) {
            if (str.equals(attribute.getName())) {
                return attribute;
            }
        }
        return null;
    }

    public Attribute attribute(QName qName) {
        for (Attribute attribute : attributeList()) {
            if (qName.equals(attribute.getQName())) {
                return attribute;
            }
        }
        return null;
    }

    public Attribute attribute(String str, Namespace namespace) {
        return attribute(getDocumentFactory().createQName(str, namespace));
    }

    public void setAttributes(Attributes attributes, NamespaceStack namespaceStack, boolean z) {
        int length = attributes.getLength();
        if (length > 0) {
            DocumentFactory documentFactory = getDocumentFactory();
            String str = "xmlns";
            int i = 0;
            if (length == 1) {
                String qName = attributes.getQName(0);
                if (z || !qName.startsWith(str)) {
                    z = attributes.getURI(0);
                    str = attributes.getLocalName(0);
                    add(documentFactory.createAttribute(this, namespaceStack.getAttributeQName(z, str, qName), attributes.getValue(0)));
                    return;
                }
                return;
            }
            List attributeList = attributeList(length);
            attributeList.clear();
            while (i < length) {
                String qName2 = attributes.getQName(i);
                if (z || !qName2.startsWith(str)) {
                    String uri = attributes.getURI(i);
                    String localName = attributes.getLocalName(i);
                    Node createAttribute = documentFactory.createAttribute(this, namespaceStack.getAttributeQName(uri, localName, qName2), attributes.getValue(i));
                    attributeList.add(createAttribute);
                    childAdded(createAttribute);
                }
                i++;
            }
        }
    }

    public String attributeValue(String str) {
        str = attribute(str);
        if (str == null) {
            return null;
        }
        return str.getValue();
    }

    public String attributeValue(QName qName) {
        qName = attribute(qName);
        if (qName == null) {
            return null;
        }
        return qName.getValue();
    }

    public String attributeValue(String str, String str2) {
        str = attributeValue(str);
        return str != null ? str : str2;
    }

    public String attributeValue(QName qName, String str) {
        qName = attributeValue(qName);
        return qName != null ? qName : str;
    }

    public void setAttributeValue(String str, String str2) {
        addAttribute(str, str2);
    }

    public void setAttributeValue(QName qName, String str) {
        addAttribute(qName, str);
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
            attributeList().add(attribute);
            childAdded(attribute);
        }
    }

    public boolean remove(Attribute attribute) {
        List attributeList = attributeList();
        boolean remove = attributeList.remove(attribute);
        if (remove) {
            childRemoved(attribute);
            return remove;
        }
        attribute = attribute(attribute.getQName());
        if (attribute == null) {
            return remove;
        }
        attributeList.remove(attribute);
        return true;
    }

    public List<ProcessingInstruction> processingInstructions() {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof ProcessingInstruction) {
                createResultList.addLocal((ProcessingInstruction) node);
            }
        }
        return createResultList;
    }

    public List<ProcessingInstruction> processingInstructions(String str) {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) node;
                if (str.equals(processingInstruction.getName())) {
                    createResultList.addLocal(processingInstruction);
                }
            }
        }
        return createResultList;
    }

    public ProcessingInstruction processingInstruction(String str) {
        for (Node node : contentList()) {
            if (node instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) node;
                if (str.equals(processingInstruction.getName())) {
                    return processingInstruction;
                }
            }
        }
        return null;
    }

    public boolean removeProcessingInstruction(String str) {
        Iterator it = contentList().iterator();
        while (it.hasNext()) {
            Node node = (Node) it.next();
            if ((node instanceof ProcessingInstruction) && str.equals(((ProcessingInstruction) node).getName())) {
                it.remove();
                return true;
            }
        }
        return null;
    }

    public Node getXPathResult(int i) {
        i = node(i);
        return (i == 0 || i.supportsParent()) ? i : i.asXPathResult(this);
    }

    public Element addAttribute(String str, String str2) {
        Attribute attribute = attribute(str);
        if (str2 != null) {
            if (attribute == null) {
                add(getDocumentFactory().createAttribute(this, str, str2));
            } else if (attribute.isReadOnly()) {
                remove(attribute);
                add(getDocumentFactory().createAttribute(this, str, str2));
            } else {
                attribute.setValue(str2);
            }
        } else if (attribute != null) {
            remove(attribute);
        }
        return this;
    }

    public Element addAttribute(QName qName, String str) {
        Attribute attribute = attribute(qName);
        if (str != null) {
            if (attribute == null) {
                add(getDocumentFactory().createAttribute(this, qName, str));
            } else if (attribute.isReadOnly()) {
                remove(attribute);
                add(getDocumentFactory().createAttribute(this, qName, str));
            } else {
                attribute.setValue(str);
            }
        } else if (attribute != null) {
            remove(attribute);
        }
        return this;
    }

    public Element addCDATA(String str) {
        addNewNode(getDocumentFactory().createCDATA(str));
        return this;
    }

    public Element addComment(String str) {
        addNewNode(getDocumentFactory().createComment(str));
        return this;
    }

    public Element addElement(String str) {
        String substring;
        Namespace namespaceForPrefix;
        DocumentFactory documentFactory = getDocumentFactory();
        int indexOf = str.indexOf(":");
        if (indexOf > 0) {
            String substring2 = str.substring(0, indexOf);
            substring = str.substring(indexOf + 1);
            namespaceForPrefix = getNamespaceForPrefix(substring2);
            if (namespaceForPrefix == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("No such namespace prefix: ");
                stringBuilder.append(substring2);
                stringBuilder.append(" is in scope on: ");
                stringBuilder.append(this);
                stringBuilder.append(" so cannot add element: ");
                stringBuilder.append(str);
                throw new IllegalAddException(stringBuilder.toString());
            }
        } else {
            namespaceForPrefix = getNamespaceForPrefix("");
            substring = str;
        }
        if (namespaceForPrefix != null) {
            str = documentFactory.createElement(documentFactory.createQName(substring, namespaceForPrefix));
        } else {
            str = documentFactory.createElement(str);
        }
        addNewNode(str);
        return str;
    }

    public Element addEntity(String str, String str2) {
        addNewNode(getDocumentFactory().createEntity(str, str2));
        return this;
    }

    public Element addNamespace(String str, String str2) {
        addNewNode(getDocumentFactory().createNamespace(str, str2));
        return this;
    }

    public Element addProcessingInstruction(String str, String str2) {
        addNewNode(getDocumentFactory().createProcessingInstruction(str, str2));
        return this;
    }

    public Element addProcessingInstruction(String str, Map<String, String> map) {
        addNewNode(getDocumentFactory().createProcessingInstruction(str, map));
        return this;
    }

    public Element addText(String str) {
        addNewNode(getDocumentFactory().createText(str));
        return this;
    }

    public void add(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == (short) 1) {
            add((Element) node);
        } else if (nodeType == (short) 2) {
            add((Attribute) node);
        } else if (nodeType == (short) 3) {
            add((Text) node);
        } else if (nodeType == (short) 4) {
            add((CDATA) node);
        } else if (nodeType == (short) 5) {
            add((Entity) node);
        } else if (nodeType == (short) 7) {
            add((ProcessingInstruction) node);
        } else if (nodeType == (short) 8) {
            add((Comment) node);
        } else if (nodeType != (short) 13) {
            invalidNodeTypeAddException(node);
        } else {
            add((Namespace) node);
        }
    }

    public boolean remove(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == (short) 1) {
            return remove((Element) node);
        }
        if (nodeType == (short) 2) {
            return remove((Attribute) node);
        }
        if (nodeType == (short) 3) {
            return remove((Text) node);
        }
        if (nodeType == (short) 4) {
            return remove((CDATA) node);
        }
        if (nodeType == (short) 5) {
            return remove((Entity) node);
        }
        if (nodeType == (short) 7) {
            return remove((ProcessingInstruction) node);
        }
        if (nodeType == (short) 8) {
            return remove((Comment) node);
        }
        if (nodeType != (short) 13) {
            return null;
        }
        return remove((Namespace) node);
    }

    public void add(CDATA cdata) {
        addNode(cdata);
    }

    public void add(Comment comment) {
        addNode(comment);
    }

    public void add(Element element) {
        addNode(element);
    }

    public void add(Entity entity) {
        addNode(entity);
    }

    public void add(Namespace namespace) {
        addNode(namespace);
    }

    public void add(ProcessingInstruction processingInstruction) {
        addNode(processingInstruction);
    }

    public void add(Text text) {
        addNode(text);
    }

    public boolean remove(CDATA cdata) {
        return removeNode(cdata);
    }

    public boolean remove(Comment comment) {
        return removeNode(comment);
    }

    public boolean remove(Element element) {
        return removeNode(element);
    }

    public boolean remove(Entity entity) {
        return removeNode(entity);
    }

    public boolean remove(Namespace namespace) {
        return removeNode(namespace);
    }

    public boolean remove(ProcessingInstruction processingInstruction) {
        return removeNode(processingInstruction);
    }

    public boolean remove(Text text) {
        return removeNode(text);
    }

    public boolean hasMixedContent() {
        List<Node> contentList = contentList();
        if (!(contentList == null || contentList.isEmpty())) {
            if (contentList.size() >= 2) {
                Class cls = null;
                for (Node node : contentList) {
                    Class cls2 = node.getClass();
                    if (cls2 != cls) {
                        if (cls != null) {
                            return true;
                        }
                        cls = cls2;
                    }
                }
            }
        }
        return false;
    }

    public boolean isTextOnly() {
        List<Node> contentList = contentList();
        if (contentList != null) {
            if (!contentList.isEmpty()) {
                for (Node node : contentList) {
                    if (!(node instanceof CharacterData)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public void setText(String str) {
        List contentList = contentList();
        if (contentList != null) {
            Iterator it = contentList.iterator();
            while (it.hasNext()) {
                short nodeType = ((Node) it.next()).getNodeType();
                if (nodeType == (short) 3 || nodeType == (short) 4 || nodeType == (short) 5) {
                    it.remove();
                }
            }
        }
        addText(str);
    }

    public String getStringValue() {
        List<Node> contentList = contentList();
        int size = contentList.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return getContentAsStringValue(contentList.get(0));
        }
        StringBuilder stringBuilder = new StringBuilder();
        for (Node contentAsStringValue : contentList) {
            String contentAsStringValue2 = getContentAsStringValue(contentAsStringValue);
            if (contentAsStringValue2.length() > 0) {
                stringBuilder.append(contentAsStringValue2);
            }
        }
        return stringBuilder.toString();
    }

    public void normalize() {
        List contentList = contentList();
        int i = 0;
        while (true) {
            CharacterData characterData = null;
            while (i < contentList.size()) {
                Node node = (Node) contentList.get(i);
                if (node instanceof Text) {
                    Text text = (Text) node;
                    if (characterData != null) {
                        characterData.appendText(text.getText());
                        remove(text);
                    } else {
                        String text2 = text.getText();
                        if (text2 != null) {
                            if (text2.length() > 0) {
                                i++;
                                characterData = text;
                            }
                        }
                        remove(text);
                    }
                } else {
                    if (node instanceof Element) {
                        ((Element) node).normalize();
                    }
                    i++;
                }
            }
            return;
        }
    }

    public String elementText(String str) {
        str = element(str);
        return str != null ? str.getText() : null;
    }

    public String elementText(QName qName) {
        qName = element(qName);
        return qName != null ? qName.getText() : null;
    }

    public String elementTextTrim(String str) {
        str = element(str);
        return str != null ? str.getTextTrim() : null;
    }

    public String elementTextTrim(QName qName) {
        qName = element(qName);
        return qName != null ? qName.getTextTrim() : null;
    }

    public void appendAttributes(Element element) {
        int attributeCount = element.attributeCount();
        for (int i = 0; i < attributeCount; i++) {
            Attribute attribute = element.attribute(i);
            if (attribute.supportsParent()) {
                addAttribute(attribute.getQName(), attribute.getValue());
            } else {
                add(attribute);
            }
        }
    }

    public Element createCopy() {
        Object createElement = createElement(getQName());
        createElement.appendAttributes(this);
        createElement.appendContent(this);
        return createElement;
    }

    public Element createCopy(String str) {
        str = createElement(str);
        str.appendAttributes(this);
        str.appendContent(this);
        return str;
    }

    public Element createCopy(QName qName) {
        qName = createElement(qName);
        qName.appendAttributes(this);
        qName.appendContent(this);
        return qName;
    }

    public QName getQName(String str) {
        String substring;
        int indexOf = str.indexOf(":");
        if (indexOf > 0) {
            substring = str.substring(0, indexOf);
            str = str.substring(indexOf + 1);
        } else {
            substring = "";
        }
        Namespace namespaceForPrefix = getNamespaceForPrefix(substring);
        if (namespaceForPrefix != null) {
            return getDocumentFactory().createQName(str, namespaceForPrefix);
        }
        return getDocumentFactory().createQName(str);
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
        for (Node node : contentList()) {
            if (node instanceof Namespace) {
                Namespace namespace = (Namespace) node;
                if (str.equals(namespace.getPrefix())) {
                    return namespace;
                }
            }
        }
        Element parent = getParent();
        if (parent != null) {
            Namespace namespaceForPrefix = parent.getNamespaceForPrefix(str);
            if (namespaceForPrefix != null) {
                return namespaceForPrefix;
            }
        }
        return str.length() == null ? Namespace.NO_NAMESPACE : null;
    }

    public Namespace getNamespaceForURI(String str) {
        if (str != null) {
            if (str.length() > 0) {
                if (str.equals(getNamespaceURI())) {
                    return getNamespace();
                }
                for (Node node : contentList()) {
                    if (node instanceof Namespace) {
                        Namespace namespace = (Namespace) node;
                        if (str.equals(namespace.getURI())) {
                            return namespace;
                        }
                    }
                }
                return null;
            }
        }
        return Namespace.NO_NAMESPACE;
    }

    public List<Namespace> getNamespacesForURI(String str) {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof Namespace) {
                Namespace namespace = (Namespace) node;
                if (namespace.getURI().equals(str)) {
                    createResultList.addLocal(namespace);
                }
            }
        }
        return createResultList;
    }

    public List<Namespace> declaredNamespaces() {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof Namespace) {
                createResultList.addLocal((Namespace) node);
            }
        }
        return createResultList;
    }

    public List<Namespace> additionalNamespaces() {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof Namespace) {
                Namespace namespace = (Namespace) node;
                if (!namespace.equals(getNamespace())) {
                    createResultList.addLocal(namespace);
                }
            }
        }
        return createResultList;
    }

    public List<Namespace> additionalNamespaces(String str) {
        List createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof Namespace) {
                Namespace namespace = (Namespace) node;
                if (!str.equals(namespace.getURI())) {
                    createResultList.addLocal(namespace);
                }
            }
        }
        return createResultList;
    }

    public void ensureAttributesCapacity(int i) {
        if (i > 1) {
            List attributeList = attributeList();
            if (attributeList instanceof ArrayList) {
                ((ArrayList) attributeList).ensureCapacity(i);
            }
        }
    }

    protected Element createElement(String str) {
        return getDocumentFactory().createElement(str);
    }

    protected Element createElement(QName qName) {
        return getDocumentFactory().createElement(qName);
    }

    protected void addNode(Node node) {
        if (node.getParent() == null) {
            addNewNode(node);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("The Node already has an existing parent of \"");
        stringBuilder.append(node.getParent().getQualifiedName());
        stringBuilder.append("\"");
        throw new IllegalAddException(this, node, stringBuilder.toString());
    }

    protected void addNode(int i, Node node) {
        if (node.getParent() == null) {
            addNewNode(i, node);
            return;
        }
        i = new StringBuilder();
        i.append("The Node already has an existing parent of \"");
        i.append(node.getParent().getQualifiedName());
        i.append("\"");
        throw new IllegalAddException(this, node, i.toString());
    }

    protected void addNewNode(Node node) {
        contentList().add(node);
        childAdded(node);
    }

    protected void addNewNode(int i, Node node) {
        contentList().add(i, node);
        childAdded(node);
    }

    protected boolean removeNode(Node node) {
        boolean remove = contentList().remove(node);
        if (remove) {
            childRemoved(node);
        }
        return remove;
    }

    protected void childAdded(Node node) {
        if (node != null) {
            node.setParent(this);
        }
    }

    protected void childRemoved(Node node) {
        if (node != null) {
            node.setParent(null);
            node.setDocument(null);
        }
    }

    protected DocumentFactory getDocumentFactory() {
        QName qName = getQName();
        if (qName != null) {
            DocumentFactory documentFactory = qName.getDocumentFactory();
            if (documentFactory != null) {
                return documentFactory;
            }
        }
        return DOCUMENT_FACTORY;
    }

    protected List<Attribute> createAttributeList() {
        return createAttributeList(5);
    }

    protected List<Attribute> createAttributeList(int i) {
        return new ArrayList(i);
    }

    protected <T> Iterator<T> createSingleIterator(T t) {
        return new SingleIterator(t);
    }
}
