package org.jaxen.expr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.JaxenException;
import org.jaxen.Navigator;
import org.jaxen.UnresolvableException;
import org.jaxen.expr.iter.IterableAxis;

public class DefaultNameStep extends DefaultStep implements NameStep {
    private static final long serialVersionUID = 428414912247718390L;
    private boolean hasPrefix;
    private String localName;
    private boolean matchesAnyName;
    private String prefix;

    public DefaultNameStep(IterableAxis iterableAxis, String str, String str2, PredicateSet predicateSet) {
        super(iterableAxis, predicateSet);
        this.prefix = str;
        this.localName = str2;
        this.matchesAnyName = "*".equals(str2);
        iterableAxis = this.prefix;
        iterableAxis = (iterableAxis == null || iterableAxis.length() <= null) ? null : true;
        this.hasPrefix = iterableAxis;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getLocalName() {
        return this.localName;
    }

    public boolean isMatchesAnyName() {
        return this.matchesAnyName;
    }

    public String getText() {
        StringBuffer stringBuffer = new StringBuffer(64);
        stringBuffer.append(getAxisName());
        stringBuffer.append("::");
        if (getPrefix() != null && getPrefix().length() > 0) {
            stringBuffer.append(getPrefix());
            stringBuffer.append(':');
        }
        stringBuffer.append(getLocalName());
        stringBuffer.append(super.getText());
        return stringBuffer.toString();
    }

    public List evaluate(Context context) throws JaxenException {
        List nodeSet = context.getNodeSet();
        int size = nodeSet.size();
        if (size == 0) {
            return Collections.EMPTY_LIST;
        }
        context = context.getContextSupport();
        IterableAxis iterableAxis = getIterableAxis();
        int i = 0;
        Object obj = (this.matchesAnyName || !iterableAxis.supportsNamedAccess(context)) ? null : 1;
        String str = "XPath expression uses unbound namespace prefix ";
        Object obj2;
        if (size == 1) {
            obj2 = nodeSet.get(0);
            Iterator namedAccessIterator;
            if (obj != null) {
                if (this.hasPrefix) {
                    String translateNamespacePrefixToUri = context.translateNamespacePrefixToUri(this.prefix);
                    if (translateNamespacePrefixToUri != null) {
                        str = translateNamespacePrefixToUri;
                    } else {
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append(str);
                        stringBuffer.append(this.prefix);
                        throw new UnresolvableException(stringBuffer.toString());
                    }
                }
                str = null;
                namedAccessIterator = iterableAxis.namedAccessIterator(obj2, context, this.localName, this.prefix, str);
                if (namedAccessIterator != null) {
                    if (namedAccessIterator.hasNext()) {
                        List arrayList = new ArrayList();
                        while (namedAccessIterator.hasNext()) {
                            arrayList.add(namedAccessIterator.next());
                        }
                        return getPredicateSet().evaluatePredicates(arrayList, context);
                    }
                }
                return Collections.EMPTY_LIST;
            }
            namedAccessIterator = iterableAxis.iterator(obj2, context);
            if (namedAccessIterator != null) {
                if (namedAccessIterator.hasNext()) {
                    List arrayList2 = new ArrayList(size);
                    while (namedAccessIterator.hasNext()) {
                        Object next = namedAccessIterator.next();
                        if (matches(next, context)) {
                            arrayList2.add(next);
                        }
                    }
                    return getPredicateSet().evaluatePredicates(arrayList2, context);
                }
            }
            return Collections.EMPTY_LIST;
        }
        IdentitySet identitySet = new IdentitySet();
        List arrayList3 = new ArrayList(size);
        List arrayList4 = new ArrayList(size);
        Iterator namedAccessIterator2;
        if (obj != null) {
            String str2;
            if (this.hasPrefix) {
                String translateNamespacePrefixToUri2 = context.translateNamespacePrefixToUri(this.prefix);
                if (translateNamespacePrefixToUri2 != null) {
                    str2 = translateNamespacePrefixToUri2;
                } else {
                    stringBuffer = new StringBuffer();
                    stringBuffer.append(str);
                    stringBuffer.append(this.prefix);
                    throw new UnresolvableException(stringBuffer.toString());
                }
            }
            str2 = null;
            for (int i2 = 0; i2 < size; i2++) {
                namedAccessIterator2 = iterableAxis.namedAccessIterator(nodeSet.get(i2), context, this.localName, this.prefix, str2);
                if (namedAccessIterator2 != null) {
                    if (namedAccessIterator2.hasNext()) {
                        while (namedAccessIterator2.hasNext()) {
                            arrayList3.add(namedAccessIterator2.next());
                        }
                        for (Object obj22 : getPredicateSet().evaluatePredicates(arrayList3, context)) {
                            if (!identitySet.contains(obj22)) {
                                identitySet.add(obj22);
                                arrayList4.add(obj22);
                            }
                        }
                        arrayList3.clear();
                    }
                }
            }
        } else {
            while (i < size) {
                namedAccessIterator2 = axisIterator(nodeSet.get(i), context);
                if (namedAccessIterator2 != null) {
                    if (namedAccessIterator2.hasNext()) {
                        while (namedAccessIterator2.hasNext()) {
                            obj22 = namedAccessIterator2.next();
                            if (matches(obj22, context)) {
                                arrayList3.add(obj22);
                            }
                        }
                        for (Object obj222 : getPredicateSet().evaluatePredicates(arrayList3, context)) {
                            if (!identitySet.contains(obj222)) {
                                identitySet.add(obj222);
                                arrayList4.add(obj222);
                            }
                        }
                        arrayList3.clear();
                    }
                }
                i++;
            }
        }
        return arrayList4;
    }

    public boolean matches(Object obj, ContextSupport contextSupport) throws JaxenException {
        String elementName;
        Navigator navigator = contextSupport.getNavigator();
        String str = null;
        if (navigator.isElement(obj)) {
            elementName = navigator.getElementName(obj);
            obj = navigator.getElementNamespaceUri(obj);
        } else if (navigator.isText(obj)) {
            return false;
        } else {
            if (navigator.isAttribute(obj)) {
                if (getAxis() != 9) {
                    return false;
                }
                elementName = navigator.getAttributeName(obj);
                obj = navigator.getAttributeNamespaceUri(obj);
            } else if (navigator.isDocument(obj) || !navigator.isNamespace(obj) || getAxis() != 10) {
                return false;
            } else {
                elementName = navigator.getNamespacePrefix(obj);
                obj = null;
            }
        }
        if (this.hasPrefix) {
            str = contextSupport.translateNamespacePrefixToUri(this.prefix);
            if (str == null) {
                contextSupport = new StringBuffer();
                contextSupport.append("Cannot resolve namespace prefix '");
                contextSupport.append(this.prefix);
                contextSupport.append("'");
                throw new UnresolvableException(contextSupport.toString());
            }
        } else if (this.matchesAnyName != null) {
            return true;
        }
        if (hasNamespace(str) != hasNamespace(obj)) {
            return false;
        }
        if (this.matchesAnyName == null) {
            if (elementName.equals(getLocalName()) == null) {
                return false;
            }
        }
        return matchesNamespaceURIs(str, obj);
    }

    private boolean hasNamespace(String str) {
        return (str == null || str.length() <= null) ? null : true;
    }

    protected boolean matchesNamespaceURIs(String str, String str2) {
        boolean z = true;
        if (str == str2) {
            return true;
        }
        if (str == null) {
            if (str2.length() != null) {
                z = false;
            }
            return z;
        } else if (str2 != null) {
            return str.equals(str2);
        } else {
            if (str.length() != null) {
                z = false;
            }
            return z;
        }
    }

    public String toString() {
        String localName;
        if ("".equals(getPrefix())) {
            localName = getLocalName();
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(getPrefix());
            stringBuffer.append(":");
            stringBuffer.append(getLocalName());
            localName = stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("[(DefaultNameStep): ");
        stringBuffer2.append(localName);
        stringBuffer2.append("]");
        return stringBuffer2.toString();
    }
}
