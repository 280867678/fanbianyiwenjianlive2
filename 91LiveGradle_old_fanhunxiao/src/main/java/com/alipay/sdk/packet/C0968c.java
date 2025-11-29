package com.alipay.sdk.packet;

import com.alipay.sdk.cons.C0951a;
import com.alipay.sdk.encrypt.C0959c;
import com.alipay.sdk.encrypt.C0961e;
import com.alipay.sdk.encrypt.C0962f;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0998n;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Locale;

/* renamed from: com.alipay.sdk.packet.c */
public final class C0968c {

    /* renamed from: a */
    private boolean f1010a;

    /* renamed from: b */
    private String f1011b = C0998n.m1359a(24);

    public C0968c(boolean z) {
        this.f1010a = z;
    }

    /* renamed from: a */
    public C0969d mo12696a(C0967b bVar, boolean z, String str) {
        byte[] bArr;
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.mo12691a().getBytes();
        byte[] bytes2 = bVar.mo12692b().getBytes();
        if (z) {
            try {
                bytes2 = C0959c.m1191a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        if (this.f1010a) {
            bArr = m1218a(bytes, m1216a(this.f1011b, C0951a.f973e), m1217a(this.f1011b, bytes2, str));
        } else {
            bArr = m1218a(bytes, bytes2);
        }
        return new C0969d(z, bArr);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0069 A[SYNTHETIC, Splitter:B:30:0x0069] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x006f A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x007b A[SYNTHETIC, Splitter:B:41:0x007b] */
    /* renamed from: a */
    public C0967b mo12695a(C0969d dVar, String str) {
        Throwable th;
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        Exception e;
        try {
            byteArrayInputStream = new ByteArrayInputStream(dVar.mo12698b());
            try {
                byte[] bArr = new byte[5];
                byteArrayInputStream.read(bArr);
                byte[] bArr2 = new byte[m1214a(new String(bArr))];
                byteArrayInputStream.read(bArr2);
                str3 = new String(bArr2);
            } catch (Exception e2) {
                e = e2;
                str3 = null;
                try {
                    C0986c.m1317a(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    str2 = null;
                    if (str3 == null) {
                    }
                    return new C0967b(str3, str2);
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayInputStream != null) {
                    }
                    throw th;
                }
            }
            try {
                byte[] bArr3 = new byte[5];
                byteArrayInputStream.read(bArr3);
                int a = m1214a(new String(bArr3));
                if (a > 0) {
                    byte[] bArr4 = new byte[a];
                    byteArrayInputStream.read(bArr4);
                    if (this.f1010a) {
                        bArr4 = m1219b(this.f1011b, bArr4, str);
                    }
                    if (dVar.mo12697a()) {
                        bArr4 = C0959c.m1192b(bArr4);
                    }
                    str2 = new String(bArr4);
                } else {
                    str2 = null;
                }
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused2) {
                }
            } catch (Exception e3) {
                e = e3;
                C0986c.m1317a(e);
                if (byteArrayInputStream != null) {
                }
                str2 = null;
                if (str3 == null) {
                }
                return new C0967b(str3, str2);
            }
        } catch (Exception e4) {
            e = e4;
            byteArrayInputStream = null;
            str3 = null;
            C0986c.m1317a(e);
            if (byteArrayInputStream != null) {
            }
            str2 = null;
            if (str3 == null) {
            }
            return new C0967b(str3, str2);
        } catch (Throwable th3) {
            th = th3;
            byteArrayInputStream = null;
            if (byteArrayInputStream != null) {
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused3) {
                }
            }
            throw th;
        }
        if (str3 == null || str2 != null) {
            return new C0967b(str3, str2);
        }
        return null;
    }

    /* renamed from: a */
    private static byte[] m1216a(String str, String str2) {
        return C0961e.m1194a(str, str2);
    }

    /* renamed from: a */
    private static byte[] m1217a(String str, byte[] bArr, String str2) {
        return C0962f.m1197a(str, bArr, str2);
    }

    /* renamed from: b */
    private static byte[] m1219b(String str, byte[] bArr, String str2) {
        return C0962f.m1199b(str, bArr, str2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0051, code lost:
        if (r2 == null) goto L_0x0054;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0034 */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x004c A[SYNTHETIC, Splitter:B:29:0x004c] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0058 A[SYNTHETIC, Splitter:B:37:0x0058] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x005f A[SYNTHETIC, Splitter:B:41:0x005f] */
    /* renamed from: a */
    private static byte[] m1218a(byte[]... bArr) {
        Throwable th;
        DataOutputStream dataOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        Exception e;
        byte[] bArr2 = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            } catch (Exception e2) {
                e = e2;
                dataOutputStream = null;
                try {
                    C0986c.m1317a(e);
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (dataOutputStream != null) {
                        try {
                            dataOutputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
                if (byteArrayOutputStream != null) {
                }
                if (dataOutputStream != null) {
                }
                throw th;
            }
            try {
                for (byte[] bArr3 : bArr) {
                    dataOutputStream.write(m1215a(bArr3.length).getBytes());
                    dataOutputStream.write(bArr3);
                }
                dataOutputStream.flush();
                bArr2 = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (Exception e3) {
                e = e3;
                C0986c.m1317a(e);
                if (byteArrayOutputStream != null) {
                }
            }
        } catch (Exception e4) {
            e = e4;
            byteArrayOutputStream = null;
            dataOutputStream = null;
            C0986c.m1317a(e);
            if (byteArrayOutputStream != null) {
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            dataOutputStream = null;
            if (byteArrayOutputStream != null) {
            }
            if (dataOutputStream != null) {
            }
            throw th;
        }
        try {
            dataOutputStream.close();
        } catch (Exception unused4) {
        }
        return bArr2;
    }

    /* renamed from: a */
    private static String m1215a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    /* renamed from: a */
    private static int m1214a(String str) {
        return Integer.parseInt(str);
    }
}
