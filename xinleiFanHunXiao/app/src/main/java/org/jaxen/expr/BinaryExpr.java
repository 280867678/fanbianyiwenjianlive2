package org.jaxen.expr;

/* loaded from: classes11.dex */
public interface BinaryExpr extends Expr {
    Expr getLHS();

    String getOperator();

    Expr getRHS();
}
