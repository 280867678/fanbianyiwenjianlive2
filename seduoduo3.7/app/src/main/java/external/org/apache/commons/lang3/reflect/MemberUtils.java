package external.org.apache.commons.lang3.reflect;

import external.org.apache.commons.lang3.ClassUtils;

/* loaded from: classes2.dex */
public abstract class MemberUtils {

    /* renamed from: a */
    public static final Class<?>[] f35337a = {Byte.TYPE, Short.TYPE, Character.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE};

    /* renamed from: a */
    public static int m5946a(Class<?>[] clsArr, Class<?>[] clsArr2, Class<?>[] clsArr3) {
        float a = m5947a(clsArr3, clsArr);
        float a2 = m5947a(clsArr3, clsArr2);
        if (a < a2) {
            return -1;
        }
        return a2 < a ? 1 : 0;
    }

    /* renamed from: b */
    public static float m5945b(Class<?> cls, Class<?> cls2) {
        float f;
        if (!cls.isPrimitive()) {
            cls = ClassUtils.m6053c(cls);
            f = 0.1f;
        } else {
            f = 0.0f;
        }
        int i = 0;
        while (cls != cls2) {
            Class<?>[] clsArr = f35337a;
            if (i >= clsArr.length) {
                break;
            }
            if (cls == clsArr[i]) {
                f += 0.1f;
                if (i < clsArr.length - 1) {
                    cls = clsArr[i + 1];
                }
            }
            i++;
        }
        return f;
    }

    /* renamed from: a */
    public static float m5947a(Class<?>[] clsArr, Class<?>[] clsArr2) {
        float f = 0.0f;
        for (int i = 0; i < clsArr.length; i++) {
            f += m5948a(clsArr[i], clsArr2[i]);
        }
        return f;
    }

    /* renamed from: a */
    public static float m5948a(Class<?> cls, Class<?> cls2) {
        if (cls2.isPrimitive()) {
            return m5945b(cls, cls2);
        }
        float f = 0.0f;
        while (true) {
            if (cls != null && !cls2.equals(cls)) {
                if (cls2.isInterface() && ClassUtils.m6061a(cls, cls2)) {
                    f += 0.25f;
                    break;
                }
                f += 1.0f;
                cls = cls.getSuperclass();
            } else {
                break;
            }
        }
        return cls == null ? f + 1.5f : f;
    }
}
