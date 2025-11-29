package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class RoundFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 1) {
            return evaluate(list.get(0), context.getNavigator());
        }
        throw new FunctionCallException("round() requires one argument.");
    }

    public static Double evaluate(Object obj, Navigator navigator) {
        obj = NumberFunction.evaluate(obj, navigator);
        if (obj.isNaN() == null) {
            if (obj.isInfinite() == null) {
                return new Double((double) Math.round(obj.doubleValue()));
            }
        }
        return obj;
    }
}
