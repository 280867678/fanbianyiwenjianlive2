package tencent.p811zc;

import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* renamed from: tencent.zc.a */
/* loaded from: classes.dex */
public class YaBoPicDecoder {

    /* renamed from: a */
    public static Cipher f27446a;

    static {
        try {
            f27446a = Cipher.getInstance("AES/CBC/NoPadding");
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
        } catch (NoSuchPaddingException e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static byte[] m103a(String str) {
        if (str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        int length = str.length() / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            int parseInt = Integer.parseInt(str.substring(i2, i3), 16);
            bArr[i] = (byte) (Integer.parseInt(str.substring(i3, i2 + 2), 16) + (parseInt * 16));
        }
        return bArr;
    }
}
