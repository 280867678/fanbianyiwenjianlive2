package e.n.a.j;

import java.security.MessageDigest;

/* compiled from: AesCfbUtil.java */
/* loaded from: classes.dex */
public class a {
    public static byte[] a(String str) {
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
}
