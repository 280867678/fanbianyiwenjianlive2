package b.c.a;

import android.util.Base64;

/* renamed from: b.c.a.a  reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public class C0092a {
    public static String a(String str, byte[] bArr) {
        byte[] decode = Base64.decode(str, 0);
        for (int i = 0; i < decode.length; i++) {
            decode[i] = (byte) (decode[i] ^ bArr[i % bArr.length]);
        }
        return new String(decode);
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        for (int i = 0; i < bArr.length; i++) {
            bArr[i] = (byte) (bArr[i] ^ bArr2[i % bArr2.length]);
        }
        return Base64.encode(bArr, 0);
    }
}
