package org.jaxen.function.ext;

import java.util.Collections;
import java.util.List;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;
import org.jaxen.function.StringFunction;

public class EvaluateFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 1) {
            return evaluate(context, list.get(0));
        }
        throw new FunctionCallException("evaluate() requires one argument");
    }

    public static List evaluate(Context context, Object obj) throws FunctionCallException {
        if (context.getNodeSet().size() == 0) {
            return Collections.EMPTY_LIST;
        }
        Navigator navigator = context.getNavigator();
        if (obj instanceof String) {
            obj = (String) obj;
        } else {
            obj = StringFunction.evaluate(obj, navigator);
        }
        try {
            obj = navigator.parseXPath(obj);
            ContextSupport contextSupport = context.getContextSupport();
            obj.setVariableContext(contextSupport.getVariableContext());
            obj.setFunctionContext(contextSupport.getFunctionContext());
            obj.setNamespaceContext(contextSupport.getNamespaceContext());
            return obj.selectNodes(context.duplicate());
        } catch (Context context2) {
            throw new FunctionCallException(context2.toString());
        }
    }
}
