package com.alipay.sdk.packet;

import com.alipay.sdk.cons.a;
import com.alipay.sdk.encrypt.e;
import com.alipay.sdk.encrypt.f;
import com.alipay.sdk.util.n;
import java.util.Locale;

/* loaded from: classes.dex */
public final class c {
    private boolean a;
    private String b = n.a(24);

    public c(boolean z) {
        this.a = z;
    }

    public d a(b bVar, boolean z, String str) {
        byte[] bArr;
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.a().getBytes();
        byte[] bytes2 = bVar.b().getBytes();
        if (z) {
            try {
                bytes2 = com.alipay.sdk.encrypt.c.a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        if (this.a) {
            bArr = a(bytes, a(this.b, a.e), a(this.b, bytes2, str));
        } else {
            bArr = a(bytes, bytes2);
        }
        return new d(z, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.sdk.packet.b a(com.alipay.sdk.packet.d r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 0
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: all -> 0x005e, Exception -> 0x0061
            byte[] r2 = r6.b()     // Catch: all -> 0x005e, Exception -> 0x0061
            r1.<init>(r2)     // Catch: all -> 0x005e, Exception -> 0x0061
            r2 = 5
            byte[] r3 = new byte[r2]     // Catch: Exception -> 0x005b, all -> 0x0078
            r1.read(r3)     // Catch: Exception -> 0x005b, all -> 0x0078
            java.lang.String r4 = new java.lang.String     // Catch: Exception -> 0x005b, all -> 0x0078
            r4.<init>(r3)     // Catch: Exception -> 0x005b, all -> 0x0078
            int r3 = a(r4)     // Catch: Exception -> 0x005b, all -> 0x0078
            byte[] r3 = new byte[r3]     // Catch: Exception -> 0x005b, all -> 0x0078
            r1.read(r3)     // Catch: Exception -> 0x005b, all -> 0x0078
            java.lang.String r4 = new java.lang.String     // Catch: Exception -> 0x005b, all -> 0x0078
            r4.<init>(r3)     // Catch: Exception -> 0x005b, all -> 0x0078
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0059, all -> 0x0078
            r1.read(r2)     // Catch: Exception -> 0x0059, all -> 0x0078
            java.lang.String r3 = new java.lang.String     // Catch: Exception -> 0x0059, all -> 0x0078
            r3.<init>(r2)     // Catch: Exception -> 0x0059, all -> 0x0078
            int r2 = a(r3)     // Catch: Exception -> 0x0059, all -> 0x0078
            if (r2 <= 0) goto L_0x0052
            byte[] r2 = new byte[r2]     // Catch: Exception -> 0x0059, all -> 0x0078
            r1.read(r2)     // Catch: Exception -> 0x0059, all -> 0x0078
            boolean r3 = r5.a     // Catch: Exception -> 0x0059, all -> 0x0078
            if (r3 == 0) goto L_0x0042
            java.lang.String r3 = r5.b     // Catch: Exception -> 0x0059, all -> 0x0078
            byte[] r2 = b(r3, r2, r7)     // Catch: Exception -> 0x0059, all -> 0x0078
        L_0x0042:
            boolean r6 = r6.a()     // Catch: Exception -> 0x0059, all -> 0x0078
            if (r6 == 0) goto L_0x004c
            byte[] r2 = com.alipay.sdk.encrypt.c.b(r2)     // Catch: Exception -> 0x0059, all -> 0x0078
        L_0x004c:
            java.lang.String r6 = new java.lang.String     // Catch: Exception -> 0x0059, all -> 0x0078
            r6.<init>(r2)     // Catch: Exception -> 0x0059, all -> 0x0078
            goto L_0x0053
        L_0x0052:
            r6 = r0
        L_0x0053:
            r1.close()     // Catch: Exception -> 0x0057
            goto L_0x006d
        L_0x0057:
            goto L_0x006d
        L_0x0059:
            r6 = move-exception
            goto L_0x0064
        L_0x005b:
            r6 = move-exception
            r4 = r0
            goto L_0x0064
        L_0x005e:
            r6 = move-exception
            r1 = r0
            goto L_0x0079
        L_0x0061:
            r6 = move-exception
            r1 = r0
            r4 = r1
        L_0x0064:
            com.alipay.sdk.util.c.a(r6)     // Catch: all -> 0x0078
            if (r1 == 0) goto L_0x006c
            r1.close()     // Catch: Exception -> 0x006c
        L_0x006c:
            r6 = r0
        L_0x006d:
            if (r4 != 0) goto L_0x0072
            if (r6 != 0) goto L_0x0072
            return r0
        L_0x0072:
            com.alipay.sdk.packet.b r7 = new com.alipay.sdk.packet.b
            r7.<init>(r4, r6)
            return r7
        L_0x0078:
            r6 = move-exception
        L_0x0079:
            if (r1 == 0) goto L_0x007e
            r1.close()     // Catch: Exception -> 0x007e
        L_0x007e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.c.a(com.alipay.sdk.packet.d, java.lang.String):com.alipay.sdk.packet.b");
    }

    private static byte[] a(String str, String str2) {
        return e.a(str, str2);
    }

    private static byte[] a(String str, byte[] bArr, String str2) {
        return f.a(str, bArr, str2);
    }

    private static byte[] b(String str, byte[] bArr, String str2) {
        return f.b(str, bArr, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
        if (r2 == null) goto L_0x0054;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.OutputStream, java.io.ByteArrayOutputStream] */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] a(byte[]... r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L_0x0063
            int r1 = r7.length
            if (r1 != 0) goto L_0x0008
            goto L_0x0063
        L_0x0008:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0040, Exception -> 0x0044
            r1.<init>()     // Catch: all -> 0x0040, Exception -> 0x0044
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: all -> 0x003a, Exception -> 0x003d
            r2.<init>(r1)     // Catch: all -> 0x003a, Exception -> 0x003d
            int r3 = r7.length     // Catch: Exception -> 0x0038, all -> 0x0055
            r4 = 0
        L_0x0014:
            if (r4 >= r3) goto L_0x002a
            r5 = r7[r4]     // Catch: Exception -> 0x0038, all -> 0x0055
            int r6 = r5.length     // Catch: Exception -> 0x0038, all -> 0x0055
            java.lang.String r6 = a(r6)     // Catch: Exception -> 0x0038, all -> 0x0055
            byte[] r6 = r6.getBytes()     // Catch: Exception -> 0x0038, all -> 0x0055
            r2.write(r6)     // Catch: Exception -> 0x0038, all -> 0x0055
            r2.write(r5)     // Catch: Exception -> 0x0038, all -> 0x0055
            int r4 = r4 + 1
            goto L_0x0014
        L_0x002a:
            r2.flush()     // Catch: Exception -> 0x0038, all -> 0x0055
            byte[] r0 = r1.toByteArray()     // Catch: Exception -> 0x0038, all -> 0x0055
            r1.close()     // Catch: Exception -> 0x0034
        L_0x0034:
            r2.close()     // Catch: Exception -> 0x0054
            goto L_0x0054
        L_0x0038:
            r7 = move-exception
            goto L_0x0047
        L_0x003a:
            r7 = move-exception
            r2 = r0
            goto L_0x0056
        L_0x003d:
            r7 = move-exception
            r2 = r0
            goto L_0x0047
        L_0x0040:
            r7 = move-exception
            r1 = r0
            r2 = r1
            goto L_0x0056
        L_0x0044:
            r7 = move-exception
            r1 = r0
            r2 = r1
        L_0x0047:
            com.alipay.sdk.util.c.a(r7)     // Catch: all -> 0x0055
            if (r1 == 0) goto L_0x0051
            r1.close()     // Catch: Exception -> 0x0050
            goto L_0x0051
        L_0x0050:
        L_0x0051:
            if (r2 == 0) goto L_0x0054
            goto L_0x0034
        L_0x0054:
            return r0
        L_0x0055:
            r7 = move-exception
        L_0x0056:
            if (r1 == 0) goto L_0x005d
            r1.close()     // Catch: Exception -> 0x005c
            goto L_0x005d
        L_0x005c:
        L_0x005d:
            if (r2 == 0) goto L_0x0062
            r2.close()     // Catch: Exception -> 0x0062
        L_0x0062:
            throw r7
        L_0x0063:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.c.a(byte[][]):byte[]");
    }

    private static String a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    private static int a(String str) {
        return Integer.parseInt(str);
    }
}
