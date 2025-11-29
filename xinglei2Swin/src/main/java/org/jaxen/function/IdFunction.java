package org.jaxen.function;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class IdFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 1) {
            return evaluate(context.getNodeSet(), list.get(0), context.getNavigator());
        }
        throw new FunctionCallException("id() requires one argument");
    }

    public static List evaluate(List list, Object obj, Navigator navigator) {
        if (list.size() == 0) {
            return Collections.EMPTY_LIST;
        }
        List arrayList = new ArrayList();
        Object obj2 = list.get(0);
        if (obj instanceof List) {
            for (Object obj22 : (List) obj) {
                arrayList.addAll(evaluate(list, StringFunction.evaluate(obj22, navigator), navigator));
            }
        } else {
            obj = new StringTokenizer(StringFunction.evaluate(obj, navigator), " \t\n\r");
            while (obj.hasMoreTokens() != null) {
                list = navigator.getElementById(obj22, obj.nextToken());
                if (list != null) {
                    arrayList.add(list);
                }
            }
        }
        return arrayList;
    }
}
