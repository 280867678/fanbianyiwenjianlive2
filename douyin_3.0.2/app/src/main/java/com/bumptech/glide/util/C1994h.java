package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* renamed from: com.bumptech.glide.util.h */
/* loaded from: classes.dex */
public class C1994h<T, Y> {

    /* renamed from: a */
    private final Map<T, Y> f12611a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    private final long f12612b;

    /* renamed from: c */
    private long f12613c;

    /* renamed from: d */
    private long f12614d;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public int mo24203a(@Nullable Y y) {
        return 1;
    }

    /* renamed from: a */
    protected void mo24202a(@NonNull T t, @Nullable Y y) {
    }

    public C1994h(long j) {
        this.f12612b = j;
        this.f12613c = j;
    }

    /* renamed from: a */
    public synchronized void m24205a(float f) {
        if (f >= 0.0f) {
            this.f12613c = Math.round(((float) this.f12612b) * f);
            m24194e();
        } else {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
    }

    /* renamed from: d */
    protected synchronized int m24196d() {
        return this.f12611a.size();
    }

    /* renamed from: b */
    public synchronized long m24201b() {
        return this.f12613c;
    }

    /* renamed from: a */
    public synchronized long m24206a() {
        return this.f12614d;
    }

    /* renamed from: b */
    public synchronized boolean m24200b(@NonNull T t) {
        return this.f12611a.containsKey(t);
    }

    @Nullable
    /* renamed from: c */
    public synchronized Y m24197c(@NonNull T t) {
        return this.f12611a.get(t);
    }

    @Nullable
    /* renamed from: b */
    public synchronized Y m24199b(@NonNull T t, @Nullable Y y) {
        long a = mo24203a((C1994h<T, Y>) y);
        if (a >= this.f12613c) {
            mo24202a(t, y);
            return null;
        }
        if (y != null) {
            this.f12614d += a;
        }
        Y put = this.f12611a.put(t, y);
        if (put != null) {
            this.f12614d -= mo24203a((C1994h<T, Y>) put);
            if (!put.equals(y)) {
                mo24202a(t, put);
            }
        }
        m24194e();
        return put;
    }

    @Nullable
    /* renamed from: d */
    public synchronized Y m24195d(@NonNull T t) {
        Y remove;
        remove = this.f12611a.remove(t);
        if (remove != null) {
            this.f12614d -= mo24203a((C1994h<T, Y>) remove);
        }
        return remove;
    }

    /* renamed from: c */
    public void m24198c() {
        m24204a(0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public synchronized void m24204a(long j) {
        while (this.f12614d > j) {
            Iterator<Map.Entry<T, Y>> it = this.f12611a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f12614d -= mo24203a((C1994h<T, Y>) value);
            T key = next.getKey();
            it.remove();
            mo24202a(key, value);
        }
    }

    /* renamed from: e */
    private void m24194e() {
        m24204a(this.f12613c);
    }
}
