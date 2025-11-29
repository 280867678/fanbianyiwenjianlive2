package org.jaxen.expr;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;
import org.jaxen.Navigator;
import org.jaxen.function.NumberFunction;

abstract class DefaultRelationalExpr extends DefaultTruthExpr implements RelationalExpr {
    protected abstract boolean evaluateDoubleDouble(Double d, Double d2);

    DefaultRelationalExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultRelationalExpr): ");
        stringBuffer.append(getLHS());
        stringBuffer.append(", ");
        stringBuffer.append(getRHS());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public Object evaluate(Context context) throws JaxenException {
        Object evaluate = getLHS().evaluate(context);
        Object evaluate2 = getRHS().evaluate(context);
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

    private Object evaluateSetSet(List list, List list2, Navigator navigator) {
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
        if (obj != null) {
            if (obj2 != null) {
                Double evaluate = NumberFunction.evaluate(obj, navigator);
                Double evaluate2 = NumberFunction.evaluate(obj2, navigator);
                if (NumberFunction.isNaN(evaluate) == null) {
                    if (NumberFunction.isNaN(evaluate2) == null) {
                        return evaluateDoubleDouble(evaluate, evaluate2);
                    }
                }
            }
        }
        return false;
    }
}
