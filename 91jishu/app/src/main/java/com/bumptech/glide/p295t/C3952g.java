package com.bumptech.glide.p295t;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.t.g */
/* loaded from: classes.dex */
public class C3952g<T, Y> {

    /* renamed from: a */
    private final Map<T, C3953a<Y>> f14965a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    private final long f14966b;

    /* renamed from: c */
    private long f14967c;

    /* renamed from: d */
    private long f14968d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.g$a */
    /* loaded from: classes.dex */
    public static final class C3953a<Y> {

        /* renamed from: a */
        final Y f14969a;

        /* renamed from: b */
        final int f14970b;

        C3953a(Y y, int i) {
            this.f14969a = y;
            this.f14970b = i;
        }
    }

    public C3952g(long j) {
        this.f14966b = j;
        this.f14967c = j;
    }

    /* renamed from: f */
    private void m12975f() {
        m12968m(this.f14967c);
    }

    /* renamed from: b */
    public void m12976b() {
        m12968m(0L);
    }

    /* renamed from: g */
    public synchronized Y m12974g(T t) {
        C3953a<Y> c3953a;
        c3953a = this.f14965a.get(t);
        return c3953a != null ? c3953a.f14969a : null;
    }

    /* renamed from: h */
    public synchronized long m12973h() {
        return this.f14967c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public int mo12972i(Y y) {
        return 1;
    }

    /* renamed from: j */
    protected void mo12971j(T t, Y y) {
    }

    /* renamed from: k */
    public synchronized Y m12970k(T t, Y y) {
        int mo12972i = mo12972i(y);
        long j = mo12972i;
        Y y2 = null;
        if (j >= this.f14967c) {
            mo12971j(t, y);
            return null;
        }
        if (y != null) {
            this.f14968d += j;
        }
        C3953a<Y> put = this.f14965a.put(t, y == null ? null : new C3953a<>(y, mo12972i));
        if (put != null) {
            this.f14968d -= put.f14970b;
            if (!put.f14969a.equals(y)) {
                mo12971j(t, put.f14969a);
            }
        }
        m12975f();
        if (put != null) {
            y2 = put.f14969a;
        }
        return y2;
    }

    /* renamed from: l */
    public synchronized Y m12969l(T t) {
        C3953a<Y> remove = this.f14965a.remove(t);
        if (remove == null) {
            return null;
        }
        this.f14968d -= remove.f14970b;
        return remove.f14969a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public synchronized void m12968m(long j) {
        while (this.f14968d > j) {
            Iterator<Map.Entry<T, C3953a<Y>>> it = this.f14965a.entrySet().iterator();
            Map.Entry<T, C3953a<Y>> next = it.next();
            C3953a<Y> value = next.getValue();
            this.f14968d -= value.f14970b;
            T key = next.getKey();
            it.remove();
            mo12971j(key, value.f14969a);
        }
    }
}
