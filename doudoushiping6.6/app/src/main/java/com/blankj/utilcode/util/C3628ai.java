package com.blankj.utilcode.util;

import android.os.Build;
import android.support.annotation.AbstractC0213ak;
import android.support.p019v4.util.LongSparseArray;
import android.support.p019v4.util.SimpleArrayMap;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.blankj.utilcode.util.ai */
/* loaded from: classes2.dex */
public final class C3628ai {
    /* renamed from: b */
    public static <T> T m59310b(T t, T t2) {
        return t == null ? t2 : t;
    }

    private C3628ai() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m59324a(Object obj) {
        if (obj == null) {
            return true;
        }
        if (obj.getClass().isArray() && Array.getLength(obj) == 0) {
            return true;
        }
        if ((obj instanceof CharSequence) && obj.toString().length() == 0) {
            return true;
        }
        if ((obj instanceof Collection) && ((Collection) obj).isEmpty()) {
            return true;
        }
        if ((obj instanceof Map) && ((Map) obj).isEmpty()) {
            return true;
        }
        if ((obj instanceof SimpleArrayMap) && ((SimpleArrayMap) obj).isEmpty()) {
            return true;
        }
        if ((obj instanceof SparseArray) && ((SparseArray) obj).size() == 0) {
            return true;
        }
        if ((obj instanceof SparseBooleanArray) && ((SparseBooleanArray) obj).size() == 0) {
            return true;
        }
        if ((obj instanceof SparseIntArray) && ((SparseIntArray) obj).size() == 0) {
            return true;
        }
        if (Build.VERSION.SDK_INT >= 18 && (obj instanceof SparseLongArray) && ((SparseLongArray) obj).size() == 0) {
            return true;
        }
        if (!(obj instanceof LongSparseArray) || ((LongSparseArray) obj).size() != 0) {
            return Build.VERSION.SDK_INT >= 16 && (obj instanceof android.util.LongSparseArray) && ((android.util.LongSparseArray) obj).size() == 0;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m59325a(CharSequence charSequence) {
        return charSequence == null || charSequence.toString().length() == 0;
    }

    /* renamed from: a */
    public static boolean m59322a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    /* renamed from: a */
    public static boolean m59321a(Map map) {
        return map == null || map.isEmpty();
    }

    /* renamed from: a */
    public static boolean m59331a(SimpleArrayMap simpleArrayMap) {
        return simpleArrayMap == null || simpleArrayMap.isEmpty();
    }

    /* renamed from: a */
    public static boolean m59329a(SparseArray sparseArray) {
        return sparseArray == null || sparseArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m59328a(SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray == null || sparseBooleanArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m59327a(SparseIntArray sparseIntArray) {
        return sparseIntArray == null || sparseIntArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m59332a(LongSparseArray longSparseArray) {
        return longSparseArray == null || longSparseArray.size() == 0;
    }

    @AbstractC0213ak(m72228b = 18)
    /* renamed from: a */
    public static boolean m59326a(SparseLongArray sparseLongArray) {
        return sparseLongArray == null || sparseLongArray.size() == 0;
    }

    @AbstractC0213ak(m72228b = 16)
    /* renamed from: a */
    public static boolean m59330a(android.util.LongSparseArray longSparseArray) {
        return longSparseArray == null || longSparseArray.size() == 0;
    }

    /* renamed from: b */
    public static boolean m59311b(Object obj) {
        return !m59324a(obj);
    }

    /* renamed from: b */
    public static boolean m59312b(CharSequence charSequence) {
        return !m59325a(charSequence);
    }

    /* renamed from: b */
    public static boolean m59309b(Collection collection) {
        return !m59322a(collection);
    }

    /* renamed from: b */
    public static boolean m59308b(Map map) {
        return !m59321a(map);
    }

    /* renamed from: b */
    public static boolean m59318b(SimpleArrayMap simpleArrayMap) {
        return !m59331a(simpleArrayMap);
    }

    /* renamed from: b */
    public static boolean m59316b(SparseArray sparseArray) {
        return !m59329a(sparseArray);
    }

    /* renamed from: b */
    public static boolean m59315b(SparseBooleanArray sparseBooleanArray) {
        return !m59328a(sparseBooleanArray);
    }

    /* renamed from: b */
    public static boolean m59314b(SparseIntArray sparseIntArray) {
        return !m59327a(sparseIntArray);
    }

    /* renamed from: b */
    public static boolean m59319b(LongSparseArray longSparseArray) {
        return !m59332a(longSparseArray);
    }

    @AbstractC0213ak(m72228b = 18)
    /* renamed from: b */
    public static boolean m59313b(SparseLongArray sparseLongArray) {
        return !m59326a(sparseLongArray);
    }

    @AbstractC0213ak(m72228b = 16)
    /* renamed from: b */
    public static boolean m59317b(android.util.LongSparseArray longSparseArray) {
        return !m59330a(longSparseArray);
    }

    /* renamed from: a */
    public static boolean m59323a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static void m59320a(Object... objArr) {
        if (objArr != null) {
            for (Object obj : objArr) {
                if (obj == null) {
                    throw new NullPointerException();
                }
            }
            return;
        }
        throw new NullPointerException();
    }

    /* renamed from: c */
    public static int m59307c(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }
}
