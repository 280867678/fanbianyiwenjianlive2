package com.duoduo.util.s0;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: SHA.java */
/* loaded from: classes.dex */
public class d {
    public static byte[] a(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(m4086("叏\ud88d䄴ￒ厮\ud8f0䅃").intern());
            instance.update(str.getBytes(m4086("叉\ud891䄳ￒ厤").intern()));
            return instance.digest();
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e3) {
            e3.printStackTrace();
            return null;
        }
    }

    /* renamed from: ًًًًٍٍََُُّّّّْْْٜٟٟٟٕٟٝٗٚٗ٘ٚٗٞٙٞٔٓٔ٘ٝٗٚ  reason: not valid java name and contains not printable characters */
    private static int m4085(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1652657990);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍَُُُِِّّْْٕٜٜٖٜٖٕٕٖٖٟٗٛٓٔٞٛٚٚٛٞٙٛٔ  reason: not valid java name and contains not printable characters */
    private static String m4086(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 21404));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55493));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16757));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT);
            if (hexString.length() == 1) {
                stringBuffer.append('0');
            }
            stringBuffer.append(hexString);
        }
        return stringBuffer.toString();
    }
}
