package com.amap.api.p215b.p216a;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: MD5.java */
/* renamed from: com.amap.api.b.a.p */
/* loaded from: classes.dex */
public class C2364p {
    /* renamed from: a */
    public static String m13133a(String str) {
        Throwable th;
        FileInputStream fileInputStream;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            File file = new File(str);
            if (file.isFile() && file.exists()) {
                byte[] bArr = new byte[2048];
                MessageDigest instance = MessageDigest.getInstance("MD5");
                fileInputStream = new FileInputStream(file);
                while (true) {
                    try {
                        int read = fileInputStream.read(bArr);
                        if (read == -1) {
                            break;
                        }
                        instance.update(bArr, 0, read);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            C2222ab.m13687a(th, "MD5", "gfm");
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e) {
                                    C2222ab.m13687a(e, "MD5", "gfm");
                                }
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e2) {
                                    C2222ab.m13687a(e2, "MD5", "gfm");
                                }
                            }
                            throw th3;
                        }
                    }
                }
                String e3 = C2369s.m13069e(instance.digest());
                try {
                    fileInputStream.close();
                } catch (IOException e4) {
                    C2222ab.m13687a(e4, "MD5", "gfm");
                }
                return e3;
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* renamed from: b */
    public static String m13130b(String str) {
        if (str == null) {
            return null;
        }
        return C2369s.m13069e(m13127d(str));
    }

    /* renamed from: a */
    public static String m13132a(byte[] bArr) {
        return C2369s.m13069e(m13129b(bArr));
    }

    /* renamed from: c */
    public static String m13128c(String str) {
        return C2369s.m13067f(m13126e(str));
    }

    /* renamed from: a */
    public static byte[] m13131a(byte[] bArr, String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return instance.digest();
        } catch (Throwable th) {
            C2222ab.m13687a(th, "MD5", "gmb");
            return null;
        }
    }

    /* renamed from: b */
    private static byte[] m13129b(byte[] bArr) {
        return m13131a(bArr, "MD5");
    }

    /* renamed from: d */
    public static byte[] m13127d(String str) {
        try {
            return m13125f(str);
        } catch (Throwable th) {
            C2222ab.m13687a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    /* renamed from: e */
    private static byte[] m13126e(String str) {
        try {
            return m13125f(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    /* renamed from: f */
    private static byte[] m13125f(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        MessageDigest instance = MessageDigest.getInstance("MD5");
        instance.update(C2369s.m13085a(str));
        return instance.digest();
    }
}
