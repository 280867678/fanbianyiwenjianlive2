package org.jaxen.expr;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.JaxenException;

public class DefaultFilterExpr extends DefaultExpr implements FilterExpr, Predicated {
    private static final long serialVersionUID = -549640659288005735L;
    private Expr expr;
    private PredicateSet predicates;

    public boolean asBoolean(org.jaxen.Context r1) throws org.jaxen.JaxenException {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.jaxen.expr.DefaultFilterExpr.asBoolean(org.jaxen.Context):boolean
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
	at jadx.core.dex.nodes.MethodNode.addJump(MethodNode.java:370)
	at jadx.core.dex.nodes.MethodNode.initJumps(MethodNode.java:360)
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:106)
	... 5 more
*/
        /*
        r0 = this;
        r0 = r3.expr;
        if (r0 == 0) goto L_0x0009;
    L_0x0004:
        r0 = r0.evaluate(r4);
        goto L_0x001a;
    L_0x0009:
        r0 = r4.getNodeSet();
        r1 = new java.util.ArrayList;
        r2 = r0.size();
        r1.<init>(r2);
        r1.addAll(r0);
        r0 = r1;
        r1 = r0 instanceof java.lang.Boolean;
        if (r1 == 0) goto L_0x0026;
        r0 = (java.lang.Boolean) r0;
        r4 = r0.booleanValue();
        return r4;
        r1 = r0 instanceof java.util.List;
        if (r1 == 0) goto L_0x0039;
        r1 = r3.getPredicateSet();
        r0 = (java.util.List) r0;
        r4 = r4.getContextSupport();
        r4 = r1.evaluateAsBoolean(r0, r4);
        return r4;
        r4 = 0;
        return r4;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.expr.DefaultFilterExpr.asBoolean(org.jaxen.Context):boolean");
    }

    public DefaultFilterExpr(PredicateSet predicateSet) {
        this.predicates = predicateSet;
    }

    public DefaultFilterExpr(Expr expr, PredicateSet predicateSet) {
        this.expr = expr;
        this.predicates = predicateSet;
    }

    public void addPredicate(Predicate predicate) {
        this.predicates.addPredicate(predicate);
    }

    public List getPredicates() {
        return this.predicates.getPredicates();
    }

    public PredicateSet getPredicateSet() {
        return this.predicates;
    }

    public Expr getExpr() {
        return this.expr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultFilterExpr): expr: ");
        stringBuffer.append(this.expr);
        stringBuffer.append(" predicates: ");
        stringBuffer.append(this.predicates);
        stringBuffer.append(" ]");
        return stringBuffer.toString();
    }

    public String getText() {
        Expr expr = this.expr;
        String text = expr != null ? expr.getText() : "";
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(text);
        stringBuffer.append(this.predicates.getText());
        return stringBuffer.toString();
    }

    public Expr simplify() {
        this.predicates.simplify();
        Expr expr = this.expr;
        if (expr != null) {
            this.expr = expr.simplify();
        }
        return this.predicates.getPredicates().size() == 0 ? getExpr() : this;
    }

    public Object evaluate(Context context) throws JaxenException {
        Object evaluate = getExpr().evaluate(context);
        return evaluate instanceof List ? getPredicateSet().evaluatePredicates((List) evaluate, context.getContextSupport()) : evaluate;
    }
}
