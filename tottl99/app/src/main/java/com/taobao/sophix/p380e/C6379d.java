package com.taobao.sophix.p380e;

import android.text.TextUtils;
import com.umeng.analytics.pro.C6510cb;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.taobao.sophix.e.d */
/* loaded from: classes.dex */
public class C6379d {

    /* renamed from: a */
    private static final char[] f23563a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* renamed from: a */
    public static String m27476a(File file, String str) {
        BufferedInputStream bufferedInputStream;
        Closeable closeable = null;
        if (file != null && file.exists()) {
            ?? isEmpty = TextUtils.isEmpty(str);
            try {
                if (isEmpty == 0) {
                    try {
                        bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                        try {
                            Mac mac = Mac.getInstance("HmacSHA1");
                            mac.init(new SecretKeySpec(str.getBytes("utf-8"), "HmacSHA1"));
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int read = bufferedInputStream.read(bArr);
                                if (read <= -1) {
                                    break;
                                }
                                mac.update(bArr, 0, read);
                            }
                            char[] m27479a = m27479a(mac.doFinal());
                            if (m27479a != null && m27479a.length > 0) {
                                String str2 = new String(m27479a);
                                C6378c.m27470a(bufferedInputStream);
                                return str2;
                            }
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            C6378c.m27470a(bufferedInputStream);
                            return null;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        bufferedInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        C6378c.m27470a(closeable);
                        throw th;
                    }
                    C6378c.m27470a(bufferedInputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                closeable = isEmpty;
            }
        }
        return null;
    }

    /* renamed from: a */
    public static String m27477a(String str, String str2) {
        try {
            return m27478a(str.getBytes("utf-8"), str2);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static String m27478a(byte[] bArr, String str) {
        if (bArr != null && !TextUtils.isEmpty(str)) {
            try {
                Mac mac = Mac.getInstance("HmacSHA1");
                mac.init(new SecretKeySpec(str.getBytes("utf-8"), "HmacSHA1"));
                char[] m27479a = m27479a(mac.doFinal(bArr));
                if (m27479a != null) {
                    return new String(m27479a);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private static char[] m27479a(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length << 1];
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i + 1;
            char[] cArr2 = f23563a;
            cArr[i] = cArr2[(bArr[i2] & 240) >>> 4];
            i = i3 + 1;
            cArr[i3] = cArr2[bArr[i2] & C6510cb.f24269m];
        }
        return cArr;
    }
}
