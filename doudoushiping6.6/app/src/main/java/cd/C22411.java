package cd;

import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̖̖̙̗̗̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22411 {

    /* renamed from: ̖̖̙̖̙̗̖  reason: not valid java name and contains not printable characters */
    private static final String f68061 = "default_secret_key";

    /* renamed from: ̖̙̙̙̗̗̖  reason: not valid java name and contains not printable characters */
    private Cipher f68062;

    /* renamed from: ̙̙̖̗̖̙̗  reason: not valid java name and contains not printable characters */
    private Cipher f68063;

    public static String decode(String str, String str2) {
        try {
            return new C22411(str).decrypt(str2);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public C22411() {
        this(CryptoBox.decrypt("251DF560A41CE6C33C769746E5C41AD2FB519A0383624D74"));
    }

    public C22411(String str) {
        this.f68063 = null;
        this.f68062 = null;
        try {
            Key key = m69544(str.getBytes());
            this.f68063 = Cipher.getInstance(CryptoBox.decrypt("1ECB0634EB286FA6"));
            this.f68063.init(1, key);
            this.f68062 = Cipher.getInstance(CryptoBox.decrypt("1ECB0634EB286FA6"));
            this.f68062.init(2, key);
        } catch (Exception unused) {
        }
    }

    public String decrypt(String str) throws Exception {
        return new String(m69545(m72731(str)));
    }

    /* renamed from: ̖ */
    public byte[] m69545(byte[] bArr) throws Exception {
        return this.f68062.doFinal(bArr);
    }

    /* renamed from: ̗̙ */
    public static String m69543(byte[] bArr) throws Exception {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i : bArr) {
            while (i < 0) {
                i += 256;
            }
            if (i < 16) {
                stringBuffer.append(CryptoBox.decrypt("16ABC304991985C4"));
            }
            stringBuffer.append(Integer.toString(i, 16));
        }
        return stringBuffer.toString();
    }

    /* renamed from: ̗̗̙̙  reason: not valid java name and contains not printable characters */
    public static byte[] m72731(String str) throws Exception {
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        byte[] bArr = new byte[length / 2];
        for (int i = 0; i < length; i += 2) {
            bArr[i / 2] = (byte) Integer.parseInt(new String(bytes, i, 2), 16);
        }
        return bArr;
    }

    /* renamed from: ̗̗ */
    private Key m69544(byte[] bArr) throws Exception {
        byte[] bArr2 = new byte[8];
        for (int i = 0; i < bArr.length && i < bArr2.length; i++) {
            bArr2[i] = bArr[i];
        }
        return new SecretKeySpec(bArr2, CryptoBox.decrypt("1ECB0634EB286FA6"));
    }
}
