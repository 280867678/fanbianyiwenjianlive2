package org.jaxen.expr;

class DefaultLessThanExpr extends DefaultRelationalExpr {
    private static final long serialVersionUID = 8423816025305001283L;

    public String getOperator() {
        return "<";
    }

    DefaultLessThanExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    protected boolean evaluateDoubleDouble(Double d, Double d2) {
        return d.compareTo(d2) < null ? true : null;
    }
}
