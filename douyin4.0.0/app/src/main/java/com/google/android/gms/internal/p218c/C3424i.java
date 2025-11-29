package com.google.android.gms.internal.p218c;

/* renamed from: com.google.android.gms.internal.c.i */
/* loaded from: classes.dex */
public final class C3424i {

    /* renamed from: a */
    private static final AbstractC3423h f21930a;

    /* renamed from: b */
    private static final int f21931b;

    /* renamed from: com.google.android.gms.internal.c.i$a */
    /* loaded from: classes.dex */
    static final class C3425a extends AbstractC3423h {
        C3425a() {
        }

        @Override // com.google.android.gms.internal.p218c.AbstractC3423h
        /* renamed from: a */
        public final void mo20815a(Throwable th, Throwable th2) {
        }
    }

    /* renamed from: a */
    public static void m20817a(Throwable th, Throwable th2) {
        f21930a.mo20815a(th, th2);
    }

    /* renamed from: a */
    private static Integer m20818a() {
        try {
            return (Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
        } catch (Exception e) {
            System.err.println("Failed to retrieve value from android.os.Build$VERSION.SDK_INT due to the following exception.");
            e.printStackTrace(System.err);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    static {
        /*
            r0 = 1
            java.lang.Integer r1 = m20818a()     // Catch: Throwable -> 0x002c
            if (r1 == 0) goto L_0x0015
            int r2 = r1.intValue()     // Catch: Throwable -> 0x002a
            r3 = 19
            if (r2 < r3) goto L_0x0015
            com.google.android.gms.internal.c.m r2 = new com.google.android.gms.internal.c.m     // Catch: Throwable -> 0x002a
            r2.<init>()     // Catch: Throwable -> 0x002a
            goto L_0x0063
        L_0x0015:
            java.lang.String r2 = "com.google.devtools.build.android.desugar.runtime.twr_disable_mimic"
            boolean r2 = java.lang.Boolean.getBoolean(r2)     // Catch: Throwable -> 0x002a
            r2 = r2 ^ r0
            if (r2 == 0) goto L_0x0024
            com.google.android.gms.internal.c.l r2 = new com.google.android.gms.internal.c.l     // Catch: Throwable -> 0x002a
            r2.<init>()     // Catch: Throwable -> 0x002a
            goto L_0x0063
        L_0x0024:
            com.google.android.gms.internal.c.i$a r2 = new com.google.android.gms.internal.c.i$a     // Catch: Throwable -> 0x002a
            r2.<init>()     // Catch: Throwable -> 0x002a
            goto L_0x0063
        L_0x002a:
            r2 = move-exception
            goto L_0x002e
        L_0x002c:
            r2 = move-exception
            r1 = 0
        L_0x002e:
            java.io.PrintStream r3 = java.lang.System.err
            java.lang.Class<com.google.android.gms.internal.c.i$a> r4 = com.google.android.gms.internal.p218c.C3424i.C3425a.class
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
            com.google.android.gms.internal.c.i$a r2 = new com.google.android.gms.internal.c.i$a
            r2.<init>()
        L_0x0063:
            com.google.android.gms.internal.p218c.C3424i.f21930a = r2
            if (r1 != 0) goto L_0x0068
            goto L_0x006c
        L_0x0068:
            int r0 = r1.intValue()
        L_0x006c:
            com.google.android.gms.internal.p218c.C3424i.f21931b = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p218c.C3424i.<clinit>():void");
    }
}
