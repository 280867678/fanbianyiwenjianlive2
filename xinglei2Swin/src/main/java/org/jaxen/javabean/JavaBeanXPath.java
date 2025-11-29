package org.jaxen.javabean;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jaxen.BaseXPath;
import org.jaxen.Context;
import org.jaxen.JaxenException;

public class JavaBeanXPath extends BaseXPath {
    private static final long serialVersionUID = -1567521943360266313L;

    public JavaBeanXPath(String str) throws JaxenException {
        super(str, DocumentNavigator.getInstance());
    }

    protected Context getContext(Object obj) {
        if (obj instanceof Context) {
            return (Context) obj;
        }
        if (obj instanceof Element) {
            return super.getContext(obj);
        }
        String str = "root";
        if (!(obj instanceof List)) {
            return super.getContext(new Element(null, str, obj));
        }
        List arrayList = new ArrayList();
        for (Object element : (List) obj) {
            arrayList.add(new Element(null, str, element));
        }
        return super.getContext(arrayList);
    }

    public Object evaluate(Object obj) throws JaxenException {
        obj = super.evaluate(obj);
        if (obj instanceof Element) {
            return ((Element) obj).getObject();
        }
        if (!(obj instanceof Collection)) {
            return obj;
        }
        List arrayList = new ArrayList();
        for (Object next : (Collection) obj) {
            if (next instanceof Element) {
                arrayList.add(((Element) next).getObject());
            } else {
                arrayList.add(next);
            }
        }
        return arrayList;
    }
}
