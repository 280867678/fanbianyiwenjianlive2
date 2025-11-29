package com.blankj.utilcode.util;

import android.os.Build;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import b.b.f;
import b.b.i;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;

/* compiled from: ObjectUtils.java */
/* loaded from: classes.dex */
public final class k0 {
    private k0() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean a(CharSequence charSequence) {
        return charSequence == null || charSequence.toString().length() == 0;
    }

    public static <T> T b(T t, T t2) {
        return t == null ? t2 : t;
    }

    public static boolean b(Object obj) {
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
        if ((obj instanceof i) && ((i) obj).isEmpty()) {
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
        if (!(obj instanceof f) || ((f) obj).e() != 0) {
            return Build.VERSION.SDK_INT >= 16 && (obj instanceof LongSparseArray) && ((LongSparseArray) obj).size() == 0;
        }
        return true;
    }

    public static boolean c(Object obj) {
        return !b(obj);
    }

    public static <T> T d(T t) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException();
    }

    public static String e(Object obj) {
        return String.valueOf(obj);
    }

    public static boolean a(Collection collection) {
        return collection == null || collection.isEmpty();
    }

    public static boolean a(Map map) {
        return map == null || map.isEmpty();
    }

    public static boolean a(i iVar) {
        return iVar == null || iVar.isEmpty();
    }

    public static boolean a(SparseArray sparseArray) {
        return sparseArray == null || sparseArray.size() == 0;
    }

    public static boolean a(SparseBooleanArray sparseBooleanArray) {
        return sparseBooleanArray == null || sparseBooleanArray.size() == 0;
    }

    public static boolean a(SparseIntArray sparseIntArray) {
        return sparseIntArray == null || sparseIntArray.size() == 0;
    }

    public static boolean a(f fVar) {
        return fVar == null || fVar.e() == 0;
    }

    @RequiresApi(api = 18)
    public static boolean a(SparseLongArray sparseLongArray) {
        return sparseLongArray == null || sparseLongArray.size() == 0;
    }

    @RequiresApi(api = 16)
    public static boolean a(LongSparseArray longSparseArray) {
        return longSparseArray == null || longSparseArray.size() == 0;
    }

    public static boolean a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static <T> int a(T t, T t2, @NonNull Comparator<? super T> comparator) {
        if (comparator == null) {
            throw new NullPointerException("Argument 'c' of type Comparator<? super T> (#2 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        } else if (t == t2) {
            return 0;
        } else {
            return comparator.compare(t, t2);
        }
    }

    public static <T> T a(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static int a(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public static boolean b(CharSequence charSequence) {
        return !a(charSequence);
    }

    public static int a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static boolean b(Collection collection) {
        return !a(collection);
    }

    public static boolean b(Map map) {
        return !a(map);
    }

    public static boolean b(i iVar) {
        return !a(iVar);
    }

    public static boolean b(SparseArray sparseArray) {
        return !a(sparseArray);
    }

    public static boolean b(SparseBooleanArray sparseBooleanArray) {
        return !a(sparseBooleanArray);
    }

    public static boolean b(SparseIntArray sparseIntArray) {
        return !a(sparseIntArray);
    }

    public static boolean b(f fVar) {
        return !a(fVar);
    }

    @RequiresApi(api = 18)
    public static boolean b(SparseLongArray sparseLongArray) {
        return !a(sparseLongArray);
    }

    @RequiresApi(api = 16)
    public static boolean b(LongSparseArray longSparseArray) {
        return !a(longSparseArray);
    }

    public static void b(Object... objArr) {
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

    public static String b(Object obj, String str) {
        return obj != null ? obj.toString() : str;
    }
}
