package tencent.p740x3;

import java.io.File;

/* renamed from: tencent.x3.j2 */
/* loaded from: classes.dex */
public final class C6462j2 {
    /* renamed from: a */
    public static boolean m1585a(File file) {
        if (file == null || file.getAbsoluteFile() == null) {
            return false;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.mkdirs() || parentFile.isDirectory()) {
            return true;
        }
        "Unable to create persistent dir: ".concat(String.valueOf(parentFile));
        return false;
    }

    /* renamed from: b */
    public static boolean m1584b(File file) {
        if (!file.isDirectory()) {
            return false;
        }
        for (String str : file.list()) {
            if (!m1584b(new File(file, str))) {
                return false;
            }
        }
        return file.delete();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0041 A[RETURN] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m1583c(java.io.File r6) {
        /*
            r0 = 0
            if (r6 == 0) goto L47
            boolean r1 = r6.exists()
            if (r1 != 0) goto La
            goto L47
        La:
            r6.getAbsolutePath()
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L31
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L31
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2f
            r6.<init>()     // Catch: java.lang.Throwable -> L2f
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2f
        L1b:
            int r3 = r1.read(r2)     // Catch: java.lang.Throwable -> L2f
            if (r3 <= 0) goto L2b
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Throwable -> L2f
            r5 = 0
            r4.<init>(r2, r5, r3)     // Catch: java.lang.Throwable -> L2f
            r6.append(r4)     // Catch: java.lang.Throwable -> L2f
            goto L1b
        L2b:
            tencent.p676v1.C5708a.m2891i(r1)
            goto L3a
        L2f:
            r6 = move-exception
            goto L33
        L31:
            r6 = move-exception
            r1 = r0
        L33:
            android.util.Log.getStackTraceString(r6)     // Catch: java.lang.Throwable -> L42
            tencent.p676v1.C5708a.m2891i(r1)
            r6 = r0
        L3a:
            if (r6 == 0) goto L41
            java.lang.String r6 = r6.toString()
            return r6
        L41:
            return r0
        L42:
            r6 = move-exception
            tencent.p676v1.C5708a.m2891i(r1)
            throw r6
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p740x3.C6462j2.m1583c(java.io.File):java.lang.String");
    }
}
