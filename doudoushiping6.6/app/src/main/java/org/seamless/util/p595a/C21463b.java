package org.seamless.util.p595a;

import com.umeng.commonsdk.proguard.C16075n;
import java.io.UnsupportedEncodingException;

/* renamed from: org.seamless.util.a.b */
/* loaded from: classes.dex */
public final class C21463b {

    /* renamed from: a */
    private static final int f66331a = 255;

    /* renamed from: b */
    private static final int f66332b = 16;

    /* renamed from: c */
    private static byte[] f66333c = new byte[255];

    /* renamed from: d */
    private static byte[] f66334d = new byte[16];

    static {
        for (int i = 0; i < 255; i++) {
            f66333c[i] = -1;
        }
        for (int i2 = 57; i2 >= 48; i2--) {
            f66333c[i2] = (byte) (i2 - 48);
        }
        for (int i3 = 70; i3 >= 65; i3--) {
            f66333c[i3] = (byte) ((i3 - 65) + 10);
        }
        for (int i4 = 102; i4 >= 97; i4--) {
            f66333c[i4] = (byte) ((i4 - 97) + 10);
        }
        for (int i5 = 0; i5 < 10; i5++) {
            f66334d[i5] = (byte) (i5 + 48);
        }
        for (int i6 = 10; i6 <= 15; i6++) {
            f66334d[i6] = (byte) ((i6 + 65) - 10);
        }
    }

    /* renamed from: a */
    static boolean m1399a(byte b) {
        return f66333c[b] != -1;
    }

    /* renamed from: a */
    public static String m1396a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return new String(m1393b(bArr));
    }

    /* renamed from: a */
    public static String m1395a(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        String str2 = new String(m1393b(bArr));
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (char c : str2.toCharArray()) {
            sb.append(c);
            if (i == 2) {
                sb.append(str);
                i = 1;
            } else {
                i++;
            }
        }
        sb.deleteCharAt(sb.length() - 1);
        return sb.toString();
    }

    /* renamed from: a */
    public static byte[] m1398a(String str) {
        return m1391c(str.getBytes());
    }

    /* renamed from: a */
    public static byte[] m1397a(String str, String str2) {
        return m1391c(str.replaceAll(str2, "").getBytes());
    }

    /* renamed from: b */
    public static byte[] m1393b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        byte[] bArr2 = new byte[length * 2];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            byte[] bArr3 = f66334d;
            bArr2[i2] = bArr3[(bArr[i] >> 4) & 15];
            bArr2[i2 + 1] = bArr3[bArr[i] & C16075n.f50006m];
        }
        return bArr2;
    }

    /* renamed from: c */
    public static byte[] m1391c(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        int length = bArr.length;
        if (length % 2 != 0) {
            return null;
        }
        int i = length / 2;
        byte[] bArr2 = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            if (m1399a(bArr[i3])) {
                int i4 = i3 + 1;
                if (m1399a(bArr[i4])) {
                    byte[] bArr3 = f66333c;
                    bArr2[i2] = (byte) ((bArr3[bArr[i3]] << 4) | bArr3[bArr[i4]]);
                }
            }
            return null;
        }
        return bArr2;
    }

    /* renamed from: b */
    public static String m1394b(String str) {
        byte[] bArr;
        if (str == null) {
            return null;
        }
        try {
            bArr = m1391c(str.getBytes("utf-8"));
        } catch (UnsupportedEncodingException unused) {
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return new String(bArr);
    }

    /* renamed from: c */
    public static String m1392c(String str) {
        byte[] bArr;
        if (str == null) {
            return null;
        }
        try {
            bArr = m1393b(str.getBytes("utf-8"));
        } catch (UnsupportedEncodingException unused) {
            bArr = null;
        }
        if (bArr == null) {
            return null;
        }
        return new String(bArr);
    }
}
