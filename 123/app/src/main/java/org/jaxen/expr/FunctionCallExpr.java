package org.jaxen.expr;

import java.util.List;

/* loaded from: classes11.dex */
public interface FunctionCallExpr extends Expr {
    void addParameter(Expr expr);

    String getFunctionName();

    List getParameters();

    String getPrefix();
}
