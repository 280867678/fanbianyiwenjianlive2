package org.jaxen.expr;

import java.util.Collections;
import java.util.List;
import org.jaxen.Context;
import org.jaxen.ContextSupport;
import org.jaxen.JaxenException;
import org.jaxen.Navigator;
import org.jaxen.util.SingletonList;

/* loaded from: classes11.dex */
public class DefaultAbsoluteLocationPath extends DefaultLocationPath {
    private static final long serialVersionUID = 2174836928310146874L;

    @Override // org.jaxen.expr.DefaultLocationPath, org.jaxen.expr.LocationPath
    public boolean isAbsolute() {
        return true;
    }

    @Override // org.jaxen.expr.DefaultLocationPath
    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultAbsoluteLocationPath): ");
        stringBuffer.append(super.toString());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.DefaultLocationPath, org.jaxen.expr.Expr
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("/");
        stringBuffer.append(super.getText());
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.DefaultLocationPath, org.jaxen.expr.Expr
    public Object evaluate(Context context) throws JaxenException {
        ContextSupport contextSupport = context.getContextSupport();
        Navigator navigator = contextSupport.getNavigator();
        Context context2 = new Context(contextSupport);
        List nodeSet = context.getNodeSet();
        if (nodeSet.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        Object documentNode = navigator.getDocumentNode(nodeSet.get(0));
        if (documentNode == null) {
            return Collections.EMPTY_LIST;
        }
        context2.setNodeSet(new SingletonList(documentNode));
        return super.evaluate(context2);
    }
}
