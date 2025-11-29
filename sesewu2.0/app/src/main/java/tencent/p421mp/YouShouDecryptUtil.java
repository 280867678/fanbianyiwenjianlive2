package tencent.p421mp;

import android.util.Base64;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: tencent.mp.a */
/* loaded from: classes.dex */
public class YouShouDecryptUtil {

    /* renamed from: a */
    public static final Charset f13953a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static String m6997a(String str, String str2, String str3) {
        try {
            Charset charset = f13953a;
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(charset), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes(charset));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str3, 2)), charset);
        } catch (Exception unused) {
            return "";
        }
    }
}
