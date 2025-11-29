package org.jaxen.jdom;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.jaxen.DefaultNavigator;
import org.jaxen.FunctionCallException;
import org.jaxen.JaxenConstants;
import org.jaxen.NamedAccessNavigator;
import org.jaxen.Navigator;
import org.jaxen.XPath;
import org.jaxen.saxpath.SAXPathException;
import org.jaxen.util.SingleObjectIterator;
import org.jdom.Attribute;
import org.jdom.CDATA;
import org.jdom.Comment;
import org.jdom.Document;
import org.jdom.Element;
import org.jdom.Namespace;
import org.jdom.ProcessingInstruction;
import org.jdom.Text;
import org.jdom.input.SAXBuilder;

public class DocumentNavigator extends DefaultNavigator implements NamedAccessNavigator {
    private static final long serialVersionUID = -1636727587303584165L;

    private static class Singleton {
        private static DocumentNavigator instance = new DocumentNavigator();

        private Singleton() {
        }
    }

    public static Navigator getInstance() {
        return Singleton.instance;
    }

    public boolean isElement(Object obj) {
        return obj instanceof Element;
    }

    public boolean isComment(Object obj) {
        return obj instanceof Comment;
    }

    public boolean isText(Object obj) {
        if (!(obj instanceof Text)) {
            if ((obj instanceof CDATA) == null) {
                return null;
            }
        }
        return true;
    }

    public boolean isAttribute(Object obj) {
        return obj instanceof Attribute;
    }

    public boolean isProcessingInstruction(Object obj) {
        return obj instanceof ProcessingInstruction;
    }

    public boolean isDocument(Object obj) {
        return obj instanceof Document;
    }

    public boolean isNamespace(Object obj) {
        if (!(obj instanceof Namespace)) {
            if ((obj instanceof XPathNamespace) == null) {
                return null;
            }
        }
        return true;
    }

    public String getElementName(Object obj) {
        return ((Element) obj).getName();
    }

    public String getElementNamespaceUri(Object obj) {
        obj = ((Element) obj).getNamespaceURI();
        return (obj == null || obj.length() != 0) ? obj : null;
    }

    public String getAttributeName(Object obj) {
        return ((Attribute) obj).getName();
    }

    public String getAttributeNamespaceUri(Object obj) {
        obj = ((Attribute) obj).getNamespaceURI();
        return (obj == null || obj.length() != 0) ? obj : null;
    }

    public Iterator getChildAxisIterator(Object obj) {
        if (obj instanceof Element) {
            return ((Element) obj).getContent().iterator();
        }
        if (obj instanceof Document) {
            return ((Document) obj).getContent().iterator();
        }
        return JaxenConstants.EMPTY_ITERATOR;
    }

    public Iterator getChildAxisIterator(Object obj, String str, String str2, String str3) {
        if (obj instanceof Element) {
            Element element = (Element) obj;
            if (str3 == null) {
                return element.getChildren(str).iterator();
            }
            return element.getChildren(str, Namespace.getNamespace(str2, str3)).iterator();
        } else if (!(obj instanceof Document)) {
            return JaxenConstants.EMPTY_ITERATOR;
        } else {
            obj = ((Document) obj).getRootElement();
            if (obj.getName().equals(str) == null) {
                return JaxenConstants.EMPTY_ITERATOR;
            }
            if (str3 != null) {
                if (Namespace.getNamespace(str2, str3).equals(obj.getNamespace()) == null) {
                    return JaxenConstants.EMPTY_ITERATOR;
                }
            } else if (obj.getNamespace() != Namespace.NO_NAMESPACE) {
                return JaxenConstants.EMPTY_ITERATOR;
            }
            return new SingleObjectIterator(obj);
        }
    }

    public Iterator getNamespaceAxisIterator(Object obj) {
        if (!(obj instanceof Element)) {
            return JaxenConstants.EMPTY_ITERATOR;
        }
        Element element = (Element) obj;
        Map hashMap = new HashMap();
        for (Element element2 = element; element2 != null; element2 = element2.getParent() instanceof Element ? (Element) element2.getParent() : null) {
            Namespace namespace = element2.getNamespace();
            if (!(namespace == Namespace.NO_NAMESPACE || hashMap.containsKey(namespace.getPrefix()))) {
                hashMap.put(namespace.getPrefix(), new XPathNamespace(element, namespace));
            }
            for (Namespace namespace2 : element2.getAdditionalNamespaces()) {
                Namespace namespace22;
                if (!hashMap.containsKey(namespace22.getPrefix())) {
                    hashMap.put(namespace22.getPrefix(), new XPathNamespace(element, namespace22));
                }
            }
            for (Attribute namespace3 : element2.getAttributes()) {
                namespace22 = namespace3.getNamespace();
                if (!(namespace22 == Namespace.NO_NAMESPACE || hashMap.containsKey(namespace22.getPrefix()))) {
                    hashMap.put(namespace22.getPrefix(), new XPathNamespace(element, namespace22));
                }
            }
        }
        hashMap.put("xml", new XPathNamespace(element, Namespace.XML_NAMESPACE));
        return hashMap.values().iterator();
    }

