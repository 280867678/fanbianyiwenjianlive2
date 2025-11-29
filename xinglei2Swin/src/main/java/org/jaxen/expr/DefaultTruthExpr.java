package org.jaxen.expr;

import java.util.List;

abstract class DefaultTruthExpr extends DefaultBinaryExpr {
    DefaultTruthExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultTruthExpr): ");
        stringBuffer.append(getLHS());
        stringBuffer.append(", ");
        stringBuffer.append(getRHS());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    protected boolean bothAreSets(Object obj, Object obj2) {
        return ((obj instanceof List) == null || (obj2 instanceof List) == null) ? null : true;
    }

    protected boolean eitherIsSet(Object obj, Object obj2) {
        if ((obj instanceof List) == null) {
            if ((obj2 instanceof List) == null) {
                return null;
            }
        }
        return true;
    }

    protected boolean isSet(Object obj) {
        return obj instanceof List;
    }

    protected boolean setIsEmpty(List list) {
        if (list != null) {
            if (list.size() != null) {
                return null;
            }
        }
        return true;
    }

    protected boolean eitherIsBoolean(Object obj, Object obj2) {
        if ((obj instanceof Boolean) == null) {
            if ((obj2 instanceof Boolean) == null) {
                return null;
            }
        }
        return true;
    }

    protected boolean bothAreBoolean(Object obj, Object obj2) {
        return ((obj instanceof Boolean) == null || (obj2 instanceof Boolean) == null) ? null : true;
    }

    protected boolean eitherIsNumber(Object obj, Object obj2) {
        if ((obj instanceof Number) == null) {
            if ((obj2 instanceof Number) == null) {
                return null;
            }
        }
        return true;
    }
}
