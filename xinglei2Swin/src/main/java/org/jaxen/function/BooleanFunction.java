package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class BooleanFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 1) {
            return evaluate(list.get(0), context.getNavigator());
        }
        throw new FunctionCallException("boolean() requires one argument");
    }

    public static Boolean evaluate(Object obj, Navigator navigator) {
        if ((obj instanceof List) != null) {
            List list = (List) obj;
            if (list.size() == null) {
                return Boolean.FALSE;
            }
            obj = list.get(null);
        }
        if ((obj instanceof Boolean) != null) {
            return (Boolean) obj;
        }
        if ((obj instanceof Number) != null) {
            obj = ((Number) obj).doubleValue();
            if (obj != 0.0d) {
                if (Double.isNaN(obj) == null) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } else if ((obj instanceof String) != null) {
            return ((String) obj).length() > null ? Boolean.TRUE : Boolean.FALSE;
        } else {
            return obj != null ? Boolean.TRUE : Boolean.FALSE;
        }
    }
}
