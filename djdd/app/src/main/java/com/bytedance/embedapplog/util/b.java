package com.bytedance.embedapplog.util;

import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.security.MessageDigest;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final char[] f1482a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String a(byte[] bArr) {
        if (bArr != null) {
            return a(bArr, 0, bArr.length);
        }
        throw new NullPointerException(m699("㋛㇑軫ﾚ㋊ㆈ軶ﾌ㊙㇆軪ﾓ㋕").intern());
    }

    public static String b(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    MessageDigest instance = MessageDigest.getInstance(m699("㋴\u31ec躪").intern());
                    instance.update(bArr);
                    return a(instance.digest());
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: ًًٌٌٍٍَُّّّْْٕٟٕٟٕٕٖٜٜٔٙٓٛٗٙٔٙٔ٘ٓٚٓٗٔٓٝٗ  reason: not valid java name and contains not printable characters */
    private static String m699(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12985));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12712));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 36511));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍََِِّّْٜٖٖٟٜٖٟٖٕٟٞٚٗٝٔٝٝٙٞ٘ٔٚٚٔٚ٘ٞٚ  reason: not valid java name and contains not printable characters */
    private static int m700(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2100158139);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static String a(byte[] bArr, int i2, int i3) {
        if (bArr == null) {
            throw new NullPointerException(m699("㋛㇑軫ﾚ㋊ㆈ軶ﾌ㊙㇆軪ﾓ㋕").intern());
        } else if (i2 < 0 || i2 + i3 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else {
            int i4 = i3 * 2;
            char[] cArr = new char[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = bArr[i6 + i2] & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT;
                int i8 = i5 + 1;
                char[] cArr2 = f1482a;
                cArr[i5] = cArr2[i7 >> 4];
                i5 = i8 + 1;
                cArr[i8] = cArr2[i7 & 15];
            }
            return new String(cArr, 0, i4);
        }
    }
}
