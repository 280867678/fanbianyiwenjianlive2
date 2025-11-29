package org.jaxen.expr;

import java.util.List;

/* loaded from: classes14.dex */
public interface LocationPath extends Expr {
    void addStep(Step step);

    List getSteps();

    boolean isAbsolute();
}
