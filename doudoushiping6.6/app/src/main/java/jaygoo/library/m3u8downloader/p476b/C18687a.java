package jaygoo.library.m3u8downloader.p476b;

import com.amazonaws.services.p092s3.internal.crypto.JceEncryptionConstants;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: jaygoo.library.m3u8downloader.b.a */
/* loaded from: classes.dex */
public class C18687a {

    /* renamed from: a */
    public static final String f59432a = "UTF-8";

    /* renamed from: a */
    public static String m14885a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                hexString = '0' + hexString;
            }
            stringBuffer.append(hexString.toUpperCase());
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static byte[] m14888a(String str) {
        if (str.length() < 1) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i = 0; i < str.length() / 2; i++) {
            int i2 = i * 2;
            int i3 = i2 + 1;
            bArr[i] = (byte) ((Integer.parseInt(str.substring(i2, i3), 16) * 16) + Integer.parseInt(str.substring(i3, i2 + 2), 16));
        }
        return bArr;
    }

    /* renamed from: a */
    public static String m14889a() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance(JceEncryptionConstants.f8529a);
        keyGenerator.init(128);
        return m14885a(keyGenerator.generateKey().getEncoded());
    }

    /* renamed from: a */
    public static byte[] m14887a(String str, String str2) throws Exception {
        return m14886a(str, str2.getBytes());
    }

    /* renamed from: a */
    public static byte[] m14886a(String str, byte[] bArr) throws Exception {
        if (str == null) {
            return bArr;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(m14888a(str), JceEncryptionConstants.f8529a);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8529a);
        cipher.init(1, secretKeySpec);
        return cipher.doFinal(bArr);
    }

    /* renamed from: b */
    public static byte[] m14884b(String str, String str2) throws Exception {
        return m14883b(str, str2.getBytes());
    }

    /* renamed from: b */
    public static byte[] m14883b(String str, byte[] bArr) throws Exception {
        if (str == null) {
            return bArr;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(m14888a(str), JceEncryptionConstants.f8529a);
        Cipher cipher = Cipher.getInstance(JceEncryptionConstants.f8529a);
        cipher.init(2, secretKeySpec);
        return cipher.doFinal(bArr);
    }
}
