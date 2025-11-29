package com.blankj.utilcode.util;

import android.os.Build;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.RequiresApi;
import androidx.p013b.LongSparseArray;
import androidx.p013b.SimpleArrayMap;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Map;

/* renamed from: com.blankj.utilcode.util.ag */
/* loaded from: classes.dex */
public final class ObjectUtils {
    /* renamed from: b */
    public static <T> T m27071b(T t, T t2) {
        return t == null ? t2 : t;
    }

    private ObjectUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    /* renamed from: a */
    public static boolean m27085a(Object obj) {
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
        if (!(obj instanceof LongSparseArray) || ((LongSparseArray) obj).m37337b() != 0) {
            return Build.VERSION.SDK_INT >= 16 && (obj instanceof android.util.LongSparseArray) && ((android.util.LongSparseArray) obj).size() == 0;
        }
        return true;
    }

    /* renamed from: a */
    public static boolean m27086a(CharSequence charSequence) {
        return charSequence == null || charSequence.toString().length() == 0;
    }

    /* renamed from: a */
    public static boolean m27083a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    /* renamed from: a */
    public static boolean m27082a(Map map) {
        return map == null || map.isEmpty();
    }

    /* renamed from: a */
    public static boolean m27087a(SimpleArrayMap iVar) {
        return iVar == null || iVar.isEmpty();
    }

    /* renamed from: a */
    public static boolean m27092a(SparseArray sparseArray) {
        return sparseArray == null || sparseArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m27091a(SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray == null || sparseBooleanArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m27090a(SparseIntArray sparseIntArray) {
        return sparseIntArray == null || sparseIntArray.size() == 0;
    }

    /* renamed from: a */
    public static boolean m27088a(LongSparseArray fVar) {
        return fVar == null || fVar.m37337b() == 0;
    }

    @RequiresApi(api = 18)
    /* renamed from: a */
    public static boolean m27089a(SparseLongArray sparseLongArray) {
        return sparseLongArray == null || sparseLongArray.size() == 0;
    }

    @RequiresApi(api = 16)
    /* renamed from: a */
    public static boolean m27093a(android.util.LongSparseArray longSparseArray) {
        return longSparseArray == null || longSparseArray.size() == 0;
    }

    /* renamed from: b */
    public static boolean m27072b(Object obj) {
        return !m27085a(obj);
    }

    /* renamed from: b */
    public static boolean m27073b(CharSequence charSequence) {
        return !m27086a(charSequence);
    }

    /* renamed from: b */
    public static boolean m27070b(Collection collection) {
        return !m27083a(collection);
    }

    /* renamed from: b */
    public static boolean m27069b(Map map) {
        return !m27082a(map);
    }

    /* renamed from: b */
    public static boolean m27074b(SimpleArrayMap iVar) {
        return !m27087a(iVar);
    }

    /* renamed from: b */
    public static boolean m27079b(SparseArray sparseArray) {
        return !m27092a(sparseArray);
    }

    /* renamed from: b */
    public static boolean m27078b(SparseBooleanArray sparseBooleanArray) {
        return !m27091a(sparseBooleanArray);
    }

    /* renamed from: b */
    public static boolean m27077b(SparseIntArray sparseIntArray) {
        return !m27090a(sparseIntArray);
    }

    /* renamed from: b */
    public static boolean m27075b(LongSparseArray fVar) {
        return !m27088a(fVar);
    }

    @RequiresApi(api = 18)
    /* renamed from: b */
    public static boolean m27076b(SparseLongArray sparseLongArray) {
        return !m27089a(sparseLongArray);
    }

    @RequiresApi(api = 16)
    /* renamed from: b */
    public static boolean m27080b(android.util.LongSparseArray longSparseArray) {
        return !m27093a(longSparseArray);
    }

    /* renamed from: a */
    public static boolean m27084a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public static void m27081a(Object... objArr) {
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
    public static int m27068c(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }
}
