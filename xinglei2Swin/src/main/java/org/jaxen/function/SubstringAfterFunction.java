package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class SubstringAfterFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 2) {
            return evaluate(list.get(0), list.get(1), context.getNavigator());
        }
        throw new FunctionCallException("substring-after() requires two arguments.");
    }

    public static String evaluate(Object obj, Object obj2, Navigator navigator) {
        obj = StringFunction.evaluate(obj, navigator);
        obj2 = StringFunction.evaluate(obj2, navigator);
        navigator = obj.indexOf(obj2);
        if (navigator < null) {
            return "";
        }
        return obj.substring(navigator + obj2.length());
    }
}