    public Iterator getParentAxisIterator(Object obj) {
        if (obj instanceof Document) {
            return JaxenConstants.EMPTY_ITERATOR;
        }
        Object parent;
        if (obj instanceof Element) {
            Element element = (Element) obj;
            parent = element.getParent();
            if (parent == null && element.isRootElement()) {
                parent = element.getDocument();
            }
        } else {
            parent = obj instanceof Attribute ? ((Attribute) obj).getParent() : obj instanceof XPathNamespace ? ((XPathNamespace) obj).getJDOMElement() : obj instanceof ProcessingInstruction ? ((ProcessingInstruction) obj).getParent() : obj instanceof Comment ? ((Comment) obj).getParent() : obj instanceof Text ? ((Text) obj).getParent() : null;
        }
        if (parent != null) {
            return new SingleObjectIterator(parent);
        }
        return JaxenConstants.EMPTY_ITERATOR;
    }

    public Iterator getAttributeAxisIterator(Object obj) {
        if (obj instanceof Element) {
            return ((Element) obj).getAttributes().iterator();
        }
        return JaxenConstants.EMPTY_ITERATOR;
    }

    public Iterator getAttributeAxisIterator(Object obj, String str, String str2, String str3) {
        if (obj instanceof Element) {
            obj = ((Element) obj).getAttribute(str, str3 == null ? Namespace.NO_NAMESPACE : Namespace.getNamespace(str2, str3));
            if (obj != null) {
                return new SingleObjectIterator(obj);
            }
        }
        return JaxenConstants.EMPTY_ITERATOR;
    }

    public XPath parseXPath(String str) throws SAXPathException {
        return new JDOMXPath(str);
    }

    public Object getDocumentNode(Object obj) {
        if (obj instanceof Document) {
            return obj;
        }
        return ((Element) obj).getDocument();
    }

    public String getElementQName(Object obj) {
        Element element = (Element) obj;
        String namespacePrefix = element.getNamespacePrefix();
        if (namespacePrefix != null) {
            if (namespacePrefix.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(namespacePrefix);
                stringBuffer.append(":");
                stringBuffer.append(element.getName());
                return stringBuffer.toString();
            }
        }
        return element.getName();
    }

    public String getAttributeQName(Object obj) {
        Attribute attribute = (Attribute) obj;
        String namespacePrefix = attribute.getNamespacePrefix();
        if (namespacePrefix != null) {
            if (!"".equals(namespacePrefix)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(namespacePrefix);
                stringBuffer.append(":");
                stringBuffer.append(attribute.getName());
                return stringBuffer.toString();
            }
        }
        return attribute.getName();
    }

    public String getNamespaceStringValue(Object obj) {
        if (obj instanceof Namespace) {
            return ((Namespace) obj).getURI();
        }
        return ((XPathNamespace) obj).getJDOMNamespace().getURI();
    }

    public String getNamespacePrefix(Object obj) {
        if (obj instanceof Namespace) {
            return ((Namespace) obj).getPrefix();
        }
        return ((XPathNamespace) obj).getJDOMNamespace().getPrefix();
    }

    public String getTextStringValue(Object obj) {
        if (obj instanceof Text) {
            return ((Text) obj).getText();
        }
        return obj instanceof CDATA ? ((CDATA) obj).getText() : "";
    }

    public String getAttributeStringValue(Object obj) {
        return ((Attribute) obj).getValue();
    }

    public String getElementStringValue(Object obj) {
        Element element = (Element) obj;
        StringBuffer stringBuffer = new StringBuffer();
        for (Object next : element.getContent()) {
            if (next instanceof Text) {
                stringBuffer.append(((Text) next).getText());
            } else if (next instanceof CDATA) {
                stringBuffer.append(((CDATA) next).getText());
            } else if (next instanceof Element) {
                stringBuffer.append(getElementStringValue(next));
            }
        }
        return stringBuffer.toString();
    }

    public String getProcessingInstructionTarget(Object obj) {
        return ((ProcessingInstruction) obj).getTarget();
    }

    public String getProcessingInstructionData(Object obj) {
        return ((ProcessingInstruction) obj).getData();
    }

    public String getCommentStringValue(Object obj) {
        return ((Comment) obj).getText();
    }

    public String translateNamespacePrefixToUri(String str, Object obj) {
        obj = obj instanceof Element ? (Element) obj : obj instanceof Text ? (Element) ((Text) obj).getParent() : obj instanceof Attribute ? ((Attribute) obj).getParent() : obj instanceof XPathNamespace ? ((XPathNamespace) obj).getJDOMElement() : obj instanceof Comment ? (Element) ((Comment) obj).getParent() : obj instanceof ProcessingInstruction ? (Element) ((ProcessingInstruction) obj).getParent() : null;
        if (obj != null) {
            str = obj.getNamespace(str);
            if (str != null) {
                return str.getURI();
            }
        }
        return null;
    }

    public Object getDocument(String str) throws FunctionCallException {
        try {
            return new SAXBuilder().build(str);
        } catch (String str2) {
            throw new FunctionCallException(str2.getMessage());
        }
    }
}
