package androidx.core.os;

import android.os.Build.VERSION;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

@Deprecated
public final class TraceCompat {
    private static final String TAG = "TraceCompat";
    private static Method sAsyncTraceBeginMethod;
    private static Method sAsyncTraceEndMethod;
    private static Method sIsTagEnabledMethod;
    private static Method sTraceCounterMethod;
    private static long sTraceTagApp;

    static {
        int i = VERSION.SDK_INT;
        if (i >= 18 && i < 29) {
            try {
                sTraceTagApp = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                sIsTagEnabledMethod = Trace.class.getMethod("isTagEnabled", new Class[]{Long.TYPE});
                sAsyncTraceBeginMethod = Trace.class.getMethod("asyncTraceBegin", new Class[]{Long.TYPE, String.class, Integer.TYPE});
                sAsyncTraceEndMethod = Trace.class.getMethod("asyncTraceEnd", new Class[]{Long.TYPE, String.class, Integer.TYPE});
                sTraceCounterMethod = Trace.class.getMethod("traceCounter", new Class[]{Long.TYPE, String.class, Integer.TYPE});
            } catch (Throwable e) {
                Log.i(TAG, "Unable to initialize via reflection.", e);
            }
        }
    }

    public static boolean isEnabled() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 29;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r0 = android.os.Trace.isEnabled();
        return r0;
    L_0x000b:
        r1 = 18;
        r2 = 0;
        if (r0 < r1) goto L_0x0030;
    L_0x0010:
        r0 = sIsTagEnabledMethod;	 Catch:{ Exception -> 0x0029 }
        r1 = 0;	 Catch:{ Exception -> 0x0029 }
        r3 = 1;	 Catch:{ Exception -> 0x0029 }
        r3 = new java.lang.Object[r3];	 Catch:{ Exception -> 0x0029 }
        r4 = sTraceTagApp;	 Catch:{ Exception -> 0x0029 }
        r4 = java.lang.Long.valueOf(r4);	 Catch:{ Exception -> 0x0029 }
        r3[r2] = r4;	 Catch:{ Exception -> 0x0029 }
        r0 = r0.invoke(r1, r3);	 Catch:{ Exception -> 0x0029 }
        r0 = (java.lang.Boolean) r0;	 Catch:{ Exception -> 0x0029 }
        r0 = r0.booleanValue();	 Catch:{ Exception -> 0x0029 }
        return r0;
    L_0x0029:
        r0 = "TraceCompat";
        r1 = "Unable to invoke isTagEnabled() via reflection.";
        android.util.Log.v(r0, r1);
    L_0x0030:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.TraceCompat.isEnabled():boolean");
    }

    public static void beginSection(@NonNull String str) {
        if (VERSION.SDK_INT >= 18) {
            Trace.beginSection(str);
        }
    }

    public static void endSection() {
        if (VERSION.SDK_INT >= 18) {
            Trace.endSection();
        }
    }

    public static void beginAsyncSection(@androidx.annotation.NonNull java.lang.String r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 29;
        if (r0 < r1) goto L_0x000a;
    L_0x0006:
        android.os.Trace.beginAsyncSection(r6, r7);
        goto L_0x0032;
    L_0x000a:
        r1 = 18;
        if (r0 < r1) goto L_0x0032;
    L_0x000e:
        r0 = sAsyncTraceBeginMethod;	 Catch:{ Exception -> 0x002b }
        r1 = 0;	 Catch:{ Exception -> 0x002b }
        r2 = 3;	 Catch:{ Exception -> 0x002b }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x002b }
        r3 = 0;	 Catch:{ Exception -> 0x002b }
        r4 = sTraceTagApp;	 Catch:{ Exception -> 0x002b }
        r4 = java.lang.Long.valueOf(r4);	 Catch:{ Exception -> 0x002b }
        r2[r3] = r4;	 Catch:{ Exception -> 0x002b }
        r3 = 1;	 Catch:{ Exception -> 0x002b }
        r2[r3] = r6;	 Catch:{ Exception -> 0x002b }
        r6 = 2;	 Catch:{ Exception -> 0x002b }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ Exception -> 0x002b }
        r2[r6] = r7;	 Catch:{ Exception -> 0x002b }
        r0.invoke(r1, r2);	 Catch:{ Exception -> 0x002b }
        goto L_0x0032;
    L_0x002b:
        r6 = "TraceCompat";
        r7 = "Unable to invoke asyncTraceBegin() via reflection.";
        android.util.Log.v(r6, r7);
    L_0x0032:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.TraceCompat.beginAsyncSection(java.lang.String, int):void");
    }

    public static void endAsyncSection(@androidx.annotation.NonNull java.lang.String r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 29;
        if (r0 < r1) goto L_0x000a;
    L_0x0006:
        android.os.Trace.endAsyncSection(r6, r7);
        goto L_0x0032;
    L_0x000a:
        r1 = 18;
        if (r0 < r1) goto L_0x0032;
    L_0x000e:
        r0 = sAsyncTraceEndMethod;	 Catch:{ Exception -> 0x002b }
        r1 = 0;	 Catch:{ Exception -> 0x002b }
        r2 = 3;	 Catch:{ Exception -> 0x002b }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x002b }
        r3 = 0;	 Catch:{ Exception -> 0x002b }
        r4 = sTraceTagApp;	 Catch:{ Exception -> 0x002b }
        r4 = java.lang.Long.valueOf(r4);	 Catch:{ Exception -> 0x002b }
        r2[r3] = r4;	 Catch:{ Exception -> 0x002b }
        r3 = 1;	 Catch:{ Exception -> 0x002b }
        r2[r3] = r6;	 Catch:{ Exception -> 0x002b }
        r6 = 2;	 Catch:{ Exception -> 0x002b }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ Exception -> 0x002b }
        r2[r6] = r7;	 Catch:{ Exception -> 0x002b }
        r0.invoke(r1, r2);	 Catch:{ Exception -> 0x002b }
        goto L_0x0032;
    L_0x002b:
        r6 = "TraceCompat";
        r7 = "Unable to invoke endAsyncSection() via reflection.";
        android.util.Log.v(r6, r7);
    L_0x0032:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.TraceCompat.endAsyncSection(java.lang.String, int):void");
    }

    public static void setCounter(@androidx.annotation.NonNull java.lang.String r6, int r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r0 = android.os.Build.VERSION.SDK_INT;
        r1 = 29;
        if (r0 < r1) goto L_0x000b;
    L_0x0006:
        r0 = (long) r7;
        android.os.Trace.setCounter(r6, r0);
        goto L_0x0033;
    L_0x000b:
        r1 = 18;
        if (r0 < r1) goto L_0x0033;
    L_0x000f:
        r0 = sTraceCounterMethod;	 Catch:{ Exception -> 0x002c }
        r1 = 0;	 Catch:{ Exception -> 0x002c }
        r2 = 3;	 Catch:{ Exception -> 0x002c }
        r2 = new java.lang.Object[r2];	 Catch:{ Exception -> 0x002c }
        r3 = 0;	 Catch:{ Exception -> 0x002c }
        r4 = sTraceTagApp;	 Catch:{ Exception -> 0x002c }
        r4 = java.lang.Long.valueOf(r4);	 Catch:{ Exception -> 0x002c }
        r2[r3] = r4;	 Catch:{ Exception -> 0x002c }
        r3 = 1;	 Catch:{ Exception -> 0x002c }
        r2[r3] = r6;	 Catch:{ Exception -> 0x002c }
        r6 = 2;	 Catch:{ Exception -> 0x002c }
        r7 = java.lang.Integer.valueOf(r7);	 Catch:{ Exception -> 0x002c }
        r2[r6] = r7;	 Catch:{ Exception -> 0x002c }
        r0.invoke(r1, r2);	 Catch:{ Exception -> 0x002c }
        goto L_0x0033;
    L_0x002c:
        r6 = "TraceCompat";
        r7 = "Unable to invoke traceCounter() via reflection.";
        android.util.Log.v(r6, r7);
    L_0x0033:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.os.TraceCompat.setCounter(java.lang.String, int):void");
    }

    private TraceCompat() {
    }
}
