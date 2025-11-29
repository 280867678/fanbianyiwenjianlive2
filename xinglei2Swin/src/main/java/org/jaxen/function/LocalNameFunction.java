package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class LocalNameFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 0) {
            return evaluate(context.getNodeSet(), context.getNavigator());
        }
        if (list.size() == 1) {
            return evaluate(list, context.getNavigator());
        }
        throw new FunctionCallException("local-name() requires zero or one argument.");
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
            return navigator.getElementName(list);
        }
        if (navigator.isAttribute(list)) {
            return navigator.getAttributeName(list);
        }
        if (navigator.isProcessingInstruction(list)) {
            return navigator.getProcessingInstructionTarget(list);
        }
        if (navigator.isNamespace(list)) {
            return navigator.getNamespacePrefix(list);
        }
        if (navigator.isDocument(list) || navigator.isComment(list) || navigator.isText(list) != null) {
            return str;
        }
        throw new FunctionCallException("The argument to the local-name function must be a node-set");
    }
}
