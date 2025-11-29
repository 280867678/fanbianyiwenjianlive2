package org.jaxen.expr;

/* loaded from: classes11.dex */
abstract class DefaultMultiplicativeExpr extends DefaultArithExpr implements MultiplicativeExpr {
    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultMultiplicativeExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    @Override // org.jaxen.expr.DefaultArithExpr, org.jaxen.expr.DefaultBinaryExpr
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultMultiplicativeExpr): ");
        stringBuffer.append(getLHS());
        stringBuffer.append(", ");
        stringBuffer.append(getRHS());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
