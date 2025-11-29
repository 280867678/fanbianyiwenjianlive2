package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

/* loaded from: classes11.dex */
public class SumFunction implements Function {
    @Override // org.jaxen.Function
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 1) {
            return evaluate(list.get(0), context.getNavigator());
        }
        throw new FunctionCallException("sum() requires one argument.");
    }

    public static Double evaluate(Object obj, Navigator navigator) throws FunctionCallException {
        if (obj instanceof List) {
            double d = 0.0d;
            for (Object obj2 : (List) obj) {
                d += NumberFunction.evaluate(obj2, navigator).doubleValue();
            }
            return new Double(d);
        }
        throw new FunctionCallException("The argument to the sum function must be a node-set");
    }
}
