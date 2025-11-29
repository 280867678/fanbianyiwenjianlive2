package com.google.android.exoplayer2.util;

import java.lang.reflect.Method;

/* renamed from: com.google.android.exoplayer2.util.bv */
/* loaded from: classes5.dex */
public class C1263bv {

    /* renamed from: com.google.android.exoplayer2.util.bv$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public static final Method OooO00o;

        /* JADX WARN: Removed duplicated region for block: B:12:0x003e A[LOOP:0: B:3:0x000e->B:12:0x003e, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0042 A[EDGE_INSN: B:21:0x0042->B:14:0x0042 ?: BREAK  , SYNTHETIC] */
        static {
            /*
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableMethods"
                com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            Le:
                java.lang.String r5 = "it"
                if (r4 >= r2) goto L41
                r6 = r1[r4]
                com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r6, r5)
                java.lang.String r7 = r6.getName()
                java.lang.String r8 = "addSuppressed"
                boolean r7 = com.google.android.exoplayer2.util.C1907tw.OooO00o(r7, r8)
                if (r7 == 0) goto L3a
                java.lang.Class[] r7 = r6.getParameterTypes()
                java.lang.String r8 = "it.parameterTypes"
                com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r7, r8)
                java.lang.Object r7 = com.google.android.exoplayer2.util.C1406ft.OooO0oo(r7)
                java.lang.Class r7 = (java.lang.Class) r7
                boolean r7 = com.google.android.exoplayer2.util.C1907tw.OooO00o(r7, r0)
                if (r7 == 0) goto L3a
                r7 = 1
                goto L3b
            L3a:
                r7 = 0
            L3b:
                if (r7 == 0) goto L3e
                goto L42
            L3e:
                int r4 = r4 + 1
                goto Le
            L41:
                r6 = 0
            L42:
                com.google.android.exoplayer2.util.C1263bv.OooO00o.OooO00o = r6
                int r0 = r1.length
            L45:
                if (r3 >= r0) goto L5c
                r2 = r1[r3]
                com.google.android.exoplayer2.util.C1907tw.OooO0Oo(r2, r5)
                java.lang.String r2 = r2.getName()
                java.lang.String r4 = "getSuppressed"
                boolean r2 = com.google.android.exoplayer2.util.C1907tw.OooO00o(r2, r4)
                if (r2 == 0) goto L59
                goto L5c
            L59:
                int r3 = r3 + 1
                goto L45
            L5c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C1263bv.OooO00o.<clinit>():void");
        }
    }

    public void OooO00o(Throwable th, Throwable th2) {
        C1907tw.OooO0o0(th, "cause");
        C1907tw.OooO0o0(th2, "exception");
        Method method = OooO00o.OooO00o;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public AbstractC1302cx OooO0O0() {
        return new C1265bx();
    }
}
