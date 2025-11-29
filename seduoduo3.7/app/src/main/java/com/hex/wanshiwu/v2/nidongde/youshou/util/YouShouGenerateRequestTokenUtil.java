package com.hex.wanshiwu.v2.nidongde.youshou.util;

import android.util.Base64;
import com.hex.wanshiwu.v2.config.AppConst;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* renamed from: com.hex.wanshiwu.v2.nidongde.youshou.util.YouShouGenerateRequestTokenUtil */
/* loaded from: classes2.dex */
public class YouShouGenerateRequestTokenUtil {

    /* renamed from: a */
    public static RSAPublicKey f32104a;

    static {
        try {
            f32104a = m9449a();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m9448a(String str, String str2) {
        try {
            return m9447a(str + '_' + (System.currentTimeMillis() / 1000) + '_' + str2, f32104a);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static String m9446b() {
        return m9448a(AppConst.YouShouConfig.f28992c, AppConst.YouShouConfig.f28995f);
    }

    /* renamed from: a */
    public static String m9447a(String str, RSAPublicKey rSAPublicKey) throws Exception {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, rSAPublicKey);
        return new String(Base64.encode(cipher.doFinal(str.getBytes(Charset.forName("utf-8"))), 2), Charset.forName("UTF-8"));
    }

    /* renamed from: a */
    public static RSAPublicKey m9449a() throws Exception {
        try {
            PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCie8I34z6clXueDU+Ogc4XBaIDOmZ/Gb9A8a633j6JQLL/XLNWukGPdPhNjIdqf2qB7Hx7V4cxxdU/YfMKptghP3wmgYeB/xWbU8ZIEiNJYPbNnJdSf/i2EITUD3fZ848BfpkjYt9Th0AWyIi0cEzsTMK2IB81SNZnY4wEO9/NiQIDAQAB", 2)));
            if (!(generatePublic instanceof RSAPublicKey)) {
                generatePublic = null;
            }
            return (RSAPublicKey) generatePublic;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
