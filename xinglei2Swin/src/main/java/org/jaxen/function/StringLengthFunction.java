package org.jaxen.function;

import java.util.List;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;

public class StringLengthFunction implements Function {
    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 0) {
            return evaluate(context.getNodeSet(), context.getNavigator());
        }
        if (list.size() == 1) {
            return evaluate(list.get(0), context.getNavigator());
        }
        throw new FunctionCallException("string-length() requires one argument.");
    }

    public static java.lang.Double evaluate(java.lang.Object r5, org.jaxen.Navigator r6) throws org.jaxen.FunctionCallException {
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
        r0 = "Bad surrogate pair in string ";
        r5 = org.jaxen.function.StringFunction.evaluate(r5, r6);
        r6 = r5.toCharArray();
        r1 = 0;
        r2 = 0;
    L_0x000c:
        r3 = r6.length;
        if (r1 >= r3) goto L_0x0054;
    L_0x000f:
        r3 = r6[r1];
        r2 = r2 + 1;
        r4 = 55296; // 0xd800 float:7.7486E-41 double:2.732E-319;
        if (r3 < r4) goto L_0x0051;
    L_0x0018:
        r1 = r1 + 1;
        r3 = r6[r1];	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        r4 = 56320; // 0xdc00 float:7.8921E-41 double:2.7826E-319;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        if (r3 < r4) goto L_0x0027;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
    L_0x0021:
        r4 = 57343; // 0xdfff float:8.0355E-41 double:2.8331E-319;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        if (r3 > r4) goto L_0x0027;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
    L_0x0026:
        goto L_0x0051;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
    L_0x0027:
        r6 = new org.jaxen.FunctionCallException;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        r1 = new java.lang.StringBuffer;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        r1.<init>();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        r1.append(r0);	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        r1.append(r5);	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        r1 = r1.toString();	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        r6.<init>(r1);	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
        throw r6;	 Catch:{ ArrayIndexOutOfBoundsException -> 0x003c }
    L_0x003c:
        r6 = new org.jaxen.FunctionCallException;
        r1 = new java.lang.StringBuffer;
        r1.<init>();
        r1.append(r0);
        r1.append(r5);
        r5 = r1.toString();
        r6.<init>(r5);
        throw r6;
    L_0x0051:
        r1 = r1 + 1;
        goto L_0x000c;
    L_0x0054:
        r5 = new java.lang.Double;
        r0 = (double) r2;
        r5.<init>(r0);
        return r5;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.function.StringLengthFunction.evaluate(java.lang.Object, org.jaxen.Navigator):java.lang.Double");
    }
}
