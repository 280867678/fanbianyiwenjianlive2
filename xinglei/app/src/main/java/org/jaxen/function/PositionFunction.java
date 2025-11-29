package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;

/* loaded from: classes11.dex */
public class PositionFunction implements Function {
    @Override // org.jaxen.Function
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 0) {
            return evaluate(context);
        }
        throw new FunctionCallException("position() does not take any arguments.");
    }

    public static Double evaluate(Context context) {
        return new Double(context.getPosition());
    }
}
