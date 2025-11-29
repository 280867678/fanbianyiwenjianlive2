package org.apache.http.util;

/* loaded from: classes3.dex */
public final class LangUtils {
    /* renamed from: a */
    public static int m433a(int i, int i2) {
        return (i * 37) + i2;
    }

    /* renamed from: a */
    public static int m431a(int i, boolean z) {
        return m433a(i, z ? 1 : 0);
    }

    /* renamed from: a */
    public static int m432a(int i, Object obj) {
        return m433a(i, obj != null ? obj.hashCode() : 0);
    }

    /* renamed from: a */
    public static boolean m430a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* renamed from: a */
    public static boolean m429a(Object[] objArr, Object[] objArr2) {
        if (objArr == null) {
            return objArr2 == null;
        }
        if (objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        for (int i = 0; i < objArr.length; i++) {
            if (!m430a(objArr[i], objArr2[i])) {
                return false;
            }
        }
        return true;
    }
}
