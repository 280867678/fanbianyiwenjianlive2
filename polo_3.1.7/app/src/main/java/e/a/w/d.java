package e.a.w;

import com.amazonaws.util.Base64;

/* compiled from: BinaryUtils.java */
/* loaded from: classes.dex */
public class d {
    public static String a(byte[] bArr) {
        return Base64.encodeAsString(bArr);
    }

    public static String b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2);
            if (hexString.length() == 1) {
                sb.append("0");
            } else if (hexString.length() == 8) {
                hexString = hexString.substring(6);
            }
            sb.append(hexString);
        }
        return m.a(sb.toString());
    }

    public static byte[] a(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str);
    }

    public static byte[] b(String str) {
        byte[] bArr = new byte[(str.length() + 1) / 2];
        int i2 = 0;
        int i3 = 0;
        while (i2 < str.length()) {
            int i4 = i2 + 2;
            i3++;
            bArr[i3] = (byte) Integer.parseInt(str.substring(i2, i4), 16);
            i2 = i4;
        }
        return bArr;
    }
}
