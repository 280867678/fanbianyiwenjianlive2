package com.alipay.sdk.p205f;

import com.alipay.sdk.p201b.C1892a;
import com.alipay.sdk.p203d.C1899c;
import com.alipay.sdk.p203d.C1900d;
import com.alipay.sdk.p203d.C1901e;
import com.alipay.sdk.p210j.C1930k;
import java.io.ByteArrayInputStream;

/* renamed from: com.alipay.sdk.f.e */
/* loaded from: classes.dex */
public final class C1912e {

    /* renamed from: a */
    private boolean f8279a;

    /* renamed from: b */
    private String f8280b = C1930k.m16347e();

    public C1912e(boolean z) {
        this.f8279a = z;
    }

    /* renamed from: a */
    public final C1909b m16415a(C1910c cVar) {
        String str;
        String str2;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        try {
            byteArrayInputStream = new ByteArrayInputStream(cVar.f8275b);
            try {
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[Integer.parseInt(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str2 = new String(bArr2);
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused2) {
                str2 = null;
            }
            try {
                byte[] bArr3 = new byte[5];
                byteArrayInputStream.read(bArr3);
                int parseInt = Integer.parseInt(new String(bArr3));
                if (parseInt > 0) {
                    byte[] bArr4 = new byte[parseInt];
                    byteArrayInputStream.read(bArr4);
                    if (this.f8279a) {
                        bArr4 = C1901e.m16437b(this.f8280b, bArr4);
                    }
                    if (cVar.f8274a) {
                        bArr4 = C1899c.m16442b(bArr4);
                    }
                    str = new String(bArr4);
                } else {
                    str = null;
                }
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused3) {
                    if (str2 == null || str != null) {
                        return new C1909b(str2, str);
                    }
                    return null;
                }
            } catch (Exception unused4) {
                if (byteArrayInputStream != null) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused5) {
                    }
                }
                str = null;
                if (str2 == null) {
                }
                return new C1909b(str2, str);
            }
        } catch (Exception unused6) {
            byteArrayInputStream = null;
            str2 = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
        if (r2 == null) goto L_0x006c;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static byte[] m16414a(byte[]... r9) {
        /*
            int r0 = r9.length
            r1 = 0
            if (r0 != 0) goto L_0x0005
            return r1
        L_0x0005:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x0050, Exception -> 0x0060
            r0.<init>()     // Catch: all -> 0x0050, Exception -> 0x0060
            java.io.DataOutputStream r2 = new java.io.DataOutputStream     // Catch: all -> 0x004b, Exception -> 0x004e
            r2.<init>(r0)     // Catch: all -> 0x004b, Exception -> 0x004e
            r3 = 0
            r4 = 0
        L_0x0011:
            int r5 = r9.length     // Catch: all -> 0x0047, Exception -> 0x0049
            if (r4 >= r5) goto L_0x0039
            r5 = r9[r4]     // Catch: all -> 0x0047, Exception -> 0x0049
            int r5 = r5.length     // Catch: all -> 0x0047, Exception -> 0x0049
            java.util.Locale r6 = java.util.Locale.getDefault()     // Catch: all -> 0x0047, Exception -> 0x0049
            java.lang.String r7 = "%05d"
            r8 = 1
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: all -> 0x0047, Exception -> 0x0049
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: all -> 0x0047, Exception -> 0x0049
            r8[r3] = r5     // Catch: all -> 0x0047, Exception -> 0x0049
            java.lang.String r5 = java.lang.String.format(r6, r7, r8)     // Catch: all -> 0x0047, Exception -> 0x0049
            byte[] r5 = r5.getBytes()     // Catch: all -> 0x0047, Exception -> 0x0049
            r2.write(r5)     // Catch: all -> 0x0047, Exception -> 0x0049
            r5 = r9[r4]     // Catch: all -> 0x0047, Exception -> 0x0049
            r2.write(r5)     // Catch: all -> 0x0047, Exception -> 0x0049
            int r4 = r4 + 1
            goto L_0x0011
        L_0x0039:
            r2.flush()     // Catch: all -> 0x0047, Exception -> 0x0049
            byte[] r1 = r0.toByteArray()     // Catch: all -> 0x0047, Exception -> 0x0049
            r0.close()     // Catch: Exception -> 0x0043
        L_0x0043:
            r2.close()     // Catch: Exception -> 0x006c
            goto L_0x006c
        L_0x0047:
            r9 = move-exception
            goto L_0x0053
        L_0x0049:
            goto L_0x0062
        L_0x004b:
            r9 = move-exception
            r2 = r1
            goto L_0x0053
        L_0x004e:
            r2 = r1
            goto L_0x0062
        L_0x0050:
            r9 = move-exception
            r0 = r1
            r2 = r0
        L_0x0053:
            if (r0 == 0) goto L_0x005a
            r0.close()     // Catch: Exception -> 0x0059
            goto L_0x005a
        L_0x0059:
        L_0x005a:
            if (r2 == 0) goto L_0x005f
            r2.close()     // Catch: Exception -> 0x005f
        L_0x005f:
            throw r9
        L_0x0060:
            r0 = r1
            r2 = r0
        L_0x0062:
            if (r0 == 0) goto L_0x0069
            r0.close()     // Catch: Exception -> 0x0068
            goto L_0x0069
        L_0x0068:
        L_0x0069:
            if (r2 == 0) goto L_0x006c
            goto L_0x0043
        L_0x006c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p205f.C1912e.m16414a(byte[][]):byte[]");
    }

    /* renamed from: a */
    public final C1910c m16416a(C1909b bVar, boolean z) {
        byte[] bytes = bVar.f8272a.getBytes();
        byte[] bytes2 = bVar.f8273b.getBytes();
        if (z) {
            try {
                bytes2 = C1899c.m16443a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        return new C1910c(z, this.f8279a ? m16414a(bytes, C1900d.m16441a(this.f8280b, C1892a.f8251b), C1901e.m16439a(this.f8280b, bytes2)) : m16414a(bytes, bytes2));
    }
}
