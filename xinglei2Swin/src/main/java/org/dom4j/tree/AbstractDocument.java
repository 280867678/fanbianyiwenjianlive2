package org.dom4j.tree;

import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import org.dom4j.Branch;
import org.dom4j.Document;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.IllegalAddException;
import org.dom4j.Node;
import org.dom4j.QName;
import org.dom4j.Visitor;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;

public abstract class AbstractDocument extends AbstractBranch implements Document {
    protected String encoding;

    public Node asXPathResult(Element element) {
        return this;
    }

    public Document getDocument() {
        return this;
    }

    public short getNodeType() {
        return (short) 9;
    }

    public String getPath(Element element) {
        return "/";
    }

    public String getUniquePath(Element element) {
        return "/";
    }

    public String getXMLEncoding() {
        return null;
    }

    protected abstract void rootElementAdded(Element element);

    public String getStringValue() {
        Element rootElement = getRootElement();
        return rootElement != null ? rootElement.getStringValue() : "";
    }

    public String asXML() {
        OutputFormat outputFormat = new OutputFormat();
        outputFormat.setEncoding(this.encoding);
        try {
            Writer stringWriter = new StringWriter();
            XMLWriter xMLWriter = new XMLWriter(stringWriter, outputFormat);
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
        OutputFormat outputFormat = new OutputFormat();
        outputFormat.setEncoding(this.encoding);
        new XMLWriter(writer, outputFormat).write(this);
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
        DocumentType docType = getDocType();
        if (docType != null) {
            visitor.visit(docType);
        }
        List<Node> content = content();
        if (content != null) {
            for (Node accept : content) {
                accept.accept(visitor);
            }
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" [Document: name ");
        stringBuilder.append(getName());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public void normalize() {
        Branch rootElement = getRootElement();
        if (rootElement != null) {
            rootElement.normalize();
        }
    }

    public Document addComment(String str) {
        add(getDocumentFactory().createComment(str));
        return this;
    }

    public Document addProcessingInstruction(String str, String str2) {
        add(getDocumentFactory().createProcessingInstruction(str, str2));
        return this;
    }

    public Document addProcessingInstruction(String str, Map<String, String> map) {
        add(getDocumentFactory().createProcessingInstruction(str, map));
        return this;
    }

    public Element addElement(String str) {
        str = getDocumentFactory().createElement(str);
        add(str);
        return str;
    }

    public Element addElement(String str, String str2) {
        str = getDocumentFactory().createElement(str, str2);
        add(str);
        return str;
    }

    public Element addElement(QName qName) {
        qName = getDocumentFactory().createElement(qName);
        add(qName);
        return qName;
    }

    public void setRootElement(Element element) {
        clearContent();
        if (element != null) {
            super.add(element);
            rootElementAdded(element);
        }
    }

    public void add(Element element) {
        checkAddElementAllowed(element);
        super.add(element);
        rootElementAdded(element);
    }

    public boolean remove(Element element) {
        boolean remove = super.remove(element);
        if (getRootElement() != null && remove) {
            setRootElement(null);
        }
        element.setDocument(null);
        return remove;
    }

    protected void childAdded(Node node) {
        if (node != null) {
            node.setDocument(this);
        }
    }

    protected void childRemoved(Node node) {
        if (node != null) {
            node.setDocument(null);
        }
    }

    protected void checkAddElementAllowed(Element element) {
        Element rootElement = getRootElement();
        if (rootElement != null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Cannot add another element to this Document as it already has a root element of: ");
            stringBuilder.append(rootElement.getQualifiedName());
            throw new IllegalAddException(this, element, stringBuilder.toString());
        }
    }

    public void setXMLEncoding(String str) {
        this.encoding = str;
    }
}
