package tencent.frame;

import android.app.Activity;
import android.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public class j extends Activity {
    /* renamed from:   reason: not valid java name and contains not printable characters */
    public static String m6063xd741d51(String str, String str2) {
        try {
            Cipher instance = Cipher.getInstance("AES/CFB/NoPadding");
            instance.init(1, new SecretKeySpec(str.getBytes(), "AES"), new IvParameterSpec(new byte[instance.getBlockSize()]));
            return Base64.encodeToString(instance.doFinal(str2.getBytes()), 0);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from:   reason: not valid java name and contains not printable characters */
    public static String m6064xf7aa0f14(String str, String str2) {
        try {
            byte[] decode = Base64.decode(str2.getBytes(), 0);
            Cipher instance = Cipher.getInstance("AES/CFB/NoPadding");
            instance.init(2, new SecretKeySpec(str.getBytes(), "AES"), new IvParameterSpec(new byte[instance.getBlockSize()]));
            return new String(instance.doFinal(decode), "UTF-8");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
