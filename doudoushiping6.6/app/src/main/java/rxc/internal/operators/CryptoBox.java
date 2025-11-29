package rxc.internal.operators;

import com.cloudinject.feature.App;
import com.cloudinject.feature.ann.Dex2C;
import javax.crypto.Cipher;

/* loaded from: classes6.dex */
public class CryptoBox {
    @Dex2C
    public static String decrypt(String str) {
        try {
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(2, App.f69796, App.f69808);
            return new String(cipher.doFinal(hex2Byte(str.getBytes("UTF-8"))), "UTF-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    @Dex2C
    public static String decrypt2(String str) {
        try {
            Cipher cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
            cipher.init(2, App.f69810, App.f69800);
            return new String(cipher.doFinal(hex2Byte(str.getBytes("UTF-8"))), "UTF-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static byte[] hex2Byte(byte[] bArr) {
        if (bArr.length % 2 != 0) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length / 2];
        for (int i = 0; i < bArr.length; i += 2) {
            bArr2[i / 2] = (byte) Integer.parseInt(new String(bArr, i, 2), 16);
        }
        return bArr2;
    }
}
