package com.alipay.sdk.packet;

import com.alipay.sdk.cons.C2575a;
import com.alipay.sdk.encrypt.C2585b;
import com.alipay.sdk.encrypt.C2587d;
import com.alipay.sdk.encrypt.C2588e;
import com.alipay.sdk.util.C2625k;
import java.util.Locale;

/* renamed from: com.alipay.sdk.packet.c */
/* loaded from: classes.dex */
public final class C2594c {

    /* renamed from: a */
    public boolean f8888a;

    /* renamed from: b */
    public String f8889b = C2625k.m35425a(24);

    public C2594c(boolean z) {
        this.f8888a = z;
    }

    /* renamed from: b */
    public static byte[] m35546b(String str, byte[] bArr, String str2) {
        return C2588e.m35569b(str, bArr, str2);
    }

    /* renamed from: a */
    public C2595d m35552a(C2593b bVar, boolean z, String str) {
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.m35556a().getBytes();
        byte[] bytes2 = bVar.m35555b().getBytes();
        if (z) {
            try {
                bytes2 = C2585b.m35577a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        return new C2595d(z, this.f8888a ? m35547a(bytes, m35549a(this.f8889b, C2575a.f8842b), m35548a(this.f8889b, bytes2, str)) : m35547a(bytes, bytes2));
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.alipay.sdk.packet.C2593b m35551a(com.alipay.sdk.packet.C2595d r6, java.lang.String r7) {
        /*
            r5 = this;
            r0 = 0
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
            byte[] r2 = r6.m35544b()     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L5c java.lang.Exception -> L5f
            r2 = 5
            byte[] r3 = new byte[r2]     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            r1.read(r3)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            r4.<init>(r3)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            int r3 = m35550a(r4)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            byte[] r3 = new byte[r3]     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            r1.read(r3)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            java.lang.String r4 = new java.lang.String     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            r4.<init>(r3)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L76
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            r1.read(r2)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            java.lang.String r3 = new java.lang.String     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            r3.<init>(r2)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            int r2 = m35550a(r3)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            if (r2 <= 0) goto L52
            byte[] r2 = new byte[r2]     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            r1.read(r2)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            boolean r3 = r5.f8888a     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            if (r3 == 0) goto L42
            java.lang.String r3 = r5.f8889b     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            byte[] r2 = m35546b(r3, r2, r7)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
        L42:
            boolean r6 = r6.m35545a()     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            if (r6 == 0) goto L4c
            byte[] r2 = com.alipay.sdk.encrypt.C2585b.m35576b(r2)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
        L4c:
            java.lang.String r6 = new java.lang.String     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            r6.<init>(r2)     // Catch: java.lang.Exception -> L57 java.lang.Throwable -> L76
            goto L53
        L52:
            r6 = r0
        L53:
            r1.close()     // Catch: java.lang.Exception -> L6b
            goto L6b
        L57:
            r6 = move-exception
            goto L62
        L59:
            r6 = move-exception
            r4 = r0
            goto L62
        L5c:
            r6 = move-exception
            r1 = r0
            goto L77
        L5f:
            r6 = move-exception
            r1 = r0
            r4 = r1
        L62:
            com.alipay.sdk.util.C2613c.m35466a(r6)     // Catch: java.lang.Throwable -> L76
            if (r1 == 0) goto L6a
            r1.close()     // Catch: java.lang.Exception -> L6a
        L6a:
            r6 = r0
        L6b:
            if (r4 != 0) goto L70
            if (r6 != 0) goto L70
            return r0
        L70:
            com.alipay.sdk.packet.b r7 = new com.alipay.sdk.packet.b
            r7.<init>(r4, r6)
            return r7
        L76:
            r6 = move-exception
        L77:
            if (r1 == 0) goto L7c
            r1.close()     // Catch: java.lang.Exception -> L7c
        L7c:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.C2594c.m35551a(com.alipay.sdk.packet.d, java.lang.String):com.alipay.sdk.packet.b");
    }

    /* renamed from: a */
    public static byte[] m35549a(String str, String str2) {
        return C2587d.m35574a(str, str2);
    }

    /* renamed from: a */
    public static byte[] m35548a(String str, byte[] bArr, String str2) {
        return C2588e.m35571a(str, bArr, str2);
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
    public static byte[] m35547a(byte[]... r7) {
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
            java.lang.String r6 = m35553a(r6)     // Catch: java.lang.Exception -> L38 java.lang.Throwable -> L55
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
            com.alipay.sdk.util.C2613c.m35466a(r7)     // Catch: java.lang.Throwable -> L55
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
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.packet.C2594c.m35547a(byte[][]):byte[]");
    }

    /* renamed from: a */
    public static String m35553a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    /* renamed from: a */
    public static int m35550a(String str) {
        return Integer.parseInt(str);
    }
}
