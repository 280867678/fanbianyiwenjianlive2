package org.jaxen.expr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.JaxenException;

/* loaded from: classes11.dex */
abstract class DefaultLocationPath extends DefaultExpr implements LocationPath {
    private List steps = new LinkedList();

    public boolean isAbsolute() {
        return false;
    }

    @Override // org.jaxen.expr.LocationPath
    public void addStep(Step step) {
        getSteps().add(step);
    }

    @Override // org.jaxen.expr.LocationPath
    public List getSteps() {
        return this.steps;
    }

    @Override // org.jaxen.expr.DefaultExpr, org.jaxen.expr.Expr
    public Expr simplify() {
        for (Step step : getSteps()) {
            step.simplify();
        }
        return this;
    }

    @Override // org.jaxen.expr.Expr
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = getSteps().iterator();
        while (it2.hasNext()) {
            stringBuffer.append(((Step) it2.next()).getText());
            if (it2.hasNext()) {
                stringBuffer.append("/");
            }
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it2 = getSteps().iterator();
        while (it2.hasNext()) {
            stringBuffer.append(it2.next().toString());
            if (it2.hasNext()) {
                stringBuffer.append("/");
            }
        }
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.Expr
    public Object evaluate(Context context) throws JaxenException {
        List arrayList = new ArrayList(context.getNodeSet());
        ContextSupport contextSupport = context.getContextSupport();
        Context context2 = new Context(contextSupport);
        for (Step step : getSteps()) {
            context2.setNodeSet(arrayList);
            arrayList = step.evaluate(context2);
            if (isReverseAxis(step)) {
                Collections.reverse(arrayList);
            }
        }
        if (getSteps().size() > 1) {
            Collections.sort(arrayList, new NodeComparator(contextSupport.getNavigator()));
        }
        return arrayList;
    }

    private boolean isReverseAxis(Step step) {
        int axis = step.getAxis();
        return axis == 8 || axis == 6 || axis == 4 || axis == 13;
    }
}
