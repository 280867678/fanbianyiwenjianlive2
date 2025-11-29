package org.jaxen.expr;

import org.jaxen.ContextSupport;
import org.jaxen.expr.iter.IterableAxis;

public class DefaultProcessingInstructionNodeStep extends DefaultStep implements ProcessingInstructionNodeStep {
    private static final long serialVersionUID = -4825000697808126927L;
    private String name;

    public DefaultProcessingInstructionNodeStep(IterableAxis iterableAxis, String str, PredicateSet predicateSet) {
        super(iterableAxis, predicateSet);
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(getAxisName());
        stringBuffer.append("::processing-instruction(");
        String name = getName();
        if (!(name == null || name.length() == 0)) {
            String str = "'";
            stringBuffer.append(str);
            stringBuffer.append(name);
            stringBuffer.append(str);
        }
        stringBuffer.append(")");
        stringBuffer.append(super.getText());
        return stringBuffer.toString();
    }

    public boolean matches(Object obj, ContextSupport contextSupport) {
        contextSupport = contextSupport.getNavigator();
        if (!contextSupport.isProcessingInstruction(obj)) {
            return null;
        }
        String name = getName();
        if (name != null) {
            if (name.length() != 0) {
                return name.equals(contextSupport.getProcessingInstructionTarget(obj));
            }
        }
        return true;
    }
}
