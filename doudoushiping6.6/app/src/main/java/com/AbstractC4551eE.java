package com;

import arm.k;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: ۢۖۖۢۢۖۢۢۖۢۢۖۖۢۢۢۢۢۖۢۢۖۢۖۖۖۖۢۖۖ */
/* renamed from: com.eE */
/* loaded from: classes6.dex */
public abstract class AbstractC4551eE<K, V> {

    /* renamed from: a */
    public k<K, V>.b f13256a;

    /* renamed from: b */
    public k<K, V>.c f13257b;

    /* renamed from: c */
    public k<K, V>.e f13258c;

    /* renamed from: a */
    public static <K, V> boolean m55433a(Map<K, V> map, Collection<?> collection) {
        int size = map.size();
        Iterator<K> it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            if (!collection.contains(it2.next())) {
                it2.remove();
            }
        }
        return size != map.size();
    }

    /* renamed from: a */
    public static <T> boolean m55432a(Set<T> set, Object obj) {
        if (set == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set2 = (Set) obj;
            try {
                if (set.size() == set2.size()) {
                    if (set.containsAll(set2)) {
                        return true;
                    }
                }
                return false;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    /* renamed from: a */
    public abstract int m55435a(Object obj);

    /* renamed from: a */
    public abstract Object m55437a(int i, int i2);

    /* renamed from: a */
    public abstract V m55436a(int i, V v);

    /* renamed from: a */
    public abstract void m55439a();

    /* renamed from: a */
    public abstract void m55438a(int i);

    /* renamed from: a */
    public abstract void m55434a(K k, V v);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public <T> T[] m55431a(T[] tArr, int i) {
        int c = m55427c();
        if (tArr.length < c) {
            tArr = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), c));
        }
        for (int i2 = 0; i2 < c; i2++) {
            tArr[i2] = m55437a(i2, i);
        }
        if (tArr.length > c) {
            tArr[c] = null;
        }
        return tArr;
    }

    /* renamed from: b */
    public abstract int m55428b(Object obj);

    /* renamed from: b */
    public abstract Map<K, V> m55430b();

    /* renamed from: b */
    public Object[] m55429b(int i) {
        int c = m55427c();
        Object[] objArr = new Object[c];
        for (int i2 = 0; i2 < c; i2++) {
            objArr[i2] = m55437a(i2, i);
        }
        return objArr;
    }

    /* renamed from: c */
    public abstract int m55427c();
}
