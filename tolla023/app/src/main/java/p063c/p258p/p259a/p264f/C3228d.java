package p063c.p258p.p259a.p264f;

import com.umeng.analytics.pro.C6879cb;
import java.security.MessageDigest;

/* renamed from: c.p.a.f.d */
/* loaded from: classes.dex */
public class C3228d {

    /* renamed from: a */
    private static final char[] f13284a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: a */
    private static String m15826a(String str, String str2) {
        try {
            byte[] m15823d = m15823d(str.getBytes(), str2.getBytes());
            return m15823d != null ? m15825b(m15823d) : "0000000000000000";
        } catch (Exception e) {
            C3234h.m15808e("", e);
            return "0000000000000000";
        }
    }

    /* renamed from: b */
    private static String m15825b(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            char[] cArr = f13284a;
            sb.append(cArr[(bArr[i] & 240) >>> 4]);
            sb.append(cArr[bArr[i] & C6879cb.f27188m]);
        }
        return sb.toString();
    }

    /* renamed from: c */
    private static byte[] m15824c(byte[] bArr) {
        if (bArr != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(bArr);
                return messageDigest.digest();
            } catch (Exception e) {
                C3234h.m15809d("", e, new Object[0]);
                return null;
            }
        }
        return null;
    }

    /* renamed from: d */
    private static byte[] m15823d(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[64];
        byte[] bArr4 = new byte[64];
        for (int i = 0; i < 64; i++) {
            bArr3[i] = 54;
            bArr4[i] = 92;
        }
        byte[] bArr5 = new byte[64];
        if (bArr.length > 64) {
            bArr = m15824c(bArr);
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
        byte[] m15824c = m15824c(bArr7);
        byte[] bArr8 = new byte[64];
        for (int i6 = 0; i6 < 64; i6++) {
            bArr8[i6] = (byte) (bArr5[i6] ^ bArr4[i6]);
        }
        byte[] bArr9 = new byte[m15824c.length + 64];
        for (int i7 = 0; i7 < 64; i7++) {
            bArr9[i7] = bArr8[i7];
        }
        for (int i8 = 0; i8 < m15824c.length; i8++) {
            bArr9[i8 + 64] = m15824c[i8];
        }
        return m15824c(bArr9);
    }

    /* renamed from: e */
    public static String m15822e(String str) {
        return m15826a(m15821f(), str);
    }

    /* renamed from: f */
    private static String m15821f() {
        byte[] bytes = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn".getBytes();
        for (byte b = 0; b < 32; b = (byte) (b + 1)) {
            try {
                bytes[b] = (byte) (bytes[b] + b);
            } catch (Exception unused) {
                return null;
            }
        }
        return m15825b(bytes);
    }
}
