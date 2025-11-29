package org.jaxen.expr;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;

/* loaded from: classes14.dex */
public class DefaultXPathExpr implements XPathExpr {
    private static final long serialVersionUID = 3007613096320896040L;
    private Expr rootExpr;

    public DefaultXPathExpr(Expr expr) {
        this.rootExpr = expr;
    }

    @Override // org.jaxen.expr.XPathExpr
    public Expr getRootExpr() {
        return this.rootExpr;
    }

    @Override // org.jaxen.expr.XPathExpr
    public void setRootExpr(Expr expr) {
        this.rootExpr = expr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultXPath): ");
        stringBuffer.append(getRootExpr());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.XPathExpr
    public String getText() {
        return getRootExpr().getText();
    }

    @Override // org.jaxen.expr.XPathExpr
    public void simplify() {
        setRootExpr(getRootExpr().simplify());
    }

    @Override // org.jaxen.expr.XPathExpr
    public List asList(Context context) throws JaxenException {
        return DefaultExpr.convertToList(getRootExpr().evaluate(context));
    }
}
