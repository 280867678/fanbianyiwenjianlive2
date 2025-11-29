package tencent.p421mp;

import android.util.Base64;
import java.nio.charset.Charset;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;
import tencent.p127dc.C1515a1;

/* renamed from: tencent.mp.b */
/* loaded from: classes.dex */
public class YouShouGenerateRequestTokenUtil {

    /* renamed from: a */
    public static RSAPublicKey f13954a;

    static {
        RSAPublicKey rSAPublicKey = null;
        try {
            try {
                PublicKey generatePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCie8I34z6clXueDU+Ogc4XBaIDOmZ/Gb9A8a633j6JQLL/XLNWukGPdPhNjIdqf2qB7Hx7V4cxxdU/YfMKptghP3wmgYeB/xWbU8ZIEiNJYPbNnJdSf/i2EITUD3fZ848BfpkjYt9Th0AWyIi0cEzsTMK2IB81SNZnY4wEO9/NiQIDAQAB", 2)));
                if (!(generatePublic instanceof RSAPublicKey)) {
                    generatePublic = null;
                }
                rSAPublicKey = (RSAPublicKey) generatePublic;
            } catch (Exception e) {
                e.printStackTrace();
            }
            f13954a = rSAPublicKey;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static String m6996a() {
        String str = C1515a1.f7520c + '_' + (System.currentTimeMillis() / 1000) + '_' + C1515a1.f7523f;
        try {
            RSAPublicKey rSAPublicKey = f13954a;
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, rSAPublicKey);
            return new String(Base64.encode(cipher.doFinal(str.getBytes(Charset.forName("utf-8"))), 2), Charset.forName("UTF-8"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
