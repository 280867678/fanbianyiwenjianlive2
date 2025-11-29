package org.jaxen.expr;

import org.jaxen.Context;
import org.jaxen.JaxenException;

/* loaded from: classes14.dex */
class DefaultPredicate implements Predicate {
    private static final long serialVersionUID = -4140068594075364971L;
    private Expr expr;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultPredicate(Expr expr) {
        setExpr(expr);
    }

    @Override // org.jaxen.expr.Predicate
    public Expr getExpr() {
        return this.expr;
    }

    @Override // org.jaxen.expr.Predicate
    public void setExpr(Expr expr) {
        this.expr = expr;
    }

    @Override // org.jaxen.expr.Predicate
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        stringBuffer.append(getExpr().getText());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultPredicate): ");
        stringBuffer.append(getExpr());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.Predicate
    public void simplify() {
        setExpr(getExpr().simplify());
    }

    @Override // org.jaxen.expr.Predicate
    public Object evaluate(Context context) throws JaxenException {
        return getExpr().evaluate(context);
    }
}
