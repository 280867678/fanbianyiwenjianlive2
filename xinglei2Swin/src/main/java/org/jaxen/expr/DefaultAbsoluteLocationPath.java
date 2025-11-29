package org.jaxen.expr;

import java.util.Collections;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.JaxenException;
import org.jaxen.Navigator;
import org.jaxen.util.SingletonList;

public class DefaultAbsoluteLocationPath extends DefaultLocationPath {
    private static final long serialVersionUID = 2174836928310146874L;

    public boolean isAbsolute() {
        return true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultAbsoluteLocationPath): ");
        stringBuffer.append(super.toString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("/");
        stringBuffer.append(super.getText());
        return stringBuffer.toString();
    }

    public Object evaluate(Context context) throws JaxenException {
        ContextSupport contextSupport = context.getContextSupport();
        Navigator navigator = contextSupport.getNavigator();
        Context context2 = new Context(contextSupport);
        context = context.getNodeSet();
        if (context.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        context = navigator.getDocumentNode(context.get(0));
        if (context == null) {
            return Collections.EMPTY_LIST;
        }
        context2.setNodeSet(new SingletonList(context));
        return super.evaluate(context2);
    }
}
