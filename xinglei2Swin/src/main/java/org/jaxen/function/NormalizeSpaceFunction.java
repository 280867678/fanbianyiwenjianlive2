package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class NormalizeSpaceFunction implements Function {
    private static boolean isXMLSpace(char c) {
        if (!(c == ' ' || c == '\n' || c == '\r')) {
            if (c != '\t') {
                return false;
            }
        }
        return true;
    }

    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 0) {
            return evaluate(context.getNodeSet(), context.getNavigator());
        }
        if (list.size() == 1) {
            return evaluate(list.get(0), context.getNavigator());
        }
        throw new FunctionCallException("normalize-space() cannot have more than one argument");
    }

    public static String evaluate(Object obj, Navigator navigator) {
        obj = StringFunction.evaluate(obj, navigator).toCharArray();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        Object obj2 = null;
        while (i < obj.length) {
            if (isXMLSpace(obj[i])) {
                if (obj2 != null) {
                    int i4 = i3 + 1;
                    obj[i3] = ' ';
                    i3 = i4;
                }
                do {
                    i++;
                    if (i >= obj.length) {
                        break;
                    }
                } while (isXMLSpace(obj[i]));
            } else {
                i2 = i3 + 1;
                int i5 = i + 1;
                obj[i3] = obj[i];
                i3 = i2;
                i = i5;
                obj2 = 1;
            }
        }
        return new String(obj, 0, i2);
    }
}
