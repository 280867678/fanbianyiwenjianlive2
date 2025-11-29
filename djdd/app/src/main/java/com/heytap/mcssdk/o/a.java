package com.heytap.mcssdk.o;

import android.text.TextUtils;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Locale;

/* loaded from: classes.dex */
public class a {
    public static final String DES_KEY = "com.nearme.mcs";

    /* renamed from: a  reason: collision with root package name */
    private static final int f5362a = 16;

    private static String a() {
        byte[] b2 = b(c(m4391("屖徂ு\uffd1屛很்ﾍ屘很ஂﾒ屖從").intern()));
        return b2 != null ? new String(b2, Charset.forName(m4391("屠徹௪ￒ對").intern())) : "";
    }

    public static String a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return b.a(str, a());
            } catch (Exception e2) {
                e.b(m4391("屑很\u0bdfﾻ屐徎\u0bdeﾆ居徙\u0b81").intern() + e2.getMessage());
            }
        }
        return "";
    }

    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            if (hexString.length() == 1) {
                hexString = m4391("尅").intern() + hexString;
            }
            sb.append(hexString.toUpperCase(Locale.getDefault()));
        }
        return sb.toString();
    }

    public static String b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return b.b(str, a());
            } catch (Exception e2) {
                e.b(m4391("屑很\u0bdfﾺ屛徎\u0bdeﾆ居徙\u0b81").intern() + e2.getMessage());
            }
        }
        return "";
    }

    public static byte[] b(byte[] bArr) {
        int length = bArr.length % 2 == 0 ? bArr.length : bArr.length - 1;
        for (int i2 = 0; i2 < length; i2 += 2) {
            byte b2 = bArr[i2];
            int i3 = i2 + 1;
            bArr[i2] = bArr[i3];
            bArr[i3] = b2;
        }
        return bArr;
    }

    public static byte[] c(String str) {
        if (str == null) {
            return new byte[0];
        }
        try {
            return str.getBytes(m4391("屠徹௪ￒ對").intern());
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static byte[] d(String str) {
        if (str.length() <= 0) {
            return null;
        }
        byte[] bArr = new byte[str.length() / 2];
        for (int i2 = 0; i2 < str.length() / 2; i2++) {
            int i3 = i2 * 2;
            int i4 = i3 + 1;
            bArr[i2] = (byte) ((Integer.parseInt(str.substring(i3, i4), 16) * 16) + Integer.parseInt(str.substring(i4, i3 + 2), 16));
        }
        return bArr;
    }

    /* renamed from: ًًٌٌٍٍٍَََُُِّّّّْْْٕٕٖٟٕٓٓٝٔٞٛ٘ٛٞٞ٘ٔٝٞٝ  reason: not valid java name and contains not printable characters */
    private static String m4391(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 23605));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24557));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 2988));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًًٌٌٌٍٍٍَُِّّٕٕٟٖٟٖٖٖٖٚٚٗٞٚٓٛ٘ٓٚٙ٘ٚٔٓ  reason: not valid java name and contains not printable characters */
    private static int m4392(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1578632106;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
