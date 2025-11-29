package com.huawei.updatesdk.p353a.p354a.p359c;

import com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* renamed from: com.huawei.updatesdk.a.a.c.d */
/* loaded from: classes.dex */
public abstract class AbstractC3500d {
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0084, code lost:
        if (r0 == null) goto L_0x0087;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.FileInputStream] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String m7706a(java.lang.String r8, java.lang.String r9) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r1 = 0
            if (r0 == 0) goto L_0x0008
            return r1
        L_0x0008:
            java.security.MessageDigest r9 = java.security.MessageDigest.getInstance(r9)     // Catch: all -> 0x0048, IndexOutOfBoundsException -> 0x004b, IllegalArgumentException -> 0x0057, IOException -> 0x0063, FileNotFoundException -> 0x006f, NoSuchAlgorithmException -> 0x007b
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: all -> 0x0048, IndexOutOfBoundsException -> 0x004b, IllegalArgumentException -> 0x0057, IOException -> 0x0063, FileNotFoundException -> 0x006f, NoSuchAlgorithmException -> 0x007b
            r0.<init>(r8)     // Catch: all -> 0x0048, IndexOutOfBoundsException -> 0x004b, IllegalArgumentException -> 0x0057, IOException -> 0x0063, FileNotFoundException -> 0x006f, NoSuchAlgorithmException -> 0x007b
            r8 = 1024(0x400, float:1.435E-42)
            byte[] r8 = new byte[r8]     // Catch: IndexOutOfBoundsException -> 0x003e, IllegalArgumentException -> 0x0040, IOException -> 0x0042, FileNotFoundException -> 0x0044, NoSuchAlgorithmException -> 0x0046, all -> 0x0088
            r2 = 0
            r4 = r2
        L_0x0018:
            int r6 = r0.read(r8)     // Catch: IndexOutOfBoundsException -> 0x003e, IllegalArgumentException -> 0x0040, IOException -> 0x0042, FileNotFoundException -> 0x0044, NoSuchAlgorithmException -> 0x0046, all -> 0x0088
            r7 = -1
            if (r6 == r7) goto L_0x0026
            r7 = 0
            r9.update(r8, r7, r6)     // Catch: IndexOutOfBoundsException -> 0x003e, IllegalArgumentException -> 0x0040, IOException -> 0x0042, FileNotFoundException -> 0x0044, NoSuchAlgorithmException -> 0x0046, all -> 0x0088
            long r6 = (long) r6     // Catch: IndexOutOfBoundsException -> 0x003e, IllegalArgumentException -> 0x0040, IOException -> 0x0042, FileNotFoundException -> 0x0044, NoSuchAlgorithmException -> 0x0046, all -> 0x0088
            long r4 = r4 + r6
            goto L_0x0018
        L_0x0026:
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 <= 0) goto L_0x0032
            byte[] r8 = r9.digest()     // Catch: IndexOutOfBoundsException -> 0x003e, IllegalArgumentException -> 0x0040, IOException -> 0x0042, FileNotFoundException -> 0x0044, NoSuchAlgorithmException -> 0x0046, all -> 0x0088
            java.lang.String r1 = com.huawei.updatesdk.p353a.p354a.p359c.C3490b.m7742a(r8)     // Catch: IndexOutOfBoundsException -> 0x003e, IllegalArgumentException -> 0x0040, IOException -> 0x0042, FileNotFoundException -> 0x0044, NoSuchAlgorithmException -> 0x0046, all -> 0x0088
        L_0x0032:
            r0.close()     // Catch: IOException -> 0x0036
            goto L_0x0087
        L_0x0036:
            java.lang.String r8 = "FileUtil"
            java.lang.String r9 = "Close FileInputStream failed!"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r8, r9)
            goto L_0x0087
        L_0x003e:
            r8 = move-exception
            goto L_0x004d
        L_0x0040:
            r8 = move-exception
            goto L_0x0059
        L_0x0042:
            r8 = move-exception
            goto L_0x0065
        L_0x0044:
            r8 = move-exception
            goto L_0x0071
        L_0x0046:
            r8 = move-exception
            goto L_0x007d
        L_0x0048:
            r8 = move-exception
            r0 = r1
            goto L_0x0089
        L_0x004b:
            r8 = move-exception
            r0 = r1
        L_0x004d:
            java.lang.String r9 = "FileUtil"
            java.lang.String r2 = "getFileHashData IndexOutOfBoundsException"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r9, r2, r8)     // Catch: all -> 0x0088
            if (r0 == 0) goto L_0x0087
            goto L_0x0032
        L_0x0057:
            r8 = move-exception
            r0 = r1
        L_0x0059:
            java.lang.String r9 = "FileUtil"
            java.lang.String r2 = "getFileHashData IllegalArgumentException"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r9, r2, r8)     // Catch: all -> 0x0088
            if (r0 == 0) goto L_0x0087
            goto L_0x0032
        L_0x0063:
            r8 = move-exception
            r0 = r1
        L_0x0065:
            java.lang.String r9 = "FileUtil"
            java.lang.String r2 = "getFileHashData IOException"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r9, r2, r8)     // Catch: all -> 0x0088
            if (r0 == 0) goto L_0x0087
            goto L_0x0032
        L_0x006f:
            r8 = move-exception
            r0 = r1
        L_0x0071:
            java.lang.String r9 = "FileUtil"
            java.lang.String r2 = "getFileHashData FileNotFoundException"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r9, r2, r8)     // Catch: all -> 0x0088
            if (r0 == 0) goto L_0x0087
            goto L_0x0032
        L_0x007b:
            r8 = move-exception
            r0 = r1
        L_0x007d:
            java.lang.String r9 = "FileUtil"
            java.lang.String r2 = "getFileHashData NoSuchAlgorithmException"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7780a(r9, r2, r8)     // Catch: all -> 0x0088
            if (r0 == 0) goto L_0x0087
            goto L_0x0032
        L_0x0087:
            return r1
        L_0x0088:
            r8 = move-exception
        L_0x0089:
            if (r0 == 0) goto L_0x0096
            r0.close()     // Catch: IOException -> 0x008f
            goto L_0x0096
        L_0x008f:
            java.lang.String r9 = "FileUtil"
            java.lang.String r0 = "Close FileInputStream failed!"
            com.huawei.updatesdk.p353a.p354a.p356b.p357a.p358a.C3484a.m7777d(r9, r0)
        L_0x0096:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.p353a.p354a.p359c.AbstractC3500d.m7706a(java.lang.String, java.lang.String):java.lang.String");
    }

    /* renamed from: a */
    public static void m7708a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                C3484a.m7780a("FileUtil", "Closeable exception", e);
            }
        }
    }

    /* renamed from: a */
    public static boolean m7707a(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null && listFiles.length > 0) {
            for (File file2 : listFiles) {
                m7707a(file2);
            }
        }
        return file.delete();
    }
}
