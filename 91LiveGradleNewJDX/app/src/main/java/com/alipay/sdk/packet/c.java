package com.alipay.sdk.packet;

import com.alipay.sdk.cons.a;
import com.alipay.sdk.encrypt.e;
import com.alipay.sdk.encrypt.f;
import com.alipay.sdk.util.n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Locale;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private boolean f372a;

    /* renamed from: b  reason: collision with root package name */
    private String f373b = n.a(24);

    public c(boolean z) {
        this.f372a = z;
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
        if (this.f372a) {
            bArr = a(bytes, a(this.f373b, a.e), a(this.f373b, bytes2, str));
        } else {
            bArr = a(bytes, bytes2);
        }
        return new d(z, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b a(d dVar, String str) {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        Exception e;
        try {
            byteArrayInputStream = new ByteArrayInputStream(dVar.b());
            try {
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str3 = new String(bArr2);
                } catch (Exception e2) {
                    e = e2;
                    str3 = null;
                }
                try {
                    byte[] bArr3 = new byte[5];
                    byteArrayInputStream.read(bArr3);
                    int a2 = a(new String(bArr3));
                    if (a2 > 0) {
                        byte[] bArr4 = new byte[a2];
                        byteArrayInputStream.read(bArr4);
                        if (this.f372a) {
                            bArr4 = b(this.f373b, bArr4, str);
                        }
                        if (dVar.a()) {
                            bArr4 = com.alipay.sdk.encrypt.c.b(bArr4);
                        }
                        str2 = new String(bArr4);
                    } else {
                        str2 = null;
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e3) {
                    e = e3;
                    com.alipay.sdk.util.c.a(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    str2 = null;
                    if (str3 == null) {
                    }
                    return new b(str3, str2);
                }
            } catch (Throwable th2) {
                th = th2;
                if (byteArrayInputStream != null) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            byteArrayInputStream = null;
            str3 = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
            if (byteArrayInputStream != null) {
            }
            throw th;
        }
        if (str3 == null || str2 != null) {
            return new b(str3, str2);
        }
        return null;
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
    */
    private static byte[] a(byte[]... bArr) {
        Throwable th;
        DataOutputStream dataOutputStream;
        DataOutputStream dataOutputStream2;
        Exception e;
        byte[] bArr2 = null;
        if (bArr != null) {
            ?? length = bArr.length;
            try {
                if (length != 0) {
                    try {
                        length = new ByteArrayOutputStream();
                    } catch (Exception e2) {
                        e = e2;
                        length = 0;
                        dataOutputStream2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        length = 0;
                        dataOutputStream = null;
                    }
                    try {
                        dataOutputStream2 = new DataOutputStream(length);
                        try {
                            for (byte[] bArr3 : bArr) {
                                dataOutputStream2.write(a(bArr3.length).getBytes());
                                dataOutputStream2.write(bArr3);
                            }
                            dataOutputStream2.flush();
                            bArr2 = length.toByteArray();
                            try {
                                length.close();
                            } catch (Exception unused) {
                            }
                        } catch (Exception e3) {
                            e = e3;
                            com.alipay.sdk.util.c.a(e);
                            if (length != 0) {
                                try {
                                    length.close();
                                } catch (Exception unused2) {
                                }
                            }
                        }
                    } catch (Exception e4) {
                        e = e4;
                        dataOutputStream2 = null;
                    } catch (Throwable th3) {
                        th = th3;
                        dataOutputStream = null;
                        if (length != 0) {
                            try {
                                length.close();
                            } catch (Exception unused3) {
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.close();
                            } catch (Exception unused4) {
                            }
                        }
                        throw th;
                    }
                    try {
                        dataOutputStream2.close();
                    } catch (Exception unused5) {
                        return bArr2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return null;
    }

    private static String a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    private static int a(String str) {
        return Integer.parseInt(str);
    }
}
