package com.p232b;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: MD5.java */
/* renamed from: com.b.dk */
/* loaded from: classes.dex */
public final class C2647dk {
    /* renamed from: a */
    public static String m11771a(String str) {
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
                            C2660h.m11693a(th, "MD5", "gfm");
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e) {
                                    C2660h.m11693a(e, "MD5", "gfm");
                                }
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e2) {
                                    C2660h.m11693a(e2, "MD5", "gfm");
                                }
                            }
                            throw th3;
                        }
                    }
                }
                String e3 = C2653do.m11707e(instance.digest());
                try {
                    fileInputStream.close();
                } catch (IOException e4) {
                    C2660h.m11693a(e4, "MD5", "gfm");
                }
                return e3;
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            fileInputStream = null;
        }
    }

    /* renamed from: a */
    public static String m11770a(byte[] bArr) {
        return C2653do.m11707e(m11769a(bArr, "MD5"));
    }

    /* renamed from: a */
    public static byte[] m11769a(byte[] bArr, String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return instance.digest();
        } catch (Throwable th) {
            C2660h.m11693a(th, "MD5", "gmb");
            return null;
        }
    }

    /* renamed from: b */
    public static String m11768b(String str) {
        if (str == null) {
            return null;
        }
        return C2653do.m11707e(m11766d(str));
    }

    /* renamed from: c */
    public static String m11767c(String str) {
        return C2653do.m11705f(m11765e(str));
    }

    /* renamed from: d */
    private static byte[] m11766d(String str) {
        try {
            return m11764f(str);
        } catch (Throwable th) {
            C2660h.m11693a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    /* renamed from: e */
    private static byte[] m11765e(String str) {
        try {
            return m11764f(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    /* renamed from: f */
    private static byte[] m11764f(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        MessageDigest instance = MessageDigest.getInstance("MD5");
        instance.update(C2653do.m11724a(str));
        return instance.digest();
    }
}
