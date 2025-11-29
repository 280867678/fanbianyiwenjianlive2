package org.jaxen.expr;

class DefaultGreaterThanEqualExpr extends DefaultRelationalExpr {
    private static final long serialVersionUID = -7848747981787197470L;

    public String getOperator() {
        return ">=";
    }

    DefaultGreaterThanEqualExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    protected boolean evaluateDoubleDouble(Double d, Double d2) {
        return d.compareTo(d2) >= null ? true : null;
    }
}
