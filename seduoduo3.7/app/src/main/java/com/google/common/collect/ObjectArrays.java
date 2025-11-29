package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class ObjectArrays {
    @GwtIncompatible
    /* renamed from: a */
    public static <T> T[] m17894a(Class<T> cls, int i) {
        return (T[]) ((Object[]) Array.newInstance((Class<?>) cls, i));
    }

    /* renamed from: b */
    public static <T> T[] m17885b(T[] tArr, int i) {
        return (T[]) Platform.m17836a(tArr, i);
    }

    @GwtIncompatible
    /* renamed from: a */
    public static <T> T[] m17886a(T[] tArr, T[] tArr2, Class<T> cls) {
        T[] tArr3 = (T[]) m17894a((Class) cls, tArr.length + tArr2.length);
        System.arraycopy(tArr, 0, tArr3, 0, tArr.length);
        System.arraycopy(tArr2, 0, tArr3, tArr.length, tArr2.length);
        return tArr3;
    }

    /* renamed from: a */
    public static <T> T[] m17890a(Collection<?> collection, T[] tArr) {
        int size = collection.size();
        if (tArr.length < size) {
            tArr = (T[]) m17885b(tArr, size);
        }
        m17893a((Iterable<?>) collection, (Object[]) tArr);
        if (tArr.length > size) {
            tArr[size] = null;
        }
        return tArr;
    }

    /* renamed from: a */
    public static <T> T[] m17887a(Object[] objArr, int i, int i2, T[] tArr) {
        Preconditions.m19021b(i, i + i2, objArr.length);
        if (tArr.length < i2) {
            tArr = (T[]) m17885b(tArr, i2);
        } else if (tArr.length > i2) {
            tArr[i2] = null;
        }
        System.arraycopy(objArr, i, tArr, 0, i2);
        return tArr;
    }

    /* renamed from: a */
    public static Object[] m17891a(Collection<?> collection) {
        Object[] objArr = new Object[collection.size()];
        m17893a((Iterable<?>) collection, objArr);
        return objArr;
    }

    /* renamed from: a */
    public static Object[] m17893a(Iterable<?> iterable, Object[] objArr) {
        Iterator<?> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            i++;
            objArr[i] = it.next();
        }
        return objArr;
    }

    /* renamed from: a */
    public static Object[] m17889a(Object... objArr) {
        m17888a(objArr, objArr.length);
        return objArr;
    }

    /* renamed from: a */
    public static Object[] m17888a(Object[] objArr, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            m17892a(objArr[i2], i2);
        }
        return objArr;
    }

    /* renamed from: a */
    public static Object m17892a(Object obj, int i) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i);
    }
}
