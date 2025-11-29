package com.alipay.sdk.packet;

import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.encrypt.C1011c;
import com.alipay.sdk.encrypt.C1013e;
import com.alipay.sdk.encrypt.C1014f;
import com.alipay.sdk.util.C1052n;
import java.util.Locale;

/* renamed from: com.alipay.sdk.packet.c */
/* loaded from: classes.dex */
public final class C1020c {

    /* renamed from: a */
    private boolean f529a;

    /* renamed from: b */
    private String f530b = C1052n.m2116a(24);

    public C1020c(boolean z) {
        this.f529a = z;
    }

    /* renamed from: a */
    public C1021d m2262a(C1019b bVar, boolean z, String str) {
        byte[] bArr;
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.m2266a().getBytes();
        byte[] bytes2 = bVar.m2265b().getBytes();
        if (z) {
            try {
                bytes2 = C1011c.m2286a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        if (this.f529a) {
            bArr = m2257a(bytes, m2259a(this.f530b, C1001a.f412e), m2258a(this.f530b, bytes2, str));
        } else {
            bArr = m2257a(bytes, bytes2);
        }
        return new C1021d(z, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.sdk.packet.C1019b m2261a(com.alipay.sdk.packet.C1021d r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 0
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            byte[] r2 = r6.m2254b()     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L5e java.lang.Exception -> L61
            r2 = 5
            byte[] r3 = new byte[r2]     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            r1.read(r3)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            r4.<init>(r3)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            int r3 = m2260a(r4)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            byte[] r3 = new byte[r3]     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            r1.read(r3)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            r4.<init>(r3)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L78
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            r1.read(r2)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            r3.<init>(r2)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            int r2 = m2260a(r3)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            if (r2 <= 0) goto L52
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            r1.read(r2)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            boolean r3 = r5.f529a     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            if (r3 == 0) goto L42
            java.lang.String r3 = r5.f530b     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            byte[] r2 = m2256b(r3, r2, r7)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
        L42:
            boolean r6 = r6.m2255a()     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            if (r6 == 0) goto L4c
            byte[] r2 = com.alipay.sdk.encrypt.C1011c.m2285b(r2)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
        L4c:
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            r6.<init>(r2)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L78
            goto L53
        L52:
            r6 = r0
        L53:
            r1.close()     // Catch: java.lang.Exception -> L57
            goto L6d
        L57:
            goto L6d
        L59:
            r6 = move-exception
            goto L64
        L5b:
            r6 = move-exception
            r4 = r0
            goto L64
        L5e:
            r6 = move-exception
            r1 = r0
            goto L79
        L61:
            r6 = move-exception
            r1 = r0
            r4 = r1
        L64:
            com.alipay.sdk.util.C1040c.m2158a(r6)     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L6c
            r1.close()     // Catch: java.lang.Exception -> L6c
        L6c:
            r6 = r0
        L6d:
            if (r4 != 0) goto L72
            if (r6 != 0) goto L72
            return r0
        L72:
            com.alipay.sdk.packet.b r7 = new com.alipay.sdk.packet.b
            r7.<init>(r4, r6)
            return r7
        L78:
            r6 = move-exception
        L79:
            if (r1 == 0) goto L7e
            r1.close()     // Catch: java.lang.Exception -> L7e
        L7e:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.C1020c.m2261a(com.alipay.sdk.packet.d, java.lang.String):com.alipay.sdk.packet.b");
    }

    /* renamed from: a */
    private static byte[] m2259a(String str, String str2) {
        return C1013e.m2283a(str, str2);
    }

    /* renamed from: a */
    private static byte[] m2258a(String str, byte[] bArr, String str2) {
        return C1014f.m2280a(str, bArr, str2);
    }

    /* renamed from: b */
    private static byte[] m2256b(String str, byte[] bArr, String str2) {
        return C1014f.m2278b(str, bArr, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0051, code lost:
        if (r2 == null) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.OutputStream, java.io.ByteArrayOutputStream] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m2257a(byte[]... r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L63
            int r1 = r7.length
            if (r1 != 0) goto L8
            goto L63
        L8:
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            r1.<init>()     // Catch: java.lang.Throwable -> L40 java.lang.Exception -> L44
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3d
            int r3 = r7.length     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            r4 = 0
        L14:
            if (r4 >= r3) goto L2a
            r5 = r7[r4]     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            int r6 = r5.length     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            java.lang.String r6 = m2263a(r6)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            byte[] r6 = r6.getBytes()     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            r2.write(r6)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            r2.write(r5)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            int r4 = r4 + 1
            goto L14
        L2a:
            r2.flush()     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            byte[] r0 = r1.toByteArray()     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
            r1.close()     // Catch: java.lang.Exception -> L34
        L34:
            r2.close()     // Catch: java.lang.Exception -> L54
            goto L54
        L38:
            r7 = move-exception
            goto L47
        L3a:
            r7 = move-exception
            r2 = r0
            goto L56
        L3d:
            r7 = move-exception
            r2 = r0
            goto L47
        L40:
            r7 = move-exception
            r1 = r0
            r2 = r1
            goto L56
        L44:
            r7 = move-exception
            r1 = r0
            r2 = r1
        L47:
            com.alipay.sdk.util.C1040c.m2158a(r7)     // Catch: java.lang.Throwable -> L55
            if (r1 == 0) goto L51
            r1.close()     // Catch: java.lang.Exception -> L50
            goto L51
        L50:
        L51:
            if (r2 == 0) goto L54
            goto L34
        L54:
            return r0
        L55:
            r7 = move-exception
        L56:
            if (r1 == 0) goto L5d
            r1.close()     // Catch: java.lang.Exception -> L5c
            goto L5d
        L5c:
        L5d:
            if (r2 == 0) goto L62
            r2.close()     // Catch: java.lang.Exception -> L62
        L62:
            throw r7
        L63:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.C1020c.m2257a(byte[][]):byte[]");
    }

    /* renamed from: a */
    private static String m2263a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    /* renamed from: a */
    private static int m2260a(String str) {
        return Integer.parseInt(str);
    }
}
