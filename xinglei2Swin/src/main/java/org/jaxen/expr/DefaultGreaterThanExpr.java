package org.jaxen.expr;

class DefaultGreaterThanExpr extends DefaultRelationalExpr {
    private static final long serialVersionUID = 6379252220540222867L;

    public String getOperator() {
        return ">";
    }

    DefaultGreaterThanExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    protected boolean evaluateDoubleDouble(Double d, Double d2) {
        return d.compareTo(d2) > null ? true : null;
    }
}
