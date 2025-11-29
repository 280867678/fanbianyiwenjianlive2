package org.jaxen.function;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.CharCompanionObject;
import org.jaxen.Context;
import org.jaxen.Function;
import org.jaxen.FunctionCallException;
import org.jaxen.Navigator;

public class TranslateFunction implements Function {
    private static boolean isHighSurrogate(char c) {
        return c >= '?' && c <= CharCompanionObject.MAX_HIGH_SURROGATE;
    }

    private static boolean isLowSurrogate(char c) {
        return c >= CharCompanionObject.MIN_LOW_SURROGATE && c <= '?';
    }

    public Object call(Context context, List list) throws FunctionCallException {
        if (list.size() == 3) {
            return evaluate(list.get(0), list.get(1), list.get(2), context.getNavigator());
        }
        throw new FunctionCallException("translate() requires three arguments.");
    }

    public static String evaluate(Object obj, Object obj2, Object obj3, Navigator navigator) throws FunctionCallException {
        obj = StringFunction.evaluate(obj, navigator);
        obj2 = StringFunction.evaluate(obj2, navigator);
        obj3 = StringFunction.evaluate(obj3, navigator);
        navigator = new HashMap();
        obj2 = toUnicodeCharacters(obj2);
        obj3 = toUnicodeCharacters(obj3);
        int length = obj2.length;
        int length2 = obj3.length;
        for (int i = 0; i < length; i++) {
            Object obj4 = obj2[i];
            if (!navigator.containsKey(obj4)) {
                if (i < length2) {
                    navigator.put(obj4, obj3[i]);
                } else {
                    navigator.put(obj4, null);
                }
            }
        }
        obj2 = new StringBuffer(obj.length());
        for (String str : toUnicodeCharacters(obj)) {
            String str2;
            if (navigator.containsKey(str2)) {
                str2 = (String) navigator.get(str2);
                if (str2 != null) {
                    obj2.append(str2);
                }
            } else {
                obj2.append(str2);
            }
        }
        return obj2.toString();
    }

    private static java.lang.String[] toUnicodeCharacters(java.lang.String r7) throws org.jaxen.FunctionCallException {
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
        r0 = r7.length();
        r0 = new java.lang.String[r0];
        r1 = 0;
        r2 = 0;
        r3 = 0;
    L_0x0009:
        r4 = r7.length();
        if (r2 >= r4) goto L_0x005f;
    L_0x000f:
        r4 = r7.charAt(r2);
        r5 = isHighSurrogate(r4);
        if (r5 == 0) goto L_0x0050;
    L_0x0019:
        r2 = r2 + 1;
        r5 = r7.charAt(r2);	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r6 = isLowSurrogate(r5);	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        if (r6 == 0) goto L_0x0040;	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
    L_0x0025:
        r6 = new java.lang.StringBuffer;	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r6.<init>();	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r6.append(r4);	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r4 = "";	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r6.append(r4);	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r6.append(r5);	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r4 = r6.toString();	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r4 = r4.intern();	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r0[r3] = r4;	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        goto L_0x005a;	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
    L_0x0040:
        r7 = new org.jaxen.FunctionCallException;	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r0 = "Mismatched surrogate pair in translate function";	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        r7.<init>(r0);	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
        throw r7;	 Catch:{ StringIndexOutOfBoundsException -> 0x0048 }
    L_0x0048:
        r7 = new org.jaxen.FunctionCallException;
        r0 = "High surrogate without low surrogate at end of string passed to translate function";
        r7.<init>(r0);
        throw r7;
    L_0x0050:
        r4 = java.lang.String.valueOf(r4);
        r4 = r4.intern();
        r0[r3] = r4;
    L_0x005a:
        r3 = r3 + 1;
        r2 = r2 + 1;
        goto L_0x0009;
    L_0x005f:
        r7 = r0.length;
        if (r3 != r7) goto L_0x0063;
    L_0x0062:
        return r0;
    L_0x0063:
        r7 = new java.lang.String[r3];
        java.lang.System.arraycopy(r0, r1, r7, r1, r3);
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jaxen.function.TranslateFunction.toUnicodeCharacters(java.lang.String):java.lang.String[]");
    }
}
