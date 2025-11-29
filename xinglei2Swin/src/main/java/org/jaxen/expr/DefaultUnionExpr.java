package org.jaxen.expr;

public class DefaultUnionExpr extends DefaultBinaryExpr implements UnionExpr {
    private static final long serialVersionUID = 7629142718276852707L;

    public String getOperator() {
        return "|";
    }

    public DefaultUnionExpr(Expr expr, Expr expr2) {
        super(expr, expr2);
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[(DefaultUnionExpr): ");
        stringBuffer.append(getLHS());
        stringBuffer.append(", ");
        stringBuffer.append(getRHS());
        stringBuffer.append("]");
        return stringBuffer.toString();
    }

    public java.lang.Object evaluate(org.jaxen.Context r6) throws org.jaxen.JaxenException {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r5 = this;
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = r5.getLHS();	 Catch:{ ClassCastException -> 0x004c }
        r1 = r1.evaluate(r6);	 Catch:{ ClassCastException -> 0x004c }
        r1 = (java.util.List) r1;	 Catch:{ ClassCastException -> 0x004c }
        r2 = r5.getRHS();	 Catch:{ ClassCastException -> 0x004c }
        r2 = r2.evaluate(r6);	 Catch:{ ClassCastException -> 0x004c }
        r2 = (java.util.List) r2;	 Catch:{ ClassCastException -> 0x004c }
        r3 = new java.util.HashSet;	 Catch:{ ClassCastException -> 0x004c }
        r3.<init>();	 Catch:{ ClassCastException -> 0x004c }
        r0.addAll(r1);	 Catch:{ ClassCastException -> 0x004c }
        r3.addAll(r1);	 Catch:{ ClassCastException -> 0x004c }
        r1 = r2.iterator();	 Catch:{ ClassCastException -> 0x004c }
    L_0x0028:
        r2 = r1.hasNext();	 Catch:{ ClassCastException -> 0x004c }
        if (r2 == 0) goto L_0x003f;	 Catch:{ ClassCastException -> 0x004c }
    L_0x002e:
        r2 = r1.next();	 Catch:{ ClassCastException -> 0x004c }
        r4 = r3.contains(r2);	 Catch:{ ClassCastException -> 0x004c }
        if (r4 != 0) goto L_0x0028;	 Catch:{ ClassCastException -> 0x004c }
    L_0x0038:
        r0.add(r2);	 Catch:{ ClassCastException -> 0x004c }
        r3.add(r2);	 Catch:{ ClassCastException -> 0x004c }
        goto L_0x0028;	 Catch:{ ClassCastException -> 0x004c }
    L_0x003f:
        r1 = new org.jaxen.expr.NodeComparator;	 Catch:{ ClassCastException -> 0x004c }
        r2 = r6.getNavigator();	 Catch:{ ClassCastException -> 0x004c }
        r1.<init>(r2);	 Catch:{ ClassCastException -> 0x004c }
        java.util.Collections.sort(r0, r1);	 Catch:{ ClassCastException -> 0x004c }
        return r0;
    L_0x004c:
        r0 = new org.jaxen.XPathSyntaxException;
        r1 = r5.getText();
        r6 = r6.getPosition();
        r2 = "Unions are only allowed over node-sets";
        r0.<init>(r1, r6, r2);
        goto L_0x005d;
    L_0x005c:
        throw r0;
    L_0x005d:
        goto L_0x005c;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.expr.DefaultUnionExpr.evaluate(org.jaxen.Context):java.lang.Object");
    }
}
