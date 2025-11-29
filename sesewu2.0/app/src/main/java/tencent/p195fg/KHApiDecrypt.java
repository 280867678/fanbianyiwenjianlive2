package tencent.p195fg;

import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: tencent.fg.a */
/* loaded from: classes.dex */
public class KHApiDecrypt {
    /* renamed from: a */
    public static String m8569a(String str) {
        try {
            return new String(m8568b(Base64.decode(str, 2), "sAXG875KLDdx2Adx".getBytes("UTF-8"), 2), "UTF-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* renamed from: b */
    public static byte[] m8568b(byte[] bArr, byte[] bArr2, int i) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
        IvParameterSpec ivParameterSpec = new IvParameterSpec("FW2#AdCVGYHasxs6".getBytes("UTF-8"));
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(i, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }
}
