package org.jaxen.expr;

/* loaded from: classes11.dex */
public interface PathExpr extends Expr {
    Expr getFilterExpr();

    LocationPath getLocationPath();

    void setFilterExpr(Expr expr);
}
