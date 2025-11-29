package com.kuaishou.weapon.p0;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* renamed from: com.kuaishou.weapon.p0.ʻˊ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC0072 {

    /* renamed from: ʻ  reason: contains not printable characters */
    public static final int f19 = 2048;

    /* renamed from: ʼ  reason: contains not printable characters */
    public static final String f20 = ".gz";

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1474(InputStream inputStream, OutputStream outputStream) {
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(outputStream);
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int read = inputStream.read(bArr, 0, 2048);
                    if (read == -1) {
                        gZIPOutputStream2.flush();
                        gZIPOutputStream2.finish();
                        gZIPOutputStream2.close();
                        return;
                    }
                    gZIPOutputStream2.write(bArr, 0, read);
                }
            } catch (Exception unused) {
                gZIPOutputStream = gZIPOutputStream2;
                if (gZIPOutputStream == null) {
                    return;
                }
                try {
                    gZIPOutputStream.close();
                } catch (Exception unused2) {
                }
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = gZIPOutputStream2;
                if (gZIPOutputStream != null) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(3:2|3|(2:5|6))|(4:8|9|10|11)|12|13|14|15|(1:(0))) */
    /* renamed from: ʻ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m1475(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream;
        byte[] bArr2;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        byte[] bArr3 = null;
        r0 = null;
        byteArrayOutputStream2 = null;
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception unused) {
                bArr2 = null;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception unused2) {
            bArr2 = null;
            byteArrayInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
        }
        try {
            m1474(byteArrayInputStream, byteArrayOutputStream);
            bArr3 = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            byteArrayInputStream.close();
            try {
                byteArrayOutputStream.close();
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            byte[] bArr4 = bArr3;
            byteArrayOutputStream3 = byteArrayOutputStream;
            bArr2 = bArr4;
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.close();
                } catch (Exception unused5) {
                }
            }
            if (byteArrayInputStream == null) {
                return bArr2;
            }
            bArr3 = bArr2;
            byteArrayInputStream.close();
            return bArr3;
        } catch (Throwable th3) {
            byteArrayOutputStream2 = byteArrayOutputStream;
            th = th3;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (Exception unused6) {
                }
            }
            if (byteArrayInputStream != null) {
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused7) {
                }
            }
            throw th;
        }
        byteArrayInputStream.close();
        return bArr3;
    }

    /* renamed from: ʼ  reason: contains not printable characters */
    public static void m1476(InputStream inputStream, OutputStream outputStream) {
        GZIPInputStream gZIPInputStream = null;
        try {
            try {
                GZIPInputStream gZIPInputStream2 = new GZIPInputStream(inputStream);
                try {
                    byte[] bArr = new byte[2048];
                    while (true) {
                        int read = gZIPInputStream2.read(bArr, 0, 2048);
                        if (read == -1) {
                            gZIPInputStream2.close();
                            gZIPInputStream2.close();
                            return;
                        }
                        outputStream.write(bArr, 0, read);
                    }
                } catch (Exception unused) {
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream == null) {
                        return;
                    }
                    gZIPInputStream.close();
                } catch (Throwable th) {
                    th = th;
                    gZIPInputStream = gZIPInputStream2;
                    if (gZIPInputStream != null) {
                        try {
                            gZIPInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
        if (r1 != null) goto L11;
     */
    /* renamed from: ʼ  reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m1477(byte[] bArr) {
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception unused) {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception unused2) {
            byteArrayInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            byteArrayInputStream = null;
        }
        try {
            m1476(byteArrayInputStream, byteArrayOutputStream);
            bArr = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.flush();
            byteArrayOutputStream.close();
            byteArrayInputStream.close();
            try {
                byteArrayOutputStream.close();
            } catch (Exception unused3) {
            }
        } catch (Exception unused4) {
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (Exception unused5) {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
                try {
                    byteArrayOutputStream2.close();
                } catch (Exception unused6) {
                }
            }
            if (byteArrayInputStream != null) {
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused7) {
                }
            }
            throw th;
        }
        try {
            byteArrayInputStream.close();
        } catch (Exception unused8) {
        }
        return bArr;
    }
}
