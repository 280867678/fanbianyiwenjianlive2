package com.alipay.sdk.packet;

import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.encrypt.C1011c;
import com.alipay.sdk.encrypt.C1013e;
import com.alipay.sdk.encrypt.C1014f;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1052n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Locale;

/* renamed from: com.alipay.sdk.packet.c */
/* loaded from: classes.dex */
public final class C1020c {

    /* renamed from: a */
    private boolean f529a;

    /* renamed from: b */
    private String f530b = C1052n.m1989a(24);

    public C1020c(boolean z) {
        this.f529a = z;
    }

    /* renamed from: a */
    public C1021d m2135a(C1019b bVar, boolean z, String str) {
        byte[] bArr;
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.m2139a().getBytes();
        byte[] bytes2 = bVar.m2138b().getBytes();
        if (z) {
            try {
                bytes2 = C1011c.m2159a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        if (this.f529a) {
            bArr = m2130a(bytes, m2132a(this.f530b, C1001a.f412e), m2131a(this.f530b, bytes2, str));
        } else {
            bArr = m2130a(bytes, bytes2);
        }
        return new C1021d(z, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1019b m2134a(C1021d dVar, String str) {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        Exception e;
        try {
            byteArrayInputStream = new ByteArrayInputStream(dVar.m2127b());
            try {
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[m2133a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str3 = new String(bArr2);
                } catch (Exception e2) {
                    e = e2;
                    str3 = null;
                }
                try {
                    byte[] bArr3 = new byte[5];
                    byteArrayInputStream.read(bArr3);
                    int a = m2133a(new String(bArr3));
                    if (a > 0) {
                        byte[] bArr4 = new byte[a];
                        byteArrayInputStream.read(bArr4);
                        if (this.f529a) {
                            bArr4 = m2129b(this.f530b, bArr4, str);
                        }
                        if (dVar.m2128a()) {
                            bArr4 = C1011c.m2158b(bArr4);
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
                    C1040c.m2031a(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    str2 = null;
                    if (str3 == null) {
                    }
                    return new C1019b(str3, str2);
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
            return new C1019b(str3, str2);
        }
        return null;
    }

    /* renamed from: a */
    private static byte[] m2132a(String str, String str2) {
        return C1013e.m2156a(str, str2);
    }

    /* renamed from: a */
    private static byte[] m2131a(String str, byte[] bArr, String str2) {
        return C1014f.m2153a(str, bArr, str2);
    }

    /* renamed from: b */
    private static byte[] m2129b(String str, byte[] bArr, String str2) {
        return C1014f.m2151b(str, bArr, str2);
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static byte[] m2130a(byte[]... bArr) {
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
                                dataOutputStream2.write(m2136a(bArr3.length).getBytes());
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
                            C1040c.m2031a(e);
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

    /* renamed from: a */
    private static String m2136a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    /* renamed from: a */
    private static int m2133a(String str) {
        return Integer.parseInt(str);
    }
}
