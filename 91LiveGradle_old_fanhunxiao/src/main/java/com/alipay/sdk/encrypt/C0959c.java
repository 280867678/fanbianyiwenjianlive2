package com.alipay.sdk.encrypt;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.alipay.sdk.encrypt.c */
public class C0959c {
    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.zip.GZIPOutputStream */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.util.zip.GZIPOutputStream */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.util.zip.GZIPOutputStream */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Can't wrap try/catch for region: R(10:8|9|(2:10|(1:12)(1:43))|13|14|15|16|17|(2:18|19)|20) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x002d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x0030 */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0045 A[SYNTHETIC, Splitter:B:31:0x0045] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x004c A[SYNTHETIC, Splitter:B:35:0x004c] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0053 A[SYNTHETIC, Splitter:B:39:0x0053] */
    /* renamed from: a */
    public static byte[] m1191a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        Throwable th2;
        ByteArrayOutputStream byteArrayOutputStream2;
        GZIPOutputStream gZIPOutputStream2;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Throwable th3) {
                    gZIPOutputStream = 0;
                    th = th3;
                    if (byteArrayInputStream != null) {
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    if (gZIPOutputStream != 0) {
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th2 = th4;
                byteArrayOutputStream2 = null;
                th = th2;
                byteArrayOutputStream = byteArrayOutputStream2;
                gZIPOutputStream = byteArrayOutputStream2;
                if (byteArrayInputStream != null) {
                }
                if (byteArrayOutputStream != null) {
                }
                if (gZIPOutputStream != 0) {
                }
                throw th;
            }
            try {
                byte[] bArr2 = new byte[4096];
                while (true) {
                    int read = byteArrayInputStream.read(bArr2);
                    if (read == -1) {
                        break;
                    }
                    gZIPOutputStream2.write(bArr2, 0, read);
                }
                gZIPOutputStream2.flush();
                gZIPOutputStream2.finish();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayInputStream.close();
                byteArrayOutputStream.close();
                try {
                    gZIPOutputStream2.close();
                } catch (Exception unused) {
                }
                return byteArray;
            } catch (Throwable th5) {
                th = th5;
                gZIPOutputStream = gZIPOutputStream2;
                if (byteArrayInputStream != null) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused2) {
                    }
                }
                if (byteArrayOutputStream != null) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                if (gZIPOutputStream != 0) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Exception unused4) {
                    }
                }
                throw th;
            }
        } catch (Throwable th6) {
            th2 = th6;
            byteArrayInputStream = null;
            byteArrayOutputStream2 = null;
            th = th2;
            byteArrayOutputStream = byteArrayOutputStream2;
            gZIPOutputStream = byteArrayOutputStream2;
            if (byteArrayInputStream != null) {
            }
            if (byteArrayOutputStream != null) {
            }
            if (gZIPOutputStream != 0) {
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.ByteArrayOutputStream] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARNING: Can't wrap try/catch for region: R(11:6|7|(3:8|9|(1:11)(1:37))|12|13|14|15|16|17|18|19) */
    /* JADX WARNING: Can't wrap try/catch for region: R(14:3|4|5|6|7|(3:8|9|(1:11)(1:37))|12|13|14|15|16|17|18|19) */
    /* JADX WARNING: Can't wrap try/catch for region: R(8:21|29|30|31|32|33|34|35) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x002b */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x002e */
    /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0043 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0046 */
    /* renamed from: b */
    public static byte[] m1192b(byte[] bArr) throws IOException {
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        Throwable th2;
        GZIPInputStream gZIPInputStream2;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    byte[] bArr2 = new byte[4096];
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    while (true) {
                        try {
                            int read = gZIPInputStream.read(bArr2, 0, bArr2.length);
                            if (read == -1) {
                                break;
                            }
                            byteArrayOutputStream2.write(bArr2, 0, read);
                        } catch (Throwable th3) {
                            th = th3;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            byteArrayOutputStream.close();
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            throw th;
                        }
                    }
                    byteArrayOutputStream2.flush();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    return byteArray;
                } catch (Throwable th4) {
                    byteArrayOutputStream = 0;
                    th = th4;
                    byteArrayOutputStream.close();
                    gZIPInputStream.close();
                    byteArrayInputStream.close();
                    throw th;
                }
            } catch (Throwable th5) {
                th2 = th5;
                gZIPInputStream2 = null;
                th = th2;
                gZIPInputStream = gZIPInputStream2;
                byteArrayOutputStream = gZIPInputStream2;
                byteArrayOutputStream.close();
                gZIPInputStream.close();
                byteArrayInputStream.close();
                throw th;
            }
        } catch (Throwable th6) {
            th2 = th6;
            byteArrayInputStream = null;
            gZIPInputStream2 = null;
            th = th2;
            gZIPInputStream = gZIPInputStream2;
            byteArrayOutputStream = gZIPInputStream2;
            byteArrayOutputStream.close();
            gZIPInputStream.close();
            byteArrayInputStream.close();
            throw th;
        }
    }
}
