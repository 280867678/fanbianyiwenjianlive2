package org.dom4j.xpath;

import java.io.Serializable;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.dom4j.AbstractC20441m;
import org.dom4j.AbstractC20442n;
import org.dom4j.AbstractC20447s;
import org.dom4j.InvalidXPathException;
import org.dom4j.XPathException;
import org.jaxen.FunctionContext;
import org.jaxen.JaxenException;
import org.jaxen.NamespaceContext;
import org.jaxen.SimpleNamespaceContext;
import org.jaxen.VariableContext;
import org.jaxen.XPath;
import org.jaxen.dom4j.Dom4jXPath;

/* loaded from: classes.dex */
public class DefaultXPath implements Serializable, AbstractC20442n, AbstractC20447s {
    private NamespaceContext namespaceContext;
    private String text;
    private XPath xpath;

    public DefaultXPath(String str) throws InvalidXPathException {
        this.text = str;
        this.xpath = parse(str);
    }

    public String toString() {
        return "[XPath: " + this.xpath + "]";
    }

    @Override // org.dom4j.AbstractC20447s
    public String getText() {
        return this.text;
    }

    @Override // org.dom4j.AbstractC20447s
    public FunctionContext getFunctionContext() {
        return this.xpath.getFunctionContext();
    }

    @Override // org.dom4j.AbstractC20447s
    public void setFunctionContext(FunctionContext functionContext) {
        this.xpath.setFunctionContext(functionContext);
    }

    @Override // org.dom4j.AbstractC20447s
    public NamespaceContext getNamespaceContext() {
        return this.namespaceContext;
    }

    @Override // org.dom4j.AbstractC20447s
    public void setNamespaceURIs(Map<String, String> map) {
        setNamespaceContext(new SimpleNamespaceContext(map));
    }

    @Override // org.dom4j.AbstractC20447s
    public void setNamespaceContext(NamespaceContext namespaceContext) {
        this.namespaceContext = namespaceContext;
        this.xpath.setNamespaceContext(namespaceContext);
    }

    @Override // org.dom4j.AbstractC20447s
    public VariableContext getVariableContext() {
        return this.xpath.getVariableContext();
    }

    @Override // org.dom4j.AbstractC20447s
    public void setVariableContext(VariableContext variableContext) {
        this.xpath.setVariableContext(variableContext);
    }

    @Override // org.dom4j.AbstractC20447s
    public Object evaluate(Object obj) {
        try {
            setNSContext(obj);
            List selectNodes = this.xpath.selectNodes(obj);
            return (selectNodes == null || selectNodes.size() != 1) ? selectNodes : selectNodes.get(0);
        } catch (JaxenException e) {
            handleJaxenException(e);
            return null;
        }
    }

    @Override // org.dom4j.AbstractC20447s
    public Object selectObject(Object obj) {
        return evaluate(obj);
    }

