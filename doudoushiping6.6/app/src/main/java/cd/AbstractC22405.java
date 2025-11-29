package cd;

import com.cloudinject.feature.ann.Dex2C;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import rxc.internal.operators.CryptoBox;

@Dex2C
/* renamed from: cd.̖̖̙̗̖̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
abstract class AbstractC22405 {

    /* renamed from: ̖̖̖̖̗̖̗  reason: not valid java name and contains not printable characters */
    private SecretKey f68057;

    /* renamed from: ̙̙̖̖̖̙̖  reason: not valid java name and contains not printable characters */
    private IvParameterSpec f68058;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC22405(String str) {
        try {
            this.f68057 = SecretKeyFactory.getInstance(CryptoBox.decrypt("1ECB0634EB286FA6")).generateSecret(new DESKeySpec(str.getBytes(CryptoBox.decrypt("20CDEC9616F5F551"))));
            this.f68058 = new IvParameterSpec(str.getBytes(CryptoBox.decrypt("20CDEC9616F5F551")));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: ̗̙̖̖  reason: not valid java name and contains not printable characters */
    public String m72726(String str) {
        try {
            Cipher cipher = Cipher.getInstance(CryptoBox.decrypt("BB3AE5B4ADE05F0F33D0CC501340A409D6DF4929754A0073"));
            cipher.init(1, this.f68057, this.f68058);
            return m69551(cipher.doFinal(str.getBytes(CryptoBox.decrypt("20CDEC9616F5F551"))));
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String decrypt(String str) {
        try {
            Cipher cipher = Cipher.getInstance(CryptoBox.decrypt("BB3AE5B4ADE05F0F33D0CC501340A409D6DF4929754A0073"));
            cipher.init(2, this.f68057, this.f68058);
            return new String(cipher.doFinal(hex2Byte(str.getBytes(CryptoBox.decrypt("20CDEC9616F5F551")))), CryptoBox.decrypt("20CDEC9616F5F551"));
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: ̗ */
    private String m69551(byte[] bArr) {
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            str = hexString.length() == 1 ? str + CryptoBox.decrypt("16ABC304991985C4") + hexString : str + hexString;
        }
        return str.toUpperCase();
    }

    private byte[] hex2Byte(byte[] bArr) {
        if (bArr.length % 2 != 0) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length / 2];
        for (int i = 0; i < bArr.length; i += 2) {
            bArr2[i / 2] = (byte) Integer.parseInt(new String(bArr, i, 2), 16);
        }
        return bArr2;
    }
}
