package org.jaxen.expr;

import org.jaxen.Context;

/* loaded from: classes11.dex */
class DefaultNumberExpr extends DefaultExpr implements NumberExpr {
    private static final long serialVersionUID = -6021898973386269611L;
    private Double number;

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultNumberExpr(Double d) {
        this.number = d;
    }

    @Override // org.jaxen.expr.NumberExpr
    public Number getNumber() {
        return this.number;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultNumberExpr): ");
        stringBuffer.append(getNumber());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.Expr
    public String getText() {
        return getNumber().toString();
    }

    @Override // org.jaxen.expr.Expr
    public Object evaluate(Context context) {
        return getNumber();
    }
}