    @Override // org.dom4j.AbstractC20447s
    public List<AbstractC20441m> selectNodes(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.selectNodes(obj);
        } catch (JaxenException e) {
            handleJaxenException(e);
            return Collections.emptyList();
        }
    }

    @Override // org.dom4j.AbstractC20447s
    public List<AbstractC20441m> selectNodes(Object obj, AbstractC20447s sVar) {
        List<AbstractC20441m> selectNodes = selectNodes(obj);
        sVar.sort(selectNodes);
        return selectNodes;
    }

    @Override // org.dom4j.AbstractC20447s
    public List<AbstractC20441m> selectNodes(Object obj, AbstractC20447s sVar, boolean z) {
        List<AbstractC20441m> selectNodes = selectNodes(obj);
        sVar.sort(selectNodes, z);
        return selectNodes;
    }

    @Override // org.dom4j.AbstractC20447s
    public AbstractC20441m selectSingleNode(Object obj) {
        try {
            setNSContext(obj);
            Object selectSingleNode = this.xpath.selectSingleNode(obj);
            if (selectSingleNode instanceof AbstractC20441m) {
                return (AbstractC20441m) selectSingleNode;
            }
            if (selectSingleNode == null) {
                return null;
            }
            throw new XPathException("The result of the XPath expression is not a Node. It was: " + selectSingleNode + " of type: " + selectSingleNode.getClass().getName());
        } catch (JaxenException e) {
            handleJaxenException(e);
            return null;
        }
    }

    @Override // org.dom4j.AbstractC20447s
    public String valueOf(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.stringValueOf(obj);
        } catch (JaxenException e) {
            handleJaxenException(e);
            return "";
        }
    }

    @Override // org.dom4j.AbstractC20447s
    public Number numberValueOf(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.numberValueOf(obj);
        } catch (JaxenException e) {
            handleJaxenException(e);
            return null;
        }
    }

    @Override // org.dom4j.AbstractC20447s
    public boolean booleanValueOf(Object obj) {
        try {
            setNSContext(obj);
            return this.xpath.booleanValueOf(obj);
        } catch (JaxenException e) {
            handleJaxenException(e);
            return false;
        }
    }

    @Override // org.dom4j.AbstractC20447s
    public void sort(List<AbstractC20441m> list) {
        sort(list, false);
    }

    @Override // org.dom4j.AbstractC20447s
    public void sort(List<AbstractC20441m> list, boolean z) {
        if (!(list == null || list.isEmpty())) {
            HashMap hashMap = new HashMap(list.size());
            for (AbstractC20441m mVar : list) {
                hashMap.put(mVar, getCompareValue(mVar));
            }
            sort(list, hashMap);
            if (z) {
                removeDuplicates(list, hashMap);
            }
        }
    }

    @Override // org.dom4j.AbstractC20442n
    public boolean matches(AbstractC20441m mVar) {
        try {
            setNSContext(mVar);
            List selectNodes = this.xpath.selectNodes(mVar);
            if (selectNodes == null || selectNodes.size() <= 0) {
                return false;
            }
            Object obj = selectNodes.get(0);
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue();
            }
            return selectNodes.contains(mVar);
        } catch (JaxenException e) {
            handleJaxenException(e);
            return false;
        }
    }

    protected void sort(List<AbstractC20441m> list, final Map<AbstractC20441m, Object> map) {
        Collections.sort(list, new Comparator<AbstractC20441m>() { // from class: org.dom4j.xpath.DefaultXPath.1
            /* renamed from: a */
            public int compare(AbstractC20441m mVar, AbstractC20441m mVar2) {
                Object obj = map.get(mVar);
                Object obj2 = map.get(mVar2);
                if (obj == obj2) {
                    return 0;
                }
                if (obj instanceof Comparable) {
                    return ((Comparable) obj).compareTo(obj2);
                }
                if (obj == null) {
                    return 1;
                }
                return (obj2 != null && obj.equals(obj2)) ? 0 : -1;
            }
        });
    }

    protected void removeDuplicates(List<AbstractC20441m> list, Map<AbstractC20441m, Object> map) {
        HashSet hashSet = new HashSet();
        Iterator<AbstractC20441m> it2 = list.iterator();
        while (it2.hasNext()) {
            Object obj = map.get(it2.next());
            if (hashSet.contains(obj)) {
                it2.remove();
            } else {
                hashSet.add(obj);
            }
        }
    }

    protected Object getCompareValue(AbstractC20441m mVar) {
        return valueOf(mVar);
    }

    protected static XPath parse(String str) {
        try {
            return new Dom4jXPath(str);
        } catch (RuntimeException unused) {
            throw new InvalidXPathException(str);
        } catch (JaxenException e) {
            throw new InvalidXPathException(str, e.getMessage());
        }
    }

    protected void setNSContext(Object obj) {
        if (this.namespaceContext == null) {
            this.xpath.setNamespaceContext(DefaultNamespaceContext.create(obj));
        }
    }

    protected void handleJaxenException(JaxenException jaxenException) throws XPathException {
        throw new XPathException(this.text, (Exception) jaxenException);
    }
}
