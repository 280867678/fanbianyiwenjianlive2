package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* renamed from: com.bumptech.glide.util.h */
/* loaded from: classes.dex */
public class C2279h<T, Y> {

    /* renamed from: a */
    private final Map<T, Y> f14355a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    private final long f14356b;

    /* renamed from: c */
    private long f14357c;

    /* renamed from: d */
    private long f14358d;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int mo27336a(@Nullable Y y) {
        return 1;
    }

    /* renamed from: a */
    protected void mo27335a(@NonNull T t, @Nullable Y y) {
    }

    public C2279h(long j) {
        this.f14356b = j;
        this.f14357c = j;
    }

    /* renamed from: a */
    public synchronized void m27338a(float f) {
        if (f >= 0.0f) {
            this.f14357c = Math.round(((float) this.f14356b) * f);
            m27327e();
        } else {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
    }

    /* renamed from: d */
    protected synchronized int m27329d() {
        return this.f14355a.size();
    }

    /* renamed from: b */
    public synchronized long m27334b() {
        return this.f14357c;
    }

    /* renamed from: a */
    public synchronized long m27339a() {
        return this.f14358d;
    }

    /* renamed from: b */
    public synchronized boolean m27333b(@NonNull T t) {
        return this.f14355a.containsKey(t);
    }

    @Nullable
    /* renamed from: c */
    public synchronized Y m27330c(@NonNull T t) {
        return this.f14355a.get(t);
    }

    @Nullable
    /* renamed from: b */
    public synchronized Y m27332b(@NonNull T t, @Nullable Y y) {
        long a = mo27336a((C2279h<T, Y>) y);
        if (a >= this.f14357c) {
            mo27335a(t, y);
            return null;
        }
        if (y != null) {
            this.f14358d += a;
        }
        Y put = this.f14355a.put(t, y);
        if (put != null) {
            this.f14358d -= mo27336a((C2279h<T, Y>) put);
            if (!put.equals(y)) {
                mo27335a(t, put);
            }
        }
        m27327e();
        return put;
    }

    @Nullable
    /* renamed from: d */
    public synchronized Y m27328d(@NonNull T t) {
        Y remove;
        remove = this.f14355a.remove(t);
        if (remove != null) {
            this.f14358d -= mo27336a((C2279h<T, Y>) remove);
        }
        return remove;
    }

    /* renamed from: c */
    public void m27331c() {
        m27337a(0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void m27337a(long j) {
        while (this.f14358d > j) {
            Iterator<Map.Entry<T, Y>> it = this.f14355a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f14358d -= mo27336a((C2279h<T, Y>) value);
            T key = next.getKey();
            it.remove();
            mo27335a(key, value);
        }
    }

    /* renamed from: e */
    private void m27327e() {
        m27337a(this.f14357c);
    }
}
