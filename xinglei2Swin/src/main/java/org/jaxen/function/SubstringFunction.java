package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;

public class SubstringFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        int size = list.size();
        if (size < 2 || size > 3) {
            throw new FunctionCallException("substring() requires two or three arguments.");
        }
        context = context.getNavigator();
        int i = 0;
        String evaluate = StringFunction.evaluate(list.get(0), context);
        String str = "";
        if (evaluate == null) {
            return str;
        }
        int intValue = StringLengthFunction.evaluate(list.get(0), context).intValue();
        if (intValue == 0) {
            return str;
        }
        Double evaluate2 = NumberFunction.evaluate(list.get(1), context);
        if (evaluate2.isNaN()) {
            return str;
        }
        int intValue2 = RoundFunction.evaluate(evaluate2, context).intValue() - 1;
        if (size == 3) {
            list = NumberFunction.evaluate(list.get(2), context);
            context = !list.isNaN() ? RoundFunction.evaluate(list, context).intValue() : null;
        } else {
            context = intValue;
        }
        if (context < null) {
            return str;
        }
        context += intValue2;
        if (size == 2) {
            context = intValue;
        }
        if (intValue2 >= 0) {
            if (intValue2 > intValue) {
                return str;
            }
            i = intValue2;
        }
        if (context > intValue) {
            context = intValue;
        } else if (context < i) {
            return str;
        }
        if (intValue == evaluate.length()) {
            return evaluate.substring(i, context);
        }
        return unicodeSubstring(evaluate, i, context);
    }

    private static String unicodeSubstring(String str, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer(str.length());
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            char charAt = str.charAt(i3);
            if (i4 >= i) {
                stringBuffer.append(charAt);
            }
            if (charAt >= '?') {
                i3++;
                if (i4 >= i) {
                    stringBuffer.append(str.charAt(i3));
                }
            }
            i3++;
        }
        return stringBuffer.toString();
    }
}
