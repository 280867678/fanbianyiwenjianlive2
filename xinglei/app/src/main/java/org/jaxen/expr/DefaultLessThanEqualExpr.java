package org.jaxen.expr;

/* loaded from: classes11.dex */
class DefaultLessThanEqualExpr extends DefaultRelationalExpr {
    private static final long serialVersionUID = 7980276649555334242L;

    @Override // org.jaxen.expr.DefaultBinaryExpr, org.jaxen.expr.BinaryExpr
    public String getOperator() {
        return "<=";
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DefaultLessThanEqualExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    @Override // org.jaxen.expr.DefaultRelationalExpr
    protected boolean evaluateDoubleDouble(Double d, Double d2) {
        return d.compareTo(d2) <= 0;
    }
}
