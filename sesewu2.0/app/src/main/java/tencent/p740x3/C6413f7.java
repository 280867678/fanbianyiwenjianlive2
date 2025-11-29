package tencent.p740x3;

import java.io.File;

/* renamed from: tencent.x3.f7 */
/* loaded from: classes.dex */
public final class C6413f7<T> {

    /* renamed from: a */
    public final File f24235a;

    /* renamed from: b */
    public final AbstractC6380d2<T> f24236b;

    public C6413f7(File file, String str, int i, AbstractC6418g2<T> g2Var) {
        this.f24235a = file;
        this.f24236b = new C6347b2(new C6405f2(str, i, g2Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0039  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T m1604a() {
        /*
            r4 = this;
            java.io.File r0 = r4.f24235a
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            boolean r0 = r0.exists()
            if (r0 != 0) goto L12
            java.io.File r0 = r4.f24235a
            r0.getName()
            return r1
        L12:
            r0 = 0
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            java.io.File r3 = r4.f24235a     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2b
            tencent.x3.d2<T> r3 = r4.f24236b     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L27
            java.lang.Object r1 = r3.mo1467b(r2)     // Catch: java.lang.Throwable -> L24 java.lang.Exception -> L27
        L20:
            tencent.p676v1.C5708a.m2891i(r2)
            goto L37
        L24:
            r0 = move-exception
            r1 = r2
            goto L44
        L27:
            r0 = move-exception
            goto L2d
        L29:
            r0 = move-exception
            goto L44
        L2b:
            r0 = move-exception
            r2 = r1
        L2d:
            java.io.File r3 = r4.f24235a     // Catch: java.lang.Throwable -> L24
            r3.getName()     // Catch: java.lang.Throwable -> L24
            android.util.Log.getStackTraceString(r0)     // Catch: java.lang.Throwable -> L24
            r0 = 1
            goto L20
        L37:
            if (r0 == 0) goto L43
            java.io.File r0 = r4.f24235a
            r0.getName()
            java.io.File r0 = r4.f24235a
            r0.delete()
        L43:
            return r1
        L44:
            tencent.p676v1.C5708a.m2891i(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6413f7.m1604a():java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1603b(T r4) {
        /*
            r3 = this;
            r0 = 0
            java.io.File r1 = r3.f24235a     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            boolean r1 = tencent.p740x3.C6462j2.m1585a(r1)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            if (r1 == 0) goto L1f
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            java.io.File r2 = r3.f24235a     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            tencent.x3.d2<T> r0 = r3.f24236b     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            r0.mo1468a(r1, r4)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            tencent.p676v1.C5708a.m2891i(r1)
            r4 = 0
            goto L36
        L1a:
            r4 = move-exception
            goto L44
        L1c:
            r4 = move-exception
            r0 = r1
            goto L2a
        L1f:
            java.io.IOException r4 = new java.io.IOException     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            java.lang.String r1 = "Cannot create parent directory!"
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
            throw r4     // Catch: java.lang.Throwable -> L27 java.lang.Exception -> L29
        L27:
            r4 = move-exception
            goto L43
        L29:
            r4 = move-exception
        L2a:
            java.io.File r1 = r3.f24235a     // Catch: java.lang.Throwable -> L27
            r1.getName()     // Catch: java.lang.Throwable -> L27
            android.util.Log.getStackTraceString(r4)     // Catch: java.lang.Throwable -> L27
            r4 = 1
            tencent.p676v1.C5708a.m2891i(r0)
        L36:
            if (r4 == 0) goto L42
            java.io.File r4 = r3.f24235a
            r4.getName()
            java.io.File r4 = r3.f24235a
            r4.delete()
        L42:
            return
        L43:
            r1 = r0
        L44:
            tencent.p676v1.C5708a.m2891i(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6413f7.m1603b(java.lang.Object):void");
    }

    /* renamed from: c */
    public final boolean m1602c() {
        File file = this.f24235a;
        if (file == null) {
            return false;
        }
        return file.delete();
    }
}
