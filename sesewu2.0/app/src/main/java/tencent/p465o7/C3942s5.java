package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.o7.s5 */
/* loaded from: classes.dex */
public final class C3942s5 {

    /* renamed from: a */
    public static volatile AbstractC3733e6 f16062a = C3718d6.f15601a;

    /* renamed from: b */
    public static final Object f16063b = new Object();

    /* JADX WARN: Can't wrap try/catch for region: R(11:17|(1:19)(8:20|(1:22)(1:23)|24|(2:26|(1:28))|34|35|36|37)|29|42|30|31|(1:33)|34|35|36|37) */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m5728a(android.content.Context r5, android.net.Uri r6) {
        /*
            java.lang.String r6 = r6.getAuthority()
            java.lang.String r0 = "com.google.android.gms.phenotype"
            boolean r0 = r0.equals(r6)
            r1 = 0
            if (r0 != 0) goto L1d
            java.lang.String r5 = "PhenotypeClientHelper"
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r0 = " is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."
            java.lang.String r6 = r6.concat(r0)
            android.util.Log.e(r5, r6)
            return r1
        L1d:
            tencent.o7.e6 r6 = tencent.p465o7.C3942s5.f16062a
            boolean r6 = r6.mo6192b()
            if (r6 == 0) goto L32
            tencent.o7.e6 r5 = tencent.p465o7.C3942s5.f16062a
            java.lang.Object r5 = r5.mo6193a()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        L32:
            java.lang.Object r6 = tencent.p465o7.C3942s5.f16063b
            monitor-enter(r6)
            tencent.o7.e6 r0 = tencent.p465o7.C3942s5.f16062a     // Catch: java.lang.Throwable -> La3
            boolean r0 = r0.mo6192b()     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L4b
            tencent.o7.e6 r5 = tencent.p465o7.C3942s5.f16062a     // Catch: java.lang.Throwable -> La3
            java.lang.Object r5 = r5.mo6193a()     // Catch: java.lang.Throwable -> La3
            java.lang.Boolean r5 = (java.lang.Boolean) r5     // Catch: java.lang.Throwable -> La3
            boolean r5 = r5.booleanValue()     // Catch: java.lang.Throwable -> La3
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La3
            return r5
        L4b:
            java.lang.String r0 = "com.google.android.gms"
            java.lang.String r2 = r5.getPackageName()     // Catch: java.lang.Throwable -> La3
            boolean r0 = r0.equals(r2)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L58
            goto L79
        L58:
            android.content.pm.PackageManager r0 = r5.getPackageManager()     // Catch: java.lang.Throwable -> La3
            java.lang.String r2 = "com.google.android.gms.phenotype"
            int r3 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> La3
            r4 = 29
            if (r3 >= r4) goto L66
            r3 = r1
            goto L68
        L66:
            r3 = 268435456(0x10000000, float:2.5243549E-29)
        L68:
            android.content.pm.ProviderInfo r0 = r0.resolveContentProvider(r2, r3)     // Catch: java.lang.Throwable -> La3
            if (r0 == 0) goto L8a
            java.lang.String r2 = "com.google.android.gms"
            java.lang.String r0 = r0.packageName     // Catch: java.lang.Throwable -> La3
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Throwable -> La3
            if (r0 != 0) goto L79
            goto L8a
        L79:
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: java.lang.Throwable -> La3
            java.lang.String r0 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r0, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L8a java.lang.Throwable -> La3
            int r5 = r5.flags     // Catch: java.lang.Throwable -> La3
            r5 = r5 & 129(0x81, float:1.81E-43)
            if (r5 == 0) goto L8a
            r1 = 1
        L8a:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> La3
            tencent.o7.f6 r0 = new tencent.o7.f6     // Catch: java.lang.Throwable -> La3
            r0.<init>(r5)     // Catch: java.lang.Throwable -> La3
            tencent.p465o7.C3942s5.f16062a = r0     // Catch: java.lang.Throwable -> La3
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La3
            tencent.o7.e6 r5 = tencent.p465o7.C3942s5.f16062a
            java.lang.Object r5 = r5.mo6193a()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            return r5
        La3:
            r5 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La3
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C3942s5.m5728a(android.content.Context, android.net.Uri):boolean");
    }
}
