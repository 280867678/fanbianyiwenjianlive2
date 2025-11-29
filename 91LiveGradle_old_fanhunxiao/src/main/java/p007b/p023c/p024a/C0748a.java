package p007b.p023c.p024a;

import android.util.Base64;

/* renamed from: b.c.a.a */
public class C0748a {
    /* renamed from: a */
    public static String m515a(String str, byte[] bArr) {
        byte[] decode = Base64.decode(str, 0);
        for (int i = 0; i < decode.length; i++) {
            decode[i] = (byte) (decode[i] ^ bArr[i % bArr.length]);
        }
        return new String(decode);
    }

    /* renamed from: a */
    public static byte[] m516a(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        return Base64.encode(bArr, 0);
    }
}
