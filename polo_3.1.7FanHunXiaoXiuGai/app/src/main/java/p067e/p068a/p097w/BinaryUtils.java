package p067e.p068a.p097w;

import com.amazonaws.util.Base64;

/* renamed from: e.a.w.d */
/* loaded from: classes.dex */
public class BinaryUtils {
    /* renamed from: a */
    public static String m10496a(byte[] bArr) {
        return Base64.encodeAsString(bArr);
    }

    /* renamed from: b */
    public static String m10494b(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b);
            if (hexString.length() == 1) {
                sb.append("0");
            } else if (hexString.length() == 8) {
                hexString = hexString.substring(6);
            }
            sb.append(hexString);
        }
        return StringUtils.m10466a(sb.toString());
    }

    /* renamed from: a */
    public static byte[] m10497a(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str);
    }

    /* renamed from: b */
    public static byte[] m10495b(String str) {
        byte[] bArr = new byte[(str.length() + 1) / 2];
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 2;
            i2++;
            bArr[i2] = (byte) Integer.parseInt(str.substring(i, i3), 16);
            i = i3;
        }
        return bArr;
    }
}
