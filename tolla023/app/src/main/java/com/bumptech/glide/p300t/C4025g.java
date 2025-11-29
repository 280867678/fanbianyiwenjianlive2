package com.bumptech.glide.p300t;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.bumptech.glide.t.g */
/* loaded from: classes.dex */
public class C4025g<T, Y> {

    /* renamed from: a */
    private final Map<T, C4026a<Y>> f15138a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    private final long f15139b;

    /* renamed from: c */
    private long f15140c;

    /* renamed from: d */
    private long f15141d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bumptech.glide.t.g$a */
    /* loaded from: classes.dex */
    public static final class C4026a<Y> {

        /* renamed from: a */
        final Y f15142a;

        /* renamed from: b */
        final int f15143b;

        C4026a(Y y, int i) {
            this.f15142a = y;
            this.f15143b = i;
        }
    }

    public C4025g(long j) {
        this.f15139b = j;
        this.f15140c = j;
    }

    /* renamed from: f */
    private void m13886f() {
        m13879m(this.f15140c);
    }

    /* renamed from: b */
    public void m13887b() {
        m13879m(0L);
    }

    /* renamed from: g */
    public synchronized Y m13885g(T t) {
        C4026a<Y> c4026a;
        c4026a = this.f15138a.get(t);
        return c4026a != null ? c4026a.f15142a : null;
    }

    /* renamed from: h */
    public synchronized long m13884h() {
        return this.f15140c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: i */
    public int mo13883i(Y y) {
        return 1;
    }

    /* renamed from: j */
    protected void mo13882j(T t, Y y) {
    }

    /* renamed from: k */
    public synchronized Y m13881k(T t, Y y) {
        int mo13883i = mo13883i(y);
        long j = mo13883i;
        Y y2 = null;
        if (j >= this.f15140c) {
            mo13882j(t, y);
            return null;
        }
        if (y != null) {
            this.f15141d += j;
        }
        C4026a<Y> put = this.f15138a.put(t, y == null ? null : new C4026a<>(y, mo13883i));
        if (put != null) {
            this.f15141d -= put.f15143b;
            if (!put.f15142a.equals(y)) {
                mo13882j(t, put.f15142a);
            }
        }
        m13886f();
        if (put != null) {
            y2 = put.f15142a;
        }
        return y2;
    }

    /* renamed from: l */
    public synchronized Y m13880l(T t) {
        C4026a<Y> remove = this.f15138a.remove(t);
        if (remove == null) {
            return null;
        }
        this.f15141d -= remove.f15143b;
        return remove.f15142a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: m */
    public synchronized void m13879m(long j) {
        while (this.f15141d > j) {
            Iterator<Map.Entry<T, C4026a<Y>>> it = this.f15138a.entrySet().iterator();
            Map.Entry<T, C4026a<Y>> next = it.next();
            C4026a<Y> value = next.getValue();
            this.f15141d -= value.f15143b;
            T key = next.getKey();
            it.remove();
            mo13882j(key, value.f15142a);
        }
    }
}
