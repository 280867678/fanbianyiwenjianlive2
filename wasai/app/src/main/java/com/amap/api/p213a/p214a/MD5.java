package com.amap.api.p213a.p214a;

import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* renamed from: com.amap.api.a.a.gi */
/* loaded from: classes.dex */
public class MD5 {
    /* renamed from: a */
    public static String m14934a(String str) {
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
                            BasicLogHandler.m14831a(th, "MD5", "gfm");
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e) {
                                    BasicLogHandler.m14831a(e, "MD5", "gfm");
                                }
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e2) {
                                    BasicLogHandler.m14831a(e2, "MD5", "gfm");
                                }
                            }
                            throw th3;
                        }
                    }
                }
                String e3 = C2109gm.m14864e(instance.digest());
                try {
                    fileInputStream.close();
                } catch (IOException e4) {
                    BasicLogHandler.m14831a(e4, "MD5", "gfm");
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
    public static String m14931b(String str) {
        if (str == null) {
            return null;
        }
        return C2109gm.m14864e(m14928d(str));
    }

    /* renamed from: a */
    public static String m14933a(byte[] bArr) {
        return C2109gm.m14864e(m14930b(bArr));
    }

    /* renamed from: c */
    public static String m14929c(String str) {
        return C2109gm.m14862f(m14927e(str));
    }

    /* renamed from: a */
    public static byte[] m14932a(byte[] bArr, String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            instance.update(bArr);
            return instance.digest();
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "MD5", "gmb");
            return null;
        }
    }

    /* renamed from: b */
    private static byte[] m14930b(byte[] bArr) {
        return m14932a(bArr, "MD5");
    }

    /* renamed from: d */
    public static byte[] m14928d(String str) {
        try {
            return m14926f(str);
        } catch (Throwable th) {
            BasicLogHandler.m14831a(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    /* renamed from: e */
    private static byte[] m14927e(String str) {
        try {
            return m14926f(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    /* renamed from: f */
    private static byte[] m14926f(String str) throws NoSuchAlgorithmException, UnsupportedEncodingException {
        if (str == null) {
            return null;
        }
        MessageDigest instance = MessageDigest.getInstance("MD5");
        instance.update(C2109gm.m14882a(str));
        return instance.digest();
    }
}
