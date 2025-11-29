package org.jaxen.expr;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;
import org.jaxen.Navigator;
import org.jaxen.function.BooleanFunction;
import org.jaxen.function.NumberFunction;
import org.jaxen.function.StringFunction;

/* loaded from: classes14.dex */
abstract class DefaultEqualityExpr extends DefaultTruthExpr implements EqualityExpr {
    protected abstract boolean evaluateObjectObject(Object obj, Object obj2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultEqualityExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    @Override // org.jaxen.expr.DefaultTruthExpr, org.jaxen.expr.DefaultBinaryExpr
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultEqualityExpr): ");
        stringBuffer.append(getLHS());
        stringBuffer.append(", ");
        stringBuffer.append(getRHS());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.Expr
    public Object evaluate(Context context) throws JaxenException {
        Object evaluate = getLHS().evaluate(context);
        Object evaluate2 = getRHS().evaluate(context);
        if (evaluate == null || evaluate2 == null) {
            return Boolean.FALSE;
        }
        Navigator navigator = context.getNavigator();
        if (bothAreSets(evaluate, evaluate2)) {
            return evaluateSetSet((List) evaluate, (List) evaluate2, navigator);
        }
        if (!eitherIsSet(evaluate, evaluate2)) {
            return evaluateObjectObject(evaluate, evaluate2, navigator) ? Boolean.TRUE : Boolean.FALSE;
        }
        if (isSet(evaluate)) {
            return evaluateSetSet((List) evaluate, DefaultExpr.convertToList(evaluate2), navigator);
        }
        return evaluateSetSet(DefaultExpr.convertToList(evaluate), (List) evaluate2, navigator);
    }

    private Boolean evaluateSetSet(List list, List list2, Navigator navigator) {
        if (setIsEmpty(list) || setIsEmpty(list2)) {
            return Boolean.FALSE;
        }
        for (Object obj : list) {
            for (Object obj2 : list2) {
                if (evaluateObjectObject(obj, obj2, navigator)) {
                    return Boolean.TRUE;
                }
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
