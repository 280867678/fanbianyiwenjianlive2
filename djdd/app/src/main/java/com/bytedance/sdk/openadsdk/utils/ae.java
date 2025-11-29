package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;

/* compiled from: TTReflectUtils.java */
/* loaded from: classes.dex */
public class ae {
    public static Method a(String str, String str2, Class<?>... clsArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            Class<?> a2 = a(str);
            if (a2 != null) {
                return a2.getMethod(str2, clsArr);
            }
            return null;
        } catch (Throwable th) {
            s.a(m2416("ᔖዴ䀂ﾓᔣዓ䀲ﾳᔭ\u12c1䀥ﾚᔰ").intern(), m2416("ᔥዅ䀵\uffdfᔯዅ䀵ﾗᔭዄ䁻\uffdf").intern() + str + m2416("ᕮኀ").intern() + str2, th);
            return null;
        }
    }

    /* renamed from: ًٌٍٍَََُُُِِّّْٟٜٟٟٕٖٖٖٕٟٓٔٓٗٚٛٞٚٙٓٚٙٔٛٔ  reason: not valid java name and contains not printable characters */
    private static int m2415(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 795114486;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٍٍََُّّّْٜٟٕٟٜٗٗٚٛٔٝٙٗٞٝٞ٘٘ٔٚٝٗٔٞٔٞ  reason: not valid java name and contains not printable characters */
    private static String m2416(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5442));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4768));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16449));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static Class<?> a(String str) {
        try {
            try {
                try {
                    return Class.forName(str, true, a());
                } catch (ClassNotFoundException unused) {
                    return Class.forName(str);
                }
            } catch (ClassNotFoundException unused2) {
                return null;
            }
        } catch (ClassNotFoundException unused3) {
            return Class.forName(str, true, ae.class.getClassLoader());
        }
    }

    private static ClassLoader a() {
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        return contextClassLoader == null ? ae.class.getClassLoader() : contextClassLoader;
    }
}
