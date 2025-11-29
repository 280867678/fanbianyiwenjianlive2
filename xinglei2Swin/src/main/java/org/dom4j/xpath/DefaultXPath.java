package org.dom4j.xpath;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.dom4j.InvalidXPathException;
import org.dom4j.Node;
import org.dom4j.NodeFilter;
import org.dom4j.XPath;
import org.dom4j.XPathException;
import org.jaxen.FunctionContext;
import org.jaxen.JaxenException;
import org.jaxen.NamespaceContext;
import org.jaxen.SimpleNamespaceContext;
import org.jaxen.VariableContext;

public class DefaultXPath implements XPath, NodeFilter, Serializable {
    private NamespaceContext namespaceContext;
    private String text;
    private org.jaxen.XPath xpath;

    public DefaultXPath(String str) throws InvalidXPathException {
        this.text = str;
        this.xpath = parse(str);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[XPath: ");
        stringBuilder.append(this.xpath);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public String getText() {
        return this.text;
    }

    public FunctionContext getFunctionContext() {
        return this.xpath.getFunctionContext();
    }

    public void setFunctionContext(FunctionContext functionContext) {
        this.xpath.setFunctionContext(functionContext);
    }

    public NamespaceContext getNamespaceContext() {
        return this.namespaceContext;
    }

    public void setNamespaceURIs(Map<String, String> map) {
        setNamespaceContext(new SimpleNamespaceContext(map));
    }

    public void setNamespaceContext(NamespaceContext namespaceContext) {
        this.namespaceContext = namespaceContext;
        this.xpath.setNamespaceContext(namespaceContext);
    }

    public VariableContext getVariableContext() {
        return this.xpath.getVariableContext();
    }

    public void setVariableContext(VariableContext variableContext) {
        this.xpath.setVariableContext(variableContext);
    }

    public Object evaluate(Object obj) {
        try {
            setNSContext(obj);
            obj = this.xpath.selectNodes(obj);
            if (obj != null && obj.size() == 1) {
                obj = obj.get(0);
            }
            return obj;
        } catch (Object obj2) {
            handleJaxenException(obj2);
            return null;
        }
    }

    public Object selectObject(Object obj) {
        return evaluate(obj);
    }

    public List<Node> selectNodes(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.selectNodes(obj);
        } catch (Object obj2) {
            handleJaxenException(obj2);
            return Collections.emptyList();
        }
    }

    public List<Node> selectNodes(Object obj, XPath xPath) {
        obj = selectNodes(obj);
        xPath.sort(obj);
        return obj;
    }

    public List<Node> selectNodes(Object obj, XPath xPath, boolean z) {
        obj = selectNodes(obj);
        xPath.sort(obj, z);
        return obj;
    }

    public Node selectSingleNode(Object obj) {
        try {
            setNSContext(obj);
            obj = this.xpath.selectSingleNode(obj);
            if (obj instanceof Node) {
                return (Node) obj;
            }
            if (obj == null) {
                return null;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("The result of the XPath expression is not a Node. It was: ");
            stringBuilder.append(obj);
            stringBuilder.append(" of type: ");
            stringBuilder.append(obj.getClass().getName());
            throw new XPathException(stringBuilder.toString());
        } catch (Object obj2) {
            handleJaxenException(obj2);
            return null;
        }
    }

    public String valueOf(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.stringValueOf(obj);
        } catch (Object obj2) {
            handleJaxenException(obj2);
            return "";
        }
    }

    public Number numberValueOf(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.numberValueOf(obj);
        } catch (Object obj2) {
            handleJaxenException(obj2);
            return null;
        }
    }

    public boolean booleanValueOf(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.booleanValueOf(obj);
        } catch (Object obj2) {
            handleJaxenException(obj2);
            return null;
        }
    }

    public void sort(List<Node> list) {
        sort((List) list, false);
    }

    public void sort(List<Node> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            Map hashMap = new HashMap(list.size());
            for (Node node : list) {
                hashMap.put(node, getCompareValue(node));
            }
            sort((List) list, hashMap);
            if (z) {
                removeDuplicates(list, hashMap);
            }
        }
    }

    public boolean matches(Node node) {
        try {
            setNSContext(node);
            List selectNodes = this.xpath.selectNodes(node);
            if (selectNodes == null || selectNodes.size() <= 0) {
                return false;
            }
            Object obj = selectNodes.get(0);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            return selectNodes.contains(node);
        } catch (Node node2) {
            handleJaxenException(node2);
            return false;
        }
    }

    protected void sort(List<Node> list, Map<Node, Object> map) {
        Collections.sort(list, new DefaultXPath$1(this, map));
    }

    protected void removeDuplicates(List<Node> list, Map<Node, Object> map) {
        HashSet hashSet = new HashSet();
        list = list.iterator();
        while (list.hasNext()) {
            Object obj = map.get((Node) list.next());
            if (hashSet.contains(obj)) {
                list.remove();
            } else {
                hashSet.add(obj);
            }
        }
    }

    protected Object getCompareValue(Node node) {
        return valueOf(node);
    }

    protected static org.jaxen.XPath parse(java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = new org.jaxen.dom4j.Dom4jXPath;	 Catch:{ JaxenException -> 0x000c, RuntimeException -> 0x0006 }
        r0.<init>(r2);	 Catch:{ JaxenException -> 0x000c, RuntimeException -> 0x0006 }
        return r0;
    L_0x0006:
        r0 = new org.dom4j.InvalidXPathException;
        r0.<init>(r2);
        throw r0;
    L_0x000c:
        r0 = move-exception;
        r1 = new org.dom4j.InvalidXPathException;
        r0 = r0.getMessage();
        r1.<init>(r2, r0);
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.dom4j.xpath.DefaultXPath.parse(java.lang.String):org.jaxen.XPath");
    }

    protected void setNSContext(Object obj) {
        if (this.namespaceContext == null) {
            this.xpath.setNamespaceContext(DefaultNamespaceContext.create(obj));
        }
    }

    protected void handleJaxenException(JaxenException jaxenException) throws XPathException {
        throw new XPathException(this.text, jaxenException);
    }
}
