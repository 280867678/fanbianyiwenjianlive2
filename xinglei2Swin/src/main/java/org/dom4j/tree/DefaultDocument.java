package org.dom4j.tree;

import java.util.Iterator;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.IllegalAddException;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.xml.sax.EntityResolver;

public class DefaultDocument extends AbstractDocument {
    private List<Node> content;
    private DocumentType docType;
    private DocumentFactory documentFactory = DocumentFactory.getInstance();
    private transient EntityResolver entityResolver;
    private String name;
    private Element rootElement;

    public DefaultDocument(String str) {
        this.name = str;
    }

    public DefaultDocument(Element element) {
        this.rootElement = element;
    }

    public DefaultDocument(DocumentType documentType) {
        this.docType = documentType;
    }

    public DefaultDocument(Element element, DocumentType documentType) {
        this.rootElement = element;
        this.docType = documentType;
    }

    public DefaultDocument(String str, Element element, DocumentType documentType) {
        this.name = str;
        this.rootElement = element;
        this.docType = documentType;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public Element getRootElement() {
        return this.rootElement;
    }

    public DocumentType getDocType() {
        return this.docType;
    }

    public void setDocType(DocumentType documentType) {
        this.docType = documentType;
    }

    public Document addDocType(String str, String str2, String str3) {
        setDocType(getDocumentFactory().createDocType(str, str2, str3));
        return this;
    }

    public String getXMLEncoding() {
        return this.encoding;
    }

    public EntityResolver getEntityResolver() {
        return this.entityResolver;
    }

    public void setEntityResolver(EntityResolver entityResolver) {
        this.entityResolver = entityResolver;
    }

    public Object clone() {
        DefaultDocument defaultDocument = (DefaultDocument) super.clone();
        defaultDocument.rootElement = null;
        defaultDocument.content = null;
        defaultDocument.appendContent(this);
        return defaultDocument;
    }

    public List<ProcessingInstruction> processingInstructions() {
        List<ProcessingInstruction> createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof ProcessingInstruction) {
                createResultList.add((ProcessingInstruction) node);
            }
        }
        return createResultList;
    }

    public List<ProcessingInstruction> processingInstructions(String str) {
        List<ProcessingInstruction> createResultList = createResultList();
        for (Node node : contentList()) {
            if (node instanceof ProcessingInstruction) {
                ProcessingInstruction processingInstruction = (ProcessingInstruction) node;
                if (str.equals(processingInstruction.getName())) {
                    createResultList.add(processingInstruction);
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

    public void setContent(List<Node> list) {
        this.rootElement = null;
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
            Object document = node2.getDocument();
            if (!(document == null || document == this)) {
                node2 = (Node) node2.clone();
            }
            if (node2 instanceof Element) {
                if (this.rootElement == null) {
                    this.rootElement = (Element) node2;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("A document may only contain one root element: ");
                    stringBuilder.append(list);
                    throw new IllegalAddException(stringBuilder.toString());
                }
            }
            createContentList.add(node2);
            childAdded(node2);
        }
        this.content = createContentList;
    }

    public void clearContent() {
        contentRemoved();
        this.content = null;
        this.rootElement = null;
    }

    public void setDocumentFactory(DocumentFactory documentFactory) {
        this.documentFactory = documentFactory;
    }

    protected List<Node> contentList() {
        if (this.content == null) {
            this.content = createContentList();
            Element element = this.rootElement;
            if (element != null) {
                this.content.add(element);
            }
        }
        return this.content;
    }

    protected void addNode(Node node) {
        if (node != null) {
            Object document = node.getDocument();
            if (document != null) {
                if (document != this) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("The Node already has an existing document: ");
                    stringBuilder.append(document);
                    throw new IllegalAddException(this, node, stringBuilder.toString());
                }
            }
            contentList().add(node);
            childAdded(node);
        }
    }

    protected void addNode(int i, Node node) {
        if (node != null) {
            Object document = node.getDocument();
            if (document != null) {
                if (document != this) {
                    i = new StringBuilder();
                    i.append("The Node already has an existing document: ");
                    i.append(document);
                    throw new IllegalAddException(this, node, i.toString());
                }
            }
            contentList().add(i, node);
            childAdded(node);
        }
    }

    protected boolean removeNode(Node node) {
        if (node == this.rootElement) {
            this.rootElement = null;
        }
        if (!contentList().remove(node)) {
            return null;
        }
        childRemoved(node);
        return true;
    }

    protected void rootElementAdded(Element element) {
        this.rootElement = element;
        element.setDocument(this);
    }

    protected DocumentFactory getDocumentFactory() {
        return this.documentFactory;
    }
}
