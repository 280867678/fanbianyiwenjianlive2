package tencent.p224ge;

import android.util.Base64;

/* renamed from: tencent.ge.a */
/* loaded from: classes.dex */
public class BangBangTang_n {
    /* renamed from: a */
    public static String m8433a(String str) {
        try {
            byte[] decode = Base64.decode(str.getBytes(), 0);
            byte[] bArr = new byte[decode.length - 8];
            byte[] bArr2 = new byte[8];
            System.arraycopy(decode, 0, bArr2, 0, 8);
            int length = decode.length - 8;
            for (int i = 0; i < length; i++) {
                bArr[i + 0] = (byte) (bArr2[i % 8] ^ decode[i + 8]);
            }
            return new String(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
}
