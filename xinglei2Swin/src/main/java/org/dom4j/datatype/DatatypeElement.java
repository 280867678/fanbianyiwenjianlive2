package org.dom4j.datatype;

import com.sun.msv.datatype.DatabindableDatatype;
import com.sun.msv.datatype.SerializationContext;
import com.sun.msv.datatype.xsd.XSDatatype;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.QName;
import org.dom4j.tree.DefaultElement;
import org.relaxng.datatype.ValidationContext;

public class DatatypeElement extends DefaultElement implements SerializationContext, ValidationContext {
    private Object data;
    private XSDatatype datatype;

    public String getBaseUri() {
        return null;
    }

    public boolean isNotation(String str) {
        return false;
    }

    public boolean isUnparsedEntity(String str) {
        return true;
    }

    public DatatypeElement(QName qName, XSDatatype xSDatatype) {
        super(qName);
        this.datatype = xSDatatype;
    }

    public DatatypeElement(QName qName, int i, XSDatatype xSDatatype) {
        super(qName, i);
        this.datatype = xSDatatype;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(DatatypeElement.class.getName());
        stringBuilder.append(hashCode());
        stringBuilder.append(" [Element: <");
        stringBuilder.append(getQualifiedName());
        stringBuilder.append(" attributes: ");
        stringBuilder.append(attributeList());
        stringBuilder.append(" data: ");
        stringBuilder.append(getData());
        stringBuilder.append(" />]");
        return stringBuilder.toString();
    }

    public XSDatatype getXSDatatype() {
        return this.datatype;
    }

    public String getNamespacePrefix(String str) {
        str = getNamespaceForURI(str);
        return str != null ? str.getPrefix() : null;
    }

    public String resolveNamespacePrefix(String str) {
        str = getNamespaceForPrefix(str);
        return str != null ? str.getURI() : null;
    }

    public Object getData() {
        if (this.data == null) {
            String textTrim = getTextTrim();
            if (textTrim != null && textTrim.length() > 0) {
                XSDatatype xSDatatype = this.datatype;
                if (xSDatatype instanceof DatabindableDatatype) {
                    this.data = xSDatatype.createJavaObject(textTrim, this);
                } else {
                    this.data = xSDatatype.createValue(textTrim, this);
                }
            }
        }
        return this.data;
    }

    public void setData(Object obj) {
        String convertToLexicalValue = this.datatype.convertToLexicalValue(obj, this);
        validate(convertToLexicalValue);
        this.data = obj;
        setText(convertToLexicalValue);
    }

    public Element addText(String str) {
        validate(str);
        return super.addText(str);
    }

    public void setText(String str) {
        validate(str);
        super.setText(str);
    }

    protected void childAdded(Node node) {
        this.data = null;
        super.childAdded(node);
    }

    protected void childRemoved(Node node) {
        this.data = null;
        super.childRemoved(node);
    }

    protected void validate(String str) throws IllegalArgumentException {
        try {
            this.datatype.checkValid(str, this);
        } catch (String str2) {
            throw new IllegalArgumentException(str2.getMessage());
        }
    }
}
