package org.dom4j.datatype;

import com.sun.msv.datatype.DatabindableDatatype;
import com.sun.msv.datatype.SerializationContext;
import com.sun.msv.datatype.xsd.XSDatatype;
import org.dom4j.Element;
import org.dom4j.QName;
import org.dom4j.tree.AbstractAttribute;
import org.relaxng.datatype.ValidationContext;

public class DatatypeAttribute extends AbstractAttribute implements SerializationContext, ValidationContext {
    private Object data;
    private XSDatatype datatype;
    private Element parent;
    private QName qname;
    private String text;

    public String getBaseUri() {
        return null;
    }

    public boolean isNotation(String str) {
        return false;
    }

    public boolean isReadOnly() {
        return false;
    }

    public boolean isUnparsedEntity(String str) {
        return true;
    }

    public boolean supportsParent() {
        return true;
    }

    public DatatypeAttribute(QName qName, XSDatatype xSDatatype) {
        this.qname = qName;
        this.datatype = xSDatatype;
    }

    public DatatypeAttribute(QName qName, XSDatatype xSDatatype, String str) {
        this.qname = qName;
        this.datatype = xSDatatype;
        this.text = str;
        this.data = convertToValue(str);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(DatatypeAttribute.class.getName());
        stringBuilder.append(hashCode());
        stringBuilder.append(" [Attribute: name ");
        stringBuilder.append(getQualifiedName());
        stringBuilder.append(" value \"");
        stringBuilder.append(getValue());
        stringBuilder.append("\" data: ");
        stringBuilder.append(getData());
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public XSDatatype getXSDatatype() {
        return this.datatype;
    }

    public String getNamespacePrefix(String str) {
        Element parent = getParent();
        if (parent != null) {
            str = parent.getNamespaceForURI(str);
            if (str != null) {
                return str.getPrefix();
            }
        }
        return null;
    }

    public String resolveNamespacePrefix(String str) {
        if (str.equals(getNamespacePrefix())) {
            return getNamespaceURI();
        }
        Element parent = getParent();
        if (parent != null) {
            str = parent.getNamespaceForPrefix(str);
            if (str != null) {
                return str.getURI();
            }
        }
        return null;
    }

    public QName getQName() {
        return this.qname;
    }

    public String getValue() {
        return this.text;
    }

    public void setValue(String str) {
        validate(str);
        this.text = str;
        this.data = convertToValue(str);
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        String convertToLexicalValue = this.datatype.convertToLexicalValue(obj, this);
        validate(convertToLexicalValue);
        this.text = convertToLexicalValue;
        this.data = obj;
    }

    public Element getParent() {
        return this.parent;
    }

    public void setParent(Element element) {
        this.parent = element;
    }

    protected void validate(String str) throws IllegalArgumentException {
        try {
            this.datatype.checkValid(str, this);
        } catch (String str2) {
            throw new IllegalArgumentException(str2.getMessage());
        }
    }

    protected Object convertToValue(String str) {
        XSDatatype xSDatatype = this.datatype;
        if (xSDatatype instanceof DatabindableDatatype) {
            return xSDatatype.createJavaObject(str, this);
        }
        return xSDatatype.createValue(str, this);
    }
}
