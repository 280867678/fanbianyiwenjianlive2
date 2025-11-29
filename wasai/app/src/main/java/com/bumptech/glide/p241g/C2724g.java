package com.bumptech.glide.p241g;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* renamed from: com.bumptech.glide.g.g */
/* loaded from: classes.dex */
public class C2724g<T, Y> {

    /* renamed from: a */
    private final Map<T, Y> f13653a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    private final long f13654b;

    /* renamed from: c */
    private long f13655c;

    /* renamed from: d */
    private long f13656d;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int mo10975a(Y y) {
        return 1;
    }

    /* renamed from: a */
    protected void mo10739a(T t, Y y) {
    }

    public C2724g(long j) {
        this.f13654b = j;
        this.f13655c = j;
    }

    /* renamed from: b */
    public synchronized long m11222b() {
        return this.f13655c;
    }

    /* renamed from: b */
    public synchronized Y m11221b(T t) {
        return this.f13653a.get(t);
    }

    /* renamed from: b */
    public synchronized Y m11220b(T t, Y y) {
        long a = mo10975a((C2724g<T, Y>) y);
        if (a >= this.f13655c) {
            mo10739a(t, y);
            return null;
        }
        if (y != null) {
            this.f13656d += a;
        }
        Y put = this.f13653a.put(t, y);
        if (put != null) {
            this.f13656d -= mo10975a((C2724g<T, Y>) put);
            if (!put.equals(y)) {
                mo10739a(t, put);
            }
        }
        m11219c();
        return put;
    }

    /* renamed from: c */
    public synchronized Y m11218c(T t) {
        Y remove;
        remove = this.f13653a.remove(t);
        if (remove != null) {
            this.f13656d -= mo10975a((C2724g<T, Y>) remove);
        }
        return remove;
    }

    /* renamed from: a */
    public void m11224a() {
        m11223a(0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void m11223a(long j) {
        while (this.f13656d > j) {
            Iterator<Map.Entry<T, Y>> it2 = this.f13653a.entrySet().iterator();
            Map.Entry<T, Y> next = it2.next();
            Y value = next.getValue();
            this.f13656d -= mo10975a((C2724g<T, Y>) value);
            T key = next.getKey();
            it2.remove();
            mo10739a(key, value);
        }
    }

    /* renamed from: c */
    private void m11219c() {
        m11223a(this.f13655c);
    }
}
