package e.f.a.d;

import com.flurry.android.Constants;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.slzhibo.library.utils.litepal.util.cipher.AESCrypt;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Cfb_256crypt.java */
/* loaded from: classes.dex */
public class e {
    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + bArr2.length];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, bArr.length, bArr2.length);
        return bArr3;
    }

    public static String b(String str, String str2) {
        try {
            Cipher instance = Cipher.getInstance("AES/CFB/NoPadding");
            byte[][] a2 = a(32, 16, null, str.getBytes("UTF-8"), 0);
            instance.init(1, new SecretKeySpec(a2[0], LitePalSupport.AES), new IvParameterSpec(a2[1]));
            return b(a(instance.getIV(), instance.doFinal(str2.getBytes("UTF-8"))));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String a(String str, String str2) {
        try {
            byte[] b2 = b(str2);
            byte[] copyOfRange = Arrays.copyOfRange(b2, 0, 16);
            byte[] copyOfRange2 = Arrays.copyOfRange(b2, 16, b2.length);
            byte[][] a2 = a(32, 16, null, str.getBytes("UTF-8"), 0);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(copyOfRange);
            SecretKeySpec secretKeySpec = new SecretKeySpec(a2[0], LitePalSupport.AES);
            Cipher instance = Cipher.getInstance("AES/CFB/NoPadding");
            instance.init(2, secretKeySpec, ivParameterSpec);
            return new String(instance.doFinal(copyOfRange2), "UTF-8");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static byte[] b(String str) {
        if (str == null) {
            return null;
        }
        int length = str.length();
        if (length % 2 == 1) {
            return null;
        }
        int i2 = length / 2;
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 != i2; i3++) {
            int i4 = i3 * 2;
            bArr[i3] = (byte) Integer.parseInt(str.substring(i4, i4 + 2), 16);
        }
        return bArr;
    }

    public static String b(byte[] bArr) {
        String str = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & Constants.UNKNOWN);
            str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
        }
        return str.toUpperCase();
    }

    public static byte[][] a(int i2, int i3, byte[] bArr, byte[] bArr2, int i4) throws Exception {
        byte[] digest;
        MessageDigest instance = MessageDigest.getInstance("md5");
        byte[] bArr3 = new byte[i2];
        byte[] bArr4 = new byte[i3];
        byte[][] bArr5 = {bArr3, bArr4};
        if (bArr2 == null) {
            return bArr5;
        }
        byte[] bArr6 = null;
        int i5 = i3;
        int i6 = 0;
        int i7 = 0;
        int i8 = i2;
        int i9 = 0;
        while (true) {
            instance.reset();
            i9++;
            if (i9 > 0) {
                instance.update(bArr6);
            }
            instance.update(bArr2);
            if (bArr != null) {
                instance.update(bArr, 0, 8);
            }
            digest = instance.digest();
            for (int i10 = 1; i10 < i4; i10++) {
                instance.reset();
                instance.update(digest);
                digest = instance.digest();
            }
            int i11 = 0;
            if (i8 > 0) {
                while (i8 != 0 && i11 != digest.length) {
                    i6++;
                    bArr3[i6] = digest[i11];
                    i8--;
                    i11++;
                }
            }
            if (i5 > 0 && i11 != digest.length) {
                while (i5 != 0 && i11 != digest.length) {
                    i7++;
                    bArr4[i7] = digest[i11];
                    i5--;
                    i11++;
                }
            }
            if (i8 == 0 && i5 == 0) {
                break;
            }
            bArr6 = digest;
        }
        for (int i12 = 0; i12 < digest.length; i12++) {
            digest[i12] = 0;
        }
        return bArr5;
    }

    public static String a(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(AESCrypt.HASH_ALGORITHM);
            instance.update(str.getBytes("UTF-8"));
            return a(instance.digest());
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return "";
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return "";
        }
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & Constants.UNKNOWN);
            if (hexString.length() == 1) {
                stringBuffer.append("0");
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }
}
