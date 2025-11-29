package com.ali.auth.third.login.util;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class QRCodeUtil {

    /* renamed from: a  reason: collision with root package name */
    private static Class f1091a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f1092b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f1093c;

    /* renamed from: d  reason: collision with root package name */
    private static Object f1094d;

    /* renamed from: e  reason: collision with root package name */
    private static Object f1095e;

    static {
        Method[] declaredMethods;
        try {
            f1094d = a(m327("ᒫ\u0ef0좒\uffd1ᒯ\u0ef0좐ﾘᒤ\u0efa죑ﾅᒰ\u0ef6좑ﾘᓦໝ좞ﾍᒫ\u0ef0좛ﾚᒎ\u0ef0좍ﾒᒩ\u0eeb").intern(), m327("ᒙໍ좠ﾼᒇ\u0edb좺").intern());
            f1095e = a(m327("ᒫ\u0ef0좒\uffd1ᒯ\u0ef0좐ﾘᒤ\u0efa죑ﾅᒰ\u0ef6좑ﾘᓦ\u0eda좑ﾜᒧ\u0efb좚ﾷᒡ\u0ef1좋ﾫᒱ\u0eef좚").intern(), m327("ᒅໞ좭ﾸᒁ໑").intern());
            f1091a = Class.forName(m327("ᒫ\u0ef0좒\uffd1ᒯ\u0ef0좐ﾘᒤ\u0efa죑ﾅᒰ\u0ef6좑ﾘᓦ\u0eee좍ﾜᒧ\u0efb좚\uffd1ᒙໍ좼ﾐᒬ\u0efa좨ﾍᒡ\u0eeb좚ﾍ").intern());
            f1092b = Class.forName(m327("ᒫ\u0ef0좒\uffd1ᒯ\u0ef0좐ﾘᒤ\u0efa죑ﾅᒰ\u0ef6좑ﾘᓦ\u0efc좐ﾒᒥ\u0ef0좑\uffd1ᒊ\u0ef6좋ﾲᒩ\u0eeb좍ﾖᒰ").intern()).getMethod(m327("ᒯ\u0efa좋").intern(), Integer.TYPE, Integer.TYPE);
            for (Method method : f1091a.getDeclaredMethods()) {
                if (method.getName().equals(m327("ᒭ\u0ef1좜ﾐᒬ\u0efa").intern()) && method.getParameterTypes().length == 5) {
                    f1093c = method;
                    return;
                }
            }
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    private static Object a(String str, String str2) {
        Object[] enumConstants;
        Method method = Enum.class.getMethod(m327("ᒦ\u0efe좒ﾚ").intern(), new Class[0]);
        for (Object obj : Class.forName(str).getEnumConstants()) {
            if (str2.equals(method.invoke(obj, new Object[0]))) {
                return obj;
            }
        }
        return null;
    }

    public static Bitmap createQRCodeBitmap(String str, int i2, int i3, String str2) {
        return createQRCodeBitmap(str, i2, i3, m327("ᒝ໋좹ￒᓰ").intern(), str2, m327("ᓸ").intern(), -16777216, -1);
    }

    public static Bitmap createQRCodeBitmap(String str, int i2, int i3, String str2, String str3, String str4, int i4, int i5) {
        if (TextUtils.isEmpty(str) || i2 < 0 || i3 < 0) {
            return null;
        }
        try {
            HashMap hashMap = new HashMap();
            if (!TextUtils.isEmpty(str4)) {
                hashMap.put(f1095e, str4);
            }
            Object invoke = f1093c.invoke(f1091a.newInstance(), str, f1094d, Integer.valueOf(i2), Integer.valueOf(i3), hashMap);
            int[] iArr = new int[i2 * i3];
            for (int i6 = 0; i6 < i3; i6++) {
                for (int i7 = 0; i7 < i2; i7++) {
                    if (((Boolean) f1092b.invoke(invoke, Integer.valueOf(i7), Integer.valueOf(i6))).booleanValue()) {
                        iArr[(i6 * i2) + i7] = i4;
                    } else {
                        iArr[(i6 * i2) + i7] = i5;
                    }
                }
            }
            Bitmap createBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            createBitmap.setPixels(iArr, 0, i2, 0, 0, i2, i3);
            return createBitmap;
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: ًًًًًًٌٌٌٍَِِّّّْٕٟٜٕٟٖٕٔٙٔٚٝٛٞٗٛٔ٘ٞ٘ٞٗٝ  reason: not valid java name and contains not printable characters */
    private static int m326(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1285714336);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًََََََُُُِّّْْٜٕٜٜٟٟٜٕٟٖٓٞٛٞٞٗٝ٘ٚٙٚٙ٘٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m327(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 5320));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3743));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51455));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
