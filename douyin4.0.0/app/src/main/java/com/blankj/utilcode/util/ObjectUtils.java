package com.blankj.utilcode.util;

import android.os.Build;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.p013b.LongSparseArray;
import androidx.p013b.SimpleArrayMap;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;

/* renamed from: com.blankj.utilcode.util.aj */
/* loaded from: classes.dex */
public final class ObjectUtils {
    /* renamed from: b */
    public static <T> T m30697b(T t, T t2) {
        return t == null ? t2 : t;
    }

    private ObjectUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m30713a(Object obj) {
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
        if (!(obj instanceof LongSparseArray) || ((LongSparseArray) obj).m42259b() != 0) {
            return Build.VERSION.SDK_INT >= 16 && (obj instanceof android.util.LongSparseArray) && ((android.util.LongSparseArray) obj).size() == 0;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m30714a(CharSequence charSequence) {
        return charSequence == null || charSequence.toString().length() == 0;
    }

    /* renamed from: a */
    public static boolean m30709a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    /* renamed from: a */
    public static boolean m30708a(Map map) {
        return map == null || map.isEmpty();
    }

    /* renamed from: a */
    public static boolean m30715a(SimpleArrayMap iVar) {
        return iVar == null || iVar.isEmpty();
    }

    /* renamed from: a */
    public static boolean m30720a(SparseArray sparseArray) {
        return sparseArray == null || sparseArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m30719a(SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray == null || sparseBooleanArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m30718a(SparseIntArray sparseIntArray) {
        return sparseIntArray == null || sparseIntArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m30716a(LongSparseArray fVar) {
        return fVar == null || fVar.m42259b() == 0;
    }

    @RequiresApi(api = 18)
    /* renamed from: a */
    public static boolean m30717a(SparseLongArray sparseLongArray) {
        return sparseLongArray == null || sparseLongArray.size() == 0;
    }

    @RequiresApi(api = 16)
    /* renamed from: a */
    public static boolean m30721a(android.util.LongSparseArray longSparseArray) {
        return longSparseArray == null || longSparseArray.size() == 0;
    }

    /* renamed from: b */
    public static boolean m30698b(Object obj) {
        return !m30713a(obj);
    }

    /* renamed from: b */
    public static boolean m30699b(CharSequence charSequence) {
        return !m30714a(charSequence);
    }

    /* renamed from: b */
    public static boolean m30695b(Collection collection) {
        return !m30709a(collection);
    }

    /* renamed from: b */
    public static boolean m30694b(Map map) {
        return !m30708a(map);
    }

    /* renamed from: b */
    public static boolean m30700b(SimpleArrayMap iVar) {
        return !m30715a(iVar);
    }

    /* renamed from: b */
    public static boolean m30705b(SparseArray sparseArray) {
        return !m30720a(sparseArray);
    }

    /* renamed from: b */
    public static boolean m30704b(SparseBooleanArray sparseBooleanArray) {
        return !m30719a(sparseBooleanArray);
    }

    /* renamed from: b */
    public static boolean m30703b(SparseIntArray sparseIntArray) {
        return !m30718a(sparseIntArray);
    }

    /* renamed from: b */
    public static boolean m30701b(LongSparseArray fVar) {
        return !m30716a(fVar);
    }

    @RequiresApi(api = 18)
    /* renamed from: b */
    public static boolean m30702b(SparseLongArray sparseLongArray) {
        return !m30717a(sparseLongArray);
    }

    @RequiresApi(api = 16)
    /* renamed from: b */
    public static boolean m30706b(android.util.LongSparseArray longSparseArray) {
        return !m30721a(longSparseArray);
    }

    /* renamed from: a */
    public static boolean m30712a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static <T> int m30711a(T t, T t2, @NonNull Comparator<? super T> comparator) {
        if (comparator == null) {
            throw new NullPointerException("Argument 'c' of type Comparator<? super T> (#2 out of 3, zero-based) is marked by @android.support.annotation.NonNull but got null for it");
        } else if (t == t2) {
            return 0;
        } else {
            return comparator.compare(t, t2);
        }
    }

    /* renamed from: c */
    public static <T> T m30692c(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    /* renamed from: a */
    public static <T> T m30710a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    /* renamed from: a */
    public static void m30707a(Object... objArr) {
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

    /* renamed from: d */
    public static String m30691d(Object obj) {
        return String.valueOf(obj);
    }

    /* renamed from: b */
    public static String m30696b(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }

    /* renamed from: e */
    public static int m30690e(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    /* renamed from: b */
    public static int m30693b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
