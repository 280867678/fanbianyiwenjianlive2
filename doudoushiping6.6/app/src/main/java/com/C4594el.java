package com;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: ۢۢۖۢۢۖۢۢۢۢۖۢۖۖۖۖۢۖۖۢۢۢۢۢۖۢۢۢۖۢ */
/* renamed from: com.el */
/* loaded from: classes6.dex */
public class C4594el<T, Y> {

    /* renamed from: a */
    public final Map<T, Y> f13329a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    public long f13330b;

    /* renamed from: c */
    public long f13331c;

    public C4594el(long j) {
        this.f13330b = j;
    }

    /* renamed from: a */
    public synchronized long m55368a() {
        return this.f13330b;
    }

    /* renamed from: a */
    public synchronized Y m55366a(T t) {
        return this.f13329a.get(t);
    }

    /* renamed from: a */
    public synchronized void m55367a(long j) {
        while (this.f13331c > j) {
            Iterator<Map.Entry<T, Y>> it2 = this.f13329a.entrySet().iterator();
            Map.Entry<T, Y> next = it2.next();
            Y value = next.getValue();
            this.f13331c -= m55364b(value);
            T key = next.getKey();
            it2.remove();
            m55365a(key, value);
        }
    }

    /* renamed from: a */
    public void m55365a(T t, Y y) {
    }

    /* renamed from: b */
    public int m55364b(Y y) {
        return 1;
    }

    /* renamed from: b */
    public synchronized Y m55363b(T t, Y y) {
        long b = m55364b(y);
        if (b >= this.f13330b) {
            m55365a(t, y);
            return null;
        }
        if (y != null) {
            this.f13331c += b;
        }
        Y put = this.f13329a.put(t, y);
        if (put != null) {
            this.f13331c -= m55364b(put);
            if (!put.equals(y)) {
                m55365a(t, put);
            }
        }
        m55367a(this.f13330b);
        return put;
    }

    /* renamed from: c */
    public synchronized Y m55362c(T t) {
        Y remove;
        remove = this.f13329a.remove(t);
        if (remove != null) {
            this.f13331c -= m55364b(remove);
        }
        return remove;
    }
}
