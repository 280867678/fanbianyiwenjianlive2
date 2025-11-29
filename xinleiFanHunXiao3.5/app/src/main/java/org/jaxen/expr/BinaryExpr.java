package org.jaxen.expr;

/* loaded from: classes14.dex */
public interface BinaryExpr extends Expr {
    Expr getLHS();

    String getOperator();

    Expr getRHS();
}
