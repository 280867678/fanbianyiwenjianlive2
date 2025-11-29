package com.ali.auth.third.core.util;

import com.ali.auth.third.core.trace.SDKLogger;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class ReflectionUtils {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, Class<?>> f1024a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private static final String f1025b = ReflectionUtils.class.getSimpleName();

    static {
        f1024a.put(m225("\ue29f䈕ంﾍ\ue298").intern(), Short.TYPE);
        f1024a.put(m225("\ue285䈓ఙ").intern(), Integer.TYPE);
        f1024a.put(m225("\ue280䈒ఃﾘ").intern(), Long.TYPE);
        f1024a.put(m225("\ue288䈒ఘﾝ\ue280䈘").intern(), Double.TYPE);
        f1024a.put(m225("\ue28a䈑ంﾞ\ue298").intern(), Float.TYPE);
        f1024a.put(m225("\ue28f䈕ఌﾍ").intern(), Character.TYPE);
        f1024a.put(m225("\ue28e䈒ంﾓ\ue289䈜ః").intern(), Boolean.TYPE);
    }

    public static Object invoke(String str, String str2, String[] strArr, Object obj, Object[] objArr) {
        Method method;
        try {
            Class<?> cls = Class.forName(str);
            if (!(strArr == null || strArr.length == 0)) {
                method = cls.getMethod(str2, toClasses(strArr));
                return method.invoke(obj, objArr);
            }
            method = cls.getMethod(str2, new Class[0]);
            return method.invoke(obj, objArr);
        } catch (Exception e2) {
            String str3 = f1025b;
            SDKLogger.e(str3, m225("\ue2aa䈜\u0c04ﾓ\ue2cc䈉ం\uffdf\ue285䈓ఛﾐ\ue287䈘్ﾋ\ue284䈘్").intern() + str + m225("\ue2c2").intern() + str2 + m225("\ue2c0䉝ఙﾗ\ue289䉝ఈﾍ\ue29e䈒ట\uffdf\ue285䈎్").intern() + e2.getMessage());
            throw new RuntimeException(e2);
        }
    }

    public static Class<?> loadClassQuietly(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static <T> T newInstance(Class<T> cls, Class<?>[] clsArr, Object[] objArr) {
        if (clsArr != null) {
            try {
                if (clsArr.length != 0) {
                    return cls.getConstructor(clsArr).newInstance(objArr);
                }
            } catch (Exception e2) {
                String str = f1025b;
                SDKLogger.e(str, m225("\ue2aa䈜\u0c04ﾓ\ue2cc䈉ం\uffdf\ue28f䈏ఈﾞ\ue298䈘్ﾋ\ue284䈘్ﾖ\ue282䈎ఙﾞ\ue282䈞ఈ\uffdf\ue283䈛్ﾋ\ue295䈍ఈ\uffdf").intern() + cls.getName() + m225("\ue2c0䉝ఙﾗ\ue289䉝ఈﾍ\ue29e䈒ట\uffdf\ue285䈎్").intern() + e2.getMessage());
                throw new RuntimeException(e2);
            }
        }
        return cls.newInstance();
    }

    public static Object newInstance(String str, String[] strArr, Object[] objArr) {
        try {
            return newInstance(Class.forName(str), toClasses(strArr), objArr);
        } catch (RuntimeException e2) {
            throw e2;
        } catch (Exception e3) {
            String str2 = f1025b;
            SDKLogger.e(str2, m225("\ue2aa䈜\u0c04ﾓ\ue2cc䈉ం\uffdf\ue28f䈏ఈﾞ\ue298䈘్ﾋ\ue284䈘్ﾖ\ue282䈎ఙﾞ\ue282䈞ఈ\uffdf\ue283䈛్ﾋ\ue295䈍ఈ\uffdf").intern() + str + m225("\ue2c0䉝ఙﾗ\ue289䉝ఈﾍ\ue29e䈒ట\uffdf\ue285䈎్").intern() + e3.getMessage());
            throw new RuntimeException(e3);
        }
    }

    public static Class<?>[] toClasses(String[] strArr) throws Exception {
        if (strArr == null) {
            return null;
        }
        Class<?>[] clsArr = new Class[strArr.length];
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            String str = strArr[i2];
            if (str.length() < 8) {
                clsArr[i2] = f1024a.get(str);
            }
            if (clsArr[i2] == null) {
                clsArr[i2] = Class.forName(str);
            }
        }
        return clsArr;
    }

    /* renamed from: ًًٌٍٍٍٍََََُُُِّّْْْٕٖٟٜٜٜٟٜٝٗٙٝٝٓٚٞٓ٘ٗٗ  reason: not valid java name and contains not printable characters */
    private static int m224(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1130822123;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٍُِْْْٖٕٟٖٖٟٜٜٙٔٝٞٝٚ٘ٚٚٓٚٛٙ٘ٝٚٙٝٗٞٗ٘  reason: not valid java name and contains not printable characters */
    private static String m225(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 58092));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17021));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3181));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
