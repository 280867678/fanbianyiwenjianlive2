package org.jaxen.expr;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;

abstract class DefaultLocationPath extends DefaultExpr implements LocationPath {
    private List steps = new LinkedList();

    public boolean isAbsolute() {
        return false;
    }

    DefaultLocationPath() {
    }

    public void addStep(Step step) {
        getSteps().add(step);
    }

    public List getSteps() {
        return this.steps;
    }

    public Expr simplify() {
        for (Step simplify : getSteps()) {
            simplify.simplify();
        }
        return this;
    }

    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = getSteps().iterator();
        while (it.hasNext()) {
            stringBuffer.append(((Step) it.next()).getText());
            if (it.hasNext()) {
                stringBuffer.append("/");
            }
        }
        return stringBuffer.toString();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = getSteps().iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next().toString());
            if (it.hasNext()) {
                stringBuffer.append("/");
            }
        }
        return stringBuffer.toString();
    }

    public Object evaluate(Context context) throws JaxenException {
        List arrayList = new ArrayList(context.getNodeSet());
        context = context.getContextSupport();
        Context context2 = new Context(context);
        for (Step step : getSteps()) {
            context2.setNodeSet(arrayList);
            arrayList = step.evaluate(context2);
            if (isReverseAxis(step)) {
                Collections.reverse(arrayList);
            }
        }
        if (getSteps().size() > 1) {
            Collections.sort(arrayList, new NodeComparator(context.getNavigator()));
        }
        return arrayList;
    }

    private boolean isReverseAxis(Step step) {
        step = step.getAxis();
        if (!(step == 8 || step == 6 || step == 4)) {
            if (step != 13) {
                return null;
            }
        }
        return true;
    }
}
