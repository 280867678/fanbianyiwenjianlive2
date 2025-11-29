package p509g.p511g;

import java.lang.reflect.Method;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.g.a */
/* loaded from: classes2.dex */
public class PlatformImplementations {

    /* compiled from: PlatformImplementations.kt */
    /* renamed from: g.g.a$a */
    /* loaded from: classes2.dex */
    public static final class C6233a {

        /* renamed from: a */
        public static final Method f20873a;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[LOOP:0: B:3:0x0013->B:11:0x0043, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[EDGE_INSN: B:15:0x0047->B:13:0x0047 ?: BREAK  , SYNTHETIC] */
        static {
            /*
                g.g.a$a r0 = new g.g.a$a
                r0.<init>()
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableClass.methods"
                p509g.p514i.p516b.Intrinsics.m377a(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            L_0x0013:
                if (r4 >= r2) goto L_0x0046
                r5 = r1[r4]
                java.lang.String r6 = "it"
                p509g.p514i.p516b.Intrinsics.m377a(r5, r6)
                java.lang.String r6 = r5.getName()
                java.lang.String r7 = "addSuppressed"
                boolean r6 = p509g.p514i.p516b.Intrinsics.m378a(r6, r7)
                if (r6 == 0) goto L_0x003f
                java.lang.Class[] r6 = r5.getParameterTypes()
                java.lang.String r7 = "it.parameterTypes"
                p509g.p514i.p516b.Intrinsics.m377a(r6, r7)
                java.lang.Object r6 = p509g.p510f._Arrays.m418b(r6)
                java.lang.Class r6 = (java.lang.Class) r6
                boolean r6 = p509g.p514i.p516b.Intrinsics.m378a(r6, r0)
                if (r6 == 0) goto L_0x003f
                r6 = 1
                goto L_0x0040
            L_0x003f:
                r6 = 0
            L_0x0040:
                if (r6 == 0) goto L_0x0043
                goto L_0x0047
            L_0x0043:
                int r4 = r4 + 1
                goto L_0x0013
            L_0x0046:
                r5 = 0
            L_0x0047:
                p509g.p511g.PlatformImplementations.C6233a.f20873a = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p509g.p511g.PlatformImplementations.C6233a.<clinit>():void");
        }
    }

    /* renamed from: a */
    public void mo386a(Throwable th, Throwable th2) {
        Intrinsics.m373b(th, "cause");
        Intrinsics.m373b(th2, "exception");
        Method method = C6233a.f20873a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
