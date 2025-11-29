package p063c.p254o.p255a.p260f;

import com.umeng.analytics.pro.C6510cb;
import java.security.MessageDigest;

/* renamed from: c.o.a.f.d */
/* loaded from: classes.dex */
public class C3181d {

    /* renamed from: a */
    private static final char[] f13223a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    private static String m14941a(String str, String str2) {
        try {
            byte[] m14944d = m14944d(str.getBytes(), str2.getBytes());
            return m14944d != null ? m14942b(m14944d) : "0000000000000000";
        } catch (Exception e) {
            C3187h.m14959e("", e);
            return "0000000000000000";
        }
    }

    /* renamed from: b */
    private static String m14942b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = f13223a;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & C6510cb.f24269m]);
        }
        return sb.toString();
    }

    /* renamed from: c */
    private static byte[] m14943c(byte[] bArr) {
        if (bArr != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (Exception e) {
                C3187h.m14958d("", e, new Object[0]);
                return null;
            }
        }
        return null;
    }

    /* renamed from: d */
    private static byte[] m14944d(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        for (int i = 0; i < 64; i++) {
            bArr3[i] = 54;
            bArr4[i] = 92;
        }
        byte[] bArr5 = new byte[64];
        if (bArr.length > 64) {
            bArr = m14943c(bArr);
        }
        for (int i2 = 0; i2 < bArr.length; i2++) {
            bArr5[i2] = bArr[i2];
        }
        if (bArr.length < 64) {
            for (int length = bArr.length; length < 64; length++) {
                bArr5[length] = 0;
            }
        }
        byte[] bArr6 = new byte[64];
        for (int i3 = 0; i3 < 64; i3++) {
            bArr6[i3] = (byte) (bArr5[i3] ^ bArr3[i3]);
        }
        byte[] bArr7 = new byte[bArr2.length + 64];
        for (int i4 = 0; i4 < 64; i4++) {
            bArr7[i4] = bArr6[i4];
        }
        for (int i5 = 0; i5 < bArr2.length; i5++) {
            bArr7[i5 + 64] = bArr2[i5];
        }
        byte[] m14943c = m14943c(bArr7);
        byte[] bArr8 = new byte[64];
        for (int i6 = 0; i6 < 64; i6++) {
            bArr8[i6] = (byte) (bArr5[i6] ^ bArr4[i6]);
        }
        byte[] bArr9 = new byte[m14943c.length + 64];
        for (int i7 = 0; i7 < 64; i7++) {
            bArr9[i7] = bArr8[i7];
        }
        for (int i8 = 0; i8 < m14943c.length; i8++) {
            bArr9[i8 + 64] = m14943c[i8];
        }
        return m14943c(bArr9);
    }

    /* renamed from: e */
    public static String m14945e(String str) {
        return m14941a(m14946f(), str);
    }

    /* renamed from: f */
    private static String m14946f() {
        byte[] bytes = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn".getBytes();
        for (byte b = 0; b < 32; b = (byte) (b + 1)) {
            try {
                bytes[b] = (byte) (bytes[b] + b);
            } catch (Exception unused) {
                return null;
            }
        }
        return m14942b(bytes);
    }
}
