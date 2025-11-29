package org.jaxen.expr;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;
import org.jaxen.Navigator;
import org.jaxen.function.BooleanFunction;
import org.jaxen.function.NumberFunction;
import org.jaxen.function.StringFunction;

abstract class DefaultEqualityExpr extends DefaultTruthExpr implements EqualityExpr {
    protected abstract boolean evaluateObjectObject(Object obj, Object obj2);

    DefaultEqualityExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultEqualityExpr): ");
        stringBuffer.append(getLHS());
        stringBuffer.append(", ");
        stringBuffer.append(getRHS());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public Object evaluate(Context context) throws JaxenException {
        Object evaluate = getLHS().evaluate(context);
        Object evaluate2 = getRHS().evaluate(context);
        if (evaluate != null) {
            if (evaluate2 != null) {
                context = context.getNavigator();
                if (bothAreSets(evaluate, evaluate2)) {
                    return evaluateSetSet((List) evaluate, (List) evaluate2, context);
                }
                if (!eitherIsSet(evaluate, evaluate2)) {
                    return evaluateObjectObject(evaluate, evaluate2, context) != null ? Boolean.TRUE : Boolean.FALSE;
                } else if (isSet(evaluate)) {
                    return evaluateSetSet((List) evaluate, DefaultExpr.convertToList(evaluate2), context);
                } else {
                    return evaluateSetSet(DefaultExpr.convertToList(evaluate), (List) evaluate2, context);
                }
            }
        }
        return Boolean.FALSE;
    }

    private Boolean evaluateSetSet(List list, List list2, Navigator navigator) {
        if (!setIsEmpty(list)) {
            if (!setIsEmpty(list2)) {
                for (Object next : list) {
                    for (Object evaluateObjectObject : list2) {
                        if (evaluateObjectObject(next, evaluateObjectObject, navigator)) {
                            return Boolean.TRUE;
                        }
                    }
                }
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }

    private boolean evaluateObjectObject(Object obj, Object obj2, Navigator navigator) {
        if (eitherIsBoolean(obj, obj2)) {
            return evaluateObjectObject(BooleanFunction.evaluate(obj, navigator), BooleanFunction.evaluate(obj2, navigator));
        }
        if (eitherIsNumber(obj, obj2)) {
            return evaluateObjectObject(NumberFunction.evaluate(obj, navigator), NumberFunction.evaluate(obj2, navigator));
        }
        return evaluateObjectObject(StringFunction.evaluate(obj, navigator), StringFunction.evaluate(obj2, navigator));
    }
}
