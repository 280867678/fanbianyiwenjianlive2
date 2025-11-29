package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class NamespaceUriFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 0) {
            return evaluate(context.getNodeSet(), context.getNavigator());
        }
        if (list.size() == 1) {
            return evaluate(list, context.getNavigator());
        }
        throw new FunctionCallException("namespace-uri() requires zero or one argument.");
    }

    public static String evaluate(List list, Navigator navigator) throws FunctionCallException {
        String str = "";
        if (list.isEmpty()) {
            return str;
        }
        list = list.get(0);
        if (list instanceof List) {
            return evaluate(list, navigator);
        }
        if (navigator.isElement(list)) {
            return navigator.getElementNamespaceUri(list);
        }
        if (navigator.isAttribute(list)) {
            list = navigator.getAttributeNamespaceUri(list);
            return list == null ? str : list;
        } else if (navigator.isProcessingInstruction(list) || navigator.isNamespace(list) || navigator.isDocument(list) || navigator.isComment(list) || navigator.isText(list) != null) {
            return str;
        } else {
            throw new FunctionCallException("The argument to the namespace-uri function must be a node-set");
        }
    }
}
