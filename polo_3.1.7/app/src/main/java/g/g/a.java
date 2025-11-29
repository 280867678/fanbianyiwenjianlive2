package g.g;

import g.i.b.d;
import java.lang.reflect.Method;

/* compiled from: PlatformImplementations.kt */
/* loaded from: classes2.dex */
public class a {

    /* compiled from: PlatformImplementations.kt */
    /* renamed from: g.g.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0184a {

        /* renamed from: a  reason: collision with root package name */
        public static final Method f14593a;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0043 A[LOOP:0: B:3:0x0013->B:11:0x0043, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0047 A[EDGE_INSN: B:15:0x0047->B:13:0x0047 ?: BREAK  , SYNTHETIC] */
        static {
            /*
                g.g.a$a r0 = new g.g.a$a
                r0.<init>()
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                java.lang.String r2 = "throwableClass.methods"
                g.i.b.d.a(r1, r2)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            L_0x0013:
                if (r4 >= r2) goto L_0x0046
                r5 = r1[r4]
                java.lang.String r6 = "it"
                g.i.b.d.a(r5, r6)
                java.lang.String r6 = r5.getName()
                java.lang.String r7 = "addSuppressed"
                boolean r6 = g.i.b.d.a(r6, r7)
                if (r6 == 0) goto L_0x003f
                java.lang.Class[] r6 = r5.getParameterTypes()
                java.lang.String r7 = "it.parameterTypes"
                g.i.b.d.a(r6, r7)
                java.lang.Object r6 = g.f.e.b(r6)
                java.lang.Class r6 = (java.lang.Class) r6
                boolean r6 = g.i.b.d.a(r6, r0)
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
                g.g.a.C0184a.f14593a = r5
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: g.g.a.C0184a.<clinit>():void");
        }
    }

    public void a(Throwable th, Throwable th2) {
        d.b(th, "cause");
        d.b(th2, "exception");
        Method method = C0184a.f14593a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
