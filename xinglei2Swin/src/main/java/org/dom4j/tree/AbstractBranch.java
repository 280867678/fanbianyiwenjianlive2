package org.dom4j.tree;

import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.StringTokenizer;
import org.dom4j.Branch;
import org.dom4j.Comment;
import org.dom4j.Element;
import org.dom4j.IllegalAddException;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;

public abstract class AbstractBranch extends AbstractNode implements Branch {
    protected static final int DEFAULT_CONTENT_LIST_SIZE = 5;

    protected abstract void addNode(int i, Node node);

    protected abstract void addNode(Node node);

    protected abstract void childAdded(Node node);

    protected abstract void childRemoved(Node node);

    protected abstract List<Node> contentList();

    public boolean isReadOnly() {
        return false;
    }

    protected abstract boolean removeNode(Node node);

    public boolean hasContent() {
        return nodeCount() > 0;
    }

    public List<Node> content() {
        return new ContentListFacade(this, contentList());
    }

    public String getText() {
        List contentList = contentList();
        if (contentList != null) {
            int size = contentList.size();
            int i = 1;
            if (size >= 1) {
                String contentAsText = getContentAsText(contentList.get(0));
                if (size == 1) {
                    return contentAsText;
                }
                StringBuilder stringBuilder = new StringBuilder(contentAsText);
                while (i < size) {
                    stringBuilder.append(getContentAsText(contentList.get(i)));
                    i++;
                }
                return stringBuilder.toString();
            }
        }
        return "";
    }

    protected String getContentAsText(Object obj) {
        if (obj instanceof Node) {
            Node node = (Node) obj;
            short nodeType = node.getNodeType();
            if (nodeType == (short) 3 || nodeType == (short) 4 || nodeType == (short) 5) {
                return node.getText();
            }
        } else if (obj instanceof String) {
            return (String) obj;
        }
        return "";
    }

    protected String getContentAsStringValue(Object obj) {
        if (obj instanceof Node) {
            Node node = (Node) obj;
            short nodeType = node.getNodeType();
            if (nodeType == (short) 1 || nodeType == (short) 3 || nodeType == (short) 4 || nodeType == (short) 5) {
                return node.getStringValue();
            }
        } else if (obj instanceof String) {
            return (String) obj;
        }
        return "";
    }

    public String getTextTrim() {
        String text = getText();
        StringBuilder stringBuilder = new StringBuilder();
        StringTokenizer stringTokenizer = new StringTokenizer(text);
        while (stringTokenizer.hasMoreTokens()) {
            stringBuilder.append(stringTokenizer.nextToken());
            if (stringTokenizer.hasMoreTokens()) {
                stringBuilder.append(ConstantUtils.PLACEHOLDER_STR_ONE);
            }
        }
        return stringBuilder.toString();
    }

    public void setProcessingInstructions(List<ProcessingInstruction> list) {
        for (ProcessingInstruction addNode : list) {
            addNode(addNode);
        }
    }

    public Element addElement(String str) {
        Element createElement = getDocumentFactory().createElement(str);
        add(createElement);
        return createElement;
    }

    public Element addElement(String str, String str2) {
        Element createElement = getDocumentFactory().createElement(str, str2);
        add(createElement);
        return createElement;
    }

    public Element addElement(QName qName) {
        Element createElement = getDocumentFactory().createElement(qName);
        add(createElement);
        return createElement;
    }

    public Element addElement(String str, String str2, String str3) {
        return addElement(getDocumentFactory().createQName(str, Namespace.get(str2, str3)));
    }

    public void add(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == (short) 1) {
            add((Element) node);
        } else if (nodeType == (short) 7) {
            add((ProcessingInstruction) node);
        } else if (nodeType != (short) 8) {
            invalidNodeTypeAddException(node);
        } else {
            add((Comment) node);
        }
    }

    public boolean remove(Node node) {
        short nodeType = node.getNodeType();
        if (nodeType == (short) 1) {
            return remove((Element) node);
        }
        if (nodeType == (short) 7) {
            return remove((ProcessingInstruction) node);
        }
        if (nodeType == (short) 8) {
            return remove((Comment) node);
        }
        invalidNodeTypeAddException(node);
        return null;
    }

    public void add(Comment comment) {
        addNode(comment);
    }

    public void add(Element element) {
        addNode(element);
    }

    public void add(ProcessingInstruction processingInstruction) {
        addNode(processingInstruction);
    }

    public boolean remove(Comment comment) {
        return removeNode(comment);
    }

    public boolean remove(Element element) {
        return removeNode(element);
    }

    public boolean remove(ProcessingInstruction processingInstruction) {
        return removeNode(processingInstruction);
    }

    public Element elementByID(String str) {
        int nodeCount = nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            Node node = node(i);
            if (node instanceof Element) {
                Element element = (Element) node;
                String elementID = elementID(element);
                if (elementID != null && elementID.equals(str)) {
                    return element;
                }
                element = element.elementByID(str);
                if (element != null) {
                    return element;
                }
            }
        }
        return null;
    }

    public void appendContent(Branch branch) {
        int nodeCount = branch.nodeCount();
        for (int i = 0; i < nodeCount; i++) {
            add((Node) branch.node(i).clone());
        }
    }

    public Node node(int i) {
        return (Node) contentList().get(i);
    }

    public int nodeCount() {
        return contentList().size();
    }

    public int indexOf(Node node) {
        return contentList().indexOf(node);
    }

    public Iterator<Node> nodeIterator() {
        return contentList().iterator();
    }

    protected String elementID(Element element) {
        return element.attributeValue("ID");
    }

    protected List<Node> createContentList() {
        return new ArrayList(5);
    }

    protected List<Node> createContentList(int i) {
        return new ArrayList(i);
    }

    protected <T extends Node> BackedList<T> createResultList() {
        return new BackedList(this, contentList());
    }

    protected <T extends Node> List<T> createSingleResultList(T t) {
        List backedList = new BackedList(this, contentList(), 1);
        backedList.addLocal(t);
        return backedList;
    }

    protected <T extends Node> List<T> createEmptyList() {
        return new BackedList(this, contentList(), 0);
    }

    protected void contentRemoved() {
        for (Node childRemoved : contentList()) {
            childRemoved(childRemoved);
        }
    }

    protected void invalidNodeTypeAddException(Node node) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid node type. Cannot add node: ");
        stringBuilder.append(node);
        stringBuilder.append(" to this branch: ");
        stringBuilder.append(this);
        throw new IllegalAddException(stringBuilder.toString());
    }
}
