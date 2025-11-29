package com.hex.wanshiwu.v2.nidongde.youshou.util;

import android.util.Base64;
import com.hex.wanshiwu.v2.config.AppConst;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouDecryptUtil */
/* loaded from: classes2.dex */
public class YouShouDecryptUtil {

    /* renamed from: a */
    public static final Charset f32103a = Charset.forName("UTF-8");

    /* renamed from: a */
    public static String m9455a(String str, String str2, String str3) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(f32103a), "AES");
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes(f32103a));
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new String(cipher.doFinal(Base64.decode(str3, 2)), f32103a);
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m9456a(String str) throws Exception {
        String a = m9455a(AppConst.YouShouConfig.f28993d, AppConst.YouShouConfig.f28994e, str.substring(0, 1344));
        return Base64.decode((a + str.substring(1344)).getBytes(), 2);
    }
}
