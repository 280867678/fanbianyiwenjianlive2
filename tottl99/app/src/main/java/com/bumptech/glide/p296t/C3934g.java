package com.bumptech.glide.p296t;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.t.g */
/* loaded from: classes.dex */
public class C3934g<T, Y> {

    /* renamed from: a */
    private final Map<T, C3935a<Y>> f14959a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    private final long f14960b;

    /* renamed from: c */
    private long f14961c;

    /* renamed from: d */
    private long f14962d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.g$a */
    /* loaded from: classes.dex */
    public static final class C3935a<Y> {

        /* renamed from: a */
        final Y f14963a;

        /* renamed from: b */
        final int f14964b;

        C3935a(Y y, int i) {
            this.f14963a = y;
            this.f14964b = i;
        }
    }

    public C3934g(long j) {
        this.f14960b = j;
        this.f14961c = j;
    }

    /* renamed from: f */
    private void m17424f() {
        mo13731m(this.f14961c);
    }

    /* renamed from: b */
    public void mo13726b() {
        mo13731m(0L);
    }

    /* renamed from: g */
    public synchronized Y mo13727g(T t) {
        C3935a<Y> c3935a;
        c3935a = this.f14959a.get(t);
        return c3935a != null ? c3935a.f14963a : null;
    }

    /* renamed from: h */
    public synchronized long mo13728h() {
        return this.f14961c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public int mo13090i(Y y) {
        return 1;
    }

    /* renamed from: j */
    protected void mo13091j(T t, Y y) {
    }

    /* renamed from: k */
    public synchronized Y mo13729k(T t, Y y) {
        int mo13090i = mo13090i(y);
        long j = mo13090i;
        Y y2 = null;
        if (j >= this.f14961c) {
            mo13091j(t, y);
            return null;
        }
        if (y != null) {
            this.f14962d += j;
        }
        C3935a<Y> put = this.f14959a.put(t, y == null ? null : new C3935a<>(y, mo13090i));
        if (put != null) {
            this.f14962d -= put.f14964b;
            if (!put.f14963a.equals(y)) {
                mo13091j(t, put.f14963a);
            }
        }
        m17424f();
        if (put != null) {
            y2 = put.f14963a;
        }
        return y2;
    }

    /* renamed from: l */
    public synchronized Y mo13730l(T t) {
        C3935a<Y> remove = this.f14959a.remove(t);
        if (remove == null) {
            return null;
        }
        this.f14962d -= remove.f14964b;
        return remove.f14963a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public synchronized void mo13731m(long j) {
        while (this.f14962d > j) {
            Iterator<Map.Entry<T, C3935a<Y>>> it = this.f14959a.entrySet().iterator();
            Map.Entry<T, C3935a<Y>> next = it.next();
            C3935a<Y> value = next.getValue();
            this.f14962d -= value.f14964b;
            T key = next.getKey();
            it.remove();
            mo13091j(key, value.f14963a);
        }
    }
}
