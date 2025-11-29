package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;

public class NumberFunction implements Function {
    private static final Double NaN = new Double(Double.NaN);

    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 1) {
            return evaluate(list.get(0), context.getNavigator());
        }
        if (list.size() == null) {
            return evaluate(context.getNodeSet(), context.getNavigator());
        }
        throw new FunctionCallException("number() takes at most one argument.");
    }

    public static java.lang.Double evaluate(java.lang.Object r2, org.jaxen.Navigator r3) {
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
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r0 = r2 instanceof java.lang.Double;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r2 = (java.lang.Double) r2;
        return r2;
    L_0x0007:
        r0 = r2 instanceof java.lang.String;
        if (r0 == 0) goto L_0x0016;
    L_0x000b:
        r2 = (java.lang.String) r2;
        r3 = new java.lang.Double;	 Catch:{ NumberFormatException -> 0x0013 }
        r3.<init>(r2);	 Catch:{ NumberFormatException -> 0x0013 }
        return r3;
    L_0x0013:
        r2 = NaN;
        return r2;
    L_0x0016:
        r0 = r2 instanceof java.util.List;
        if (r0 != 0) goto L_0x0050;
    L_0x001a:
        r0 = r2 instanceof java.util.Iterator;
        if (r0 == 0) goto L_0x001f;
    L_0x001e:
        goto L_0x0050;
    L_0x001f:
        r0 = r3.isElement(r2);
        if (r0 != 0) goto L_0x0047;
    L_0x0025:
        r0 = r3.isAttribute(r2);
        if (r0 == 0) goto L_0x002c;
    L_0x002b:
        goto L_0x0047;
    L_0x002c:
        r3 = r2 instanceof java.lang.Boolean;
        if (r3 == 0) goto L_0x0044;
    L_0x0030:
        r3 = java.lang.Boolean.TRUE;
        if (r2 != r3) goto L_0x003c;
    L_0x0034:
        r2 = new java.lang.Double;
        r0 = 4607182418800017408; // 0x3ff0000000000000 float:0.0 double:1.0;
        r2.<init>(r0);
        return r2;
    L_0x003c:
        r2 = new java.lang.Double;
        r0 = 0;
        r2.<init>(r0);
        return r2;
    L_0x0044:
        r2 = NaN;
        return r2;
    L_0x0047:
        r2 = org.jaxen.function.StringFunction.evaluate(r2, r3);
        r2 = evaluate(r2, r3);
        return r2;
    L_0x0050:
        r2 = org.jaxen.function.StringFunction.evaluate(r2, r3);
        r2 = evaluate(r2, r3);
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.function.NumberFunction.evaluate(java.lang.Object, org.jaxen.Navigator):java.lang.Double");
    }

    public static boolean isNaN(double d) {
        return Double.isNaN(d);
    }

    public static boolean isNaN(Double d) {
        return d.equals(NaN);
    }
}
