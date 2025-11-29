package org.jaxen;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class SimpleNamespaceContext implements NamespaceContext, Serializable {
    private static final long serialVersionUID = -808928409643497762L;
    private Map namespaces;

    public SimpleNamespaceContext() {
        this.namespaces = new HashMap();
    }

    public SimpleNamespaceContext(Map map) {
        for (Entry entry : map.entrySet()) {
            if (!(entry.getKey() instanceof String) || !(entry.getValue() instanceof String)) {
                throw new ClassCastException("Non-string namespace binding");
            }
        }
        this.namespaces = new HashMap(map);
    }

    public void addElementNamespaces(Navigator navigator, Object obj) throws UnsupportedAxisException {
        obj = navigator.getNamespaceAxisIterator(obj);
        while (obj.hasNext()) {
            Object next = obj.next();
            String namespacePrefix = navigator.getNamespacePrefix(next);
            String namespaceStringValue = navigator.getNamespaceStringValue(next);
            if (translateNamespacePrefixToUri(namespacePrefix) == null) {
                addNamespace(namespacePrefix, namespaceStringValue);
            }
        }
    }

    public void addNamespace(String str, String str2) {
        this.namespaces.put(str, str2);
    }

    public String translateNamespacePrefixToUri(String str) {
        return this.namespaces.containsKey(str) ? (String) this.namespaces.get(str) : null;
    }
}
