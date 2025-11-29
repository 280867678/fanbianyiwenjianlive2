package tencent.p722wg;

import android.util.Base64;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p562rb.OkHttpUtils;

/* renamed from: tencent.wg.a */
/* loaded from: classes.dex */
public class KuaiGouDecryptUtil {
    /* renamed from: a */
    public static byte[] m1788a(byte[] bArr) {
        byte[] bArr2;
        try {
            String str = new String(bArr);
            int length = str.length();
            if (length % 2 == 1) {
                bArr2 = null;
            } else {
                int i = length / 2;
                bArr2 = new byte[i];
                for (int i2 = 0; i2 != i; i2++) {
                    int i3 = i2 * 2;
                    bArr2[i2] = (byte) Integer.parseInt(str.substring(i3, i3 + 2), 16);
                }
            }
            byte[] copyOfRange = Arrays.copyOfRange(bArr2, 0, 16);
            byte[] copyOfRange2 = Arrays.copyOfRange(bArr2, 16, bArr2.length);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(copyOfRange);
            SecretKeySpec secretKeySpec = new SecretKeySpec(OkHttpUtils.m3787h(32, 16, null, "e79465cfbbimgkcusimcuekd3b066a6e".getBytes("UTF-8"), 0)[0], "AES");
            Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(copyOfRange2);
        } catch (Exception e) {
            e.printStackTrace();
            return bArr;
        }
    }

    /* renamed from: b */
    public static String m1787b(String str) {
        try {
            if (str.length() != 0) {
                byte[] decode = Base64.decode(str, 0);
                if (decode.length != 0) {
                    byte[] bytes = "vEg@fe52!fY(de/d".getBytes();
                    byte[] bArr = new byte[16];
                    for (int i = 0; i < bytes.length && i < 16; i++) {
                        bArr[i] = bytes[i];
                    }
                    SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                    Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
                    cipher.init(2, secretKeySpec);
                    return new String(cipher.doFinal(decode));
                }
                throw new Exception("none byte");
            }
            throw new Exception("none string");
        } catch (Exception unused) {
            return "";
        }
    }
}
