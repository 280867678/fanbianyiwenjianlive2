package org.jaxen.expr;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;

/* loaded from: classes11.dex */
public class DefaultFunctionCallExpr extends DefaultExpr implements FunctionCallExpr {
    private static final long serialVersionUID = -4747789292572193708L;
    private String functionName;
    private List parameters = new ArrayList();
    private String prefix;

    public DefaultFunctionCallExpr(String str, String str2) {
        this.prefix = str;
        this.functionName = str2;
    }

    @Override // org.jaxen.expr.FunctionCallExpr
    public void addParameter(Expr expr) {
        this.parameters.add(expr);
    }

    @Override // org.jaxen.expr.FunctionCallExpr
    public List getParameters() {
        return this.parameters;
    }

    @Override // org.jaxen.expr.FunctionCallExpr
    public String getPrefix() {
        return this.prefix;
    }

    @Override // org.jaxen.expr.FunctionCallExpr
    public String getFunctionName() {
        return this.functionName;
    }

    @Override // org.jaxen.expr.Expr
    public String getText() {
        StringBuffer stringBuffer = new StringBuffer();
        String prefix = getPrefix();
        if (prefix != null && prefix.length() > 0) {
            stringBuffer.append(prefix);
            stringBuffer.append(":");
        }
        stringBuffer.append(getFunctionName());
        stringBuffer.append("(");
        Iterator it2 = getParameters().iterator();
        while (it2.hasNext()) {
            stringBuffer.append(((Expr) it2.next()).getText());
            if (it2.hasNext()) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append(")");
        return stringBuffer.toString();
    }

    @Override // org.jaxen.expr.DefaultExpr, org.jaxen.expr.Expr
    public Expr simplify() {
        List parameters = getParameters();
        int size = parameters.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(((Expr) parameters.get(i)).simplify());
        }
        this.parameters = arrayList;
        return this;
    }

    public String toString() {
        if (getPrefix() == null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("[(DefaultFunctionCallExpr): ");
            stringBuffer.append(getFunctionName());
            stringBuffer.append("(");
            stringBuffer.append(getParameters());
            stringBuffer.append(") ]");
            return stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append("[(DefaultFunctionCallExpr): ");
        stringBuffer2.append(getPrefix());
        stringBuffer2.append(":");
        stringBuffer2.append(getFunctionName());
        stringBuffer2.append("(");
        stringBuffer2.append(getParameters());
        stringBuffer2.append(") ]");
        return stringBuffer2.toString();
    }

    @Override // org.jaxen.expr.Expr
    public Object evaluate(Context context) throws JaxenException {
        return context.getFunction(context.translateNamespacePrefixToUri(getPrefix()), getPrefix(), getFunctionName()).call(context, evaluateParams(context));
    }

    public List evaluateParams(Context context) throws JaxenException {
        List parameters = getParameters();
        int size = parameters.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(((Expr) parameters.get(i)).evaluate(context));
        }
        return arrayList;
    }
}
