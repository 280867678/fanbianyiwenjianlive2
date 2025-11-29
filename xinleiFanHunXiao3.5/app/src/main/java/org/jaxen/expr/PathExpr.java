package org.jaxen.expr;

/* loaded from: classes14.dex */
public interface PathExpr extends Expr {
    Expr getFilterExpr();

    LocationPath getLocationPath();

    void setFilterExpr(Expr expr);
}
