package tencent.p723wh;

import android.util.Base64;
import java.security.SecureRandom;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import tencent.p468oa.C4098j;
import tencent.p583s1.outline;

/* renamed from: tencent.wh.a */
/* loaded from: classes.dex */
public class LTRequestUtil {
    /* renamed from: a */
    public static String m1786a(Map<String, String> map, Boolean bool) {
        String str;
        String str2;
        String h = new C4098j().m5363h(map);
        byte[] decode = Base64.decode(bool.booleanValue() ? "euZN1Gg3JIwWOEWhmE7C4l5dSSRU34fyuPMXjtuoqVs" : "MzY3ZmEzNzBhZjRjODJmNWU4Y2ViMmI5ZTQ1Mjc1YTA=", 0);
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        try {
            str = Base64.encodeToString(bArr, 0).trim();
        } catch (NullPointerException e) {
            e.printStackTrace();
            str = "";
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(decode, "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            str2 = Base64.encodeToString(cipher.doFinal(h.getBytes("UTF-8")), 2);
        } catch (Exception e2) {
            e2.printStackTrace();
            str2 = null;
        }
        return outline.m3661E(str, ".", str2);
    }
}
