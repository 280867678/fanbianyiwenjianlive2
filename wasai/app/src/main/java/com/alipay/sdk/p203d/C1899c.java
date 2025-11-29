package com.alipay.sdk.p203d;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

/* renamed from: com.alipay.sdk.d.c */
/* loaded from: classes.dex */
public final class C1899c {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x004c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0053 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] m16443a(byte[] r6) throws java.io.IOException {
        /*
            r0 = 0
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: all -> 0x003e
            r1.<init>(r6)     // Catch: all -> 0x003e
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: all -> 0x003b
            r6.<init>()     // Catch: all -> 0x003b
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: all -> 0x0036
            r2.<init>(r6)     // Catch: all -> 0x0036
            r0 = 4096(0x1000, float:5.74E-42)
            byte[] r0 = new byte[r0]     // Catch: all -> 0x0034
        L_0x0014:
            int r3 = r1.read(r0)     // Catch: all -> 0x0034
            r4 = -1
            if (r3 == r4) goto L_0x0020
            r4 = 0
            r2.write(r0, r4, r3)     // Catch: all -> 0x0034
            goto L_0x0014
        L_0x0020:
            r2.flush()     // Catch: all -> 0x0034
            r2.finish()     // Catch: all -> 0x0034
            byte[] r0 = r6.toByteArray()     // Catch: all -> 0x0034
            r1.close()     // Catch: Exception -> 0x002d
        L_0x002d:
            r6.close()     // Catch: Exception -> 0x0030
        L_0x0030:
            r2.close()     // Catch: Exception -> 0x0033
        L_0x0033:
            return r0
        L_0x0034:
            r0 = move-exception
            goto L_0x0043
        L_0x0036:
            r2 = move-exception
            r5 = r2
            r2 = r0
            r0 = r5
            goto L_0x0043
        L_0x003b:
            r6 = move-exception
            r2 = r0
            goto L_0x0041
        L_0x003e:
            r6 = move-exception
            r1 = r0
            r2 = r1
        L_0x0041:
            r0 = r6
            r6 = r2
        L_0x0043:
            if (r1 == 0) goto L_0x004a
            r1.close()     // Catch: Exception -> 0x0049
            goto L_0x004a
        L_0x0049:
        L_0x004a:
            if (r6 == 0) goto L_0x0051
            r6.close()     // Catch: Exception -> 0x0050
            goto L_0x0051
        L_0x0050:
        L_0x0051:
            if (r2 == 0) goto L_0x0056
            r2.close()     // Catch: Exception -> 0x0056
        L_0x0056:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.p203d.C1899c.m16443a(byte[]):byte[]");
    }

    /* renamed from: b */
    public static byte[] m16442b(byte[] bArr) throws IOException {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArr);
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(byteArrayInputStream2);
                try {
                    byte[] bArr2 = new byte[4096];
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int read = gZIPInputStream2.read(bArr2, 0, 4096);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr2, 0, read);
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayInputStream = byteArrayInputStream2;
                            gZIPInputStream = gZIPInputStream2;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            try {
                                byteArrayOutputStream.close();
                            } catch (Exception unused) {
                            }
                            try {
                                gZIPInputStream.close();
                            } catch (Exception unused2) {
                            }
                            try {
                                byteArrayInputStream.close();
                            } catch (Exception unused3) {
                            }
                            throw th;
                        }
                    }
                    byteArrayOutputStream2.flush();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused4) {
                    }
                    try {
                        gZIPInputStream2.close();
                    } catch (Exception unused5) {
                    }
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception unused6) {
                    }
                    return byteArray;
                } catch (Throwable th3) {
                    th = th3;
                    gZIPInputStream = gZIPInputStream2;
                    byteArrayInputStream = byteArrayInputStream2;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream = byteArrayInputStream2;
                gZIPInputStream = null;
            }
        } catch (Throwable th5) {
            th = th5;
            gZIPInputStream = null;
            byteArrayInputStream = null;
        }
    }
}
