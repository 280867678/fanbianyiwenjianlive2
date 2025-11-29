package c.c.a.a.d.c;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static final h f2718a;

    /* renamed from: b  reason: collision with root package name */
    private static final int f2719b;

    /* loaded from: classes.dex */
    static final class a extends h {
        a() {
        }

        @Override // c.c.a.a.d.c.h
        public final void a(Throwable th, Throwable th2) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    static {
        /*
            r0 = 1
            java.lang.Integer r1 = a()     // Catch: all -> 0x002c
            if (r1 == 0) goto L_0x0015
            int r2 = r1.intValue()     // Catch: all -> 0x002a
            r3 = 19
            if (r2 < r3) goto L_0x0015
            c.c.a.a.d.c.m r2 = new c.c.a.a.d.c.m     // Catch: all -> 0x002a
            r2.<init>()     // Catch: all -> 0x002a
            goto L_0x0063
        L_0x0015:
            java.lang.String r2 = "com.google.devtools.build.android.desugar.runtime.twr_disable_mimic"
            boolean r2 = java.lang.Boolean.getBoolean(r2)     // Catch: all -> 0x002a
            r2 = r2 ^ r0
            if (r2 == 0) goto L_0x0024
            c.c.a.a.d.c.l r2 = new c.c.a.a.d.c.l     // Catch: all -> 0x002a
            r2.<init>()     // Catch: all -> 0x002a
            goto L_0x0063
        L_0x0024:
            c.c.a.a.d.c.i$a r2 = new c.c.a.a.d.c.i$a     // Catch: all -> 0x002a
            r2.<init>()     // Catch: all -> 0x002a
            goto L_0x0063
        L_0x002a:
            r2 = move-exception
            goto L_0x002e
        L_0x002c:
            r2 = move-exception
            r1 = 0
        L_0x002e:
            java.io.PrintStream r3 = java.lang.System.err
            java.lang.Class<c.c.a.a.d.c.i$a> r4 = c.c.a.a.d.c.i.a.class
            java.lang.String r4 = r4.getName()
            java.lang.String r5 = java.lang.String.valueOf(r4)
            int r5 = r5.length()
            int r5 = r5 + 133
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r5)
            java.lang.String r5 = "An error has occurred when initializing the try-with-resources desuguring strategy. The default strategy "
            r6.append(r5)
            r6.append(r4)
            java.lang.String r4 = "will be used. The error is: "
            r6.append(r4)
            java.lang.String r4 = r6.toString()
            r3.println(r4)
            java.io.PrintStream r3 = java.lang.System.err
            r2.printStackTrace(r3)
            c.c.a.a.d.c.i$a r2 = new c.c.a.a.d.c.i$a
            r2.<init>()
        L_0x0063:
            c.c.a.a.d.c.i.f2718a = r2
            if (r1 != 0) goto L_0x0068
            goto L_0x006c
        L_0x0068:
            int r0 = r1.intValue()
        L_0x006c:
            c.c.a.a.d.c.i.f2719b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c.c.a.a.d.c.i.<clinit>():void");
    }

    public static void a(Throwable th, Throwable th2) {
        f2718a.a(th, th2);
    }

    private static Integer a() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(System.err);
            return null;
        }
    }
}
