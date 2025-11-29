package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: LruCache.java */
/* loaded from: classes.dex */
public class h<T, Y> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<T, Y> f4237a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b  reason: collision with root package name */
    private final long f4238b;

    /* renamed from: c  reason: collision with root package name */
    private long f4239c;

    /* renamed from: d  reason: collision with root package name */
    private long f4240d;

    public h(long j) {
        this.f4238b = j;
        this.f4239c = j;
    }

    private void e() {
        a(this.f4239c);
    }

    public synchronized void a(float f) {
        if (f >= 0.0f) {
            this.f4239c = Math.round(((float) this.f4238b) * f);
            e();
        } else {
            throw new IllegalArgumentException("Multiplier must be >= 0");
        }
    }

    protected void a(@NonNull T t, @Nullable Y y) {
    }

    public synchronized long b() {
        return this.f4240d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int c(@Nullable Y y) {
        return 1;
    }

    public synchronized long c() {
        return this.f4239c;
    }

    protected synchronized int d() {
        return this.f4237a.size();
    }

    @Nullable
    public synchronized Y b(@NonNull T t) {
        return this.f4237a.get(t);
    }

    @Nullable
    public synchronized Y d(@NonNull T t) {
        Y remove;
        remove = this.f4237a.remove(t);
        if (remove != null) {
            this.f4240d -= c(remove);
        }
        return remove;
    }

    @Nullable
    public synchronized Y b(@NonNull T t, @Nullable Y y) {
        long c2 = c(y);
        if (c2 >= this.f4239c) {
            a(t, y);
            return null;
        }
        if (y != null) {
            this.f4240d += c2;
        }
        Y put = this.f4237a.put(t, y);
        if (put != null) {
            this.f4240d -= c(put);
            if (!put.equals(y)) {
                a(t, put);
            }
        }
        e();
        return put;
    }

    public synchronized boolean a(@NonNull T t) {
        return this.f4237a.containsKey(t);
    }

    public void a() {
        a(0L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public synchronized void a(long j) {
        while (this.f4240d > j) {
            Iterator<Map.Entry<T, Y>> it = this.f4237a.entrySet().iterator();
            Map.Entry<T, Y> next = it.next();
            Y value = next.getValue();
            this.f4240d -= c(value);
            T key = next.getKey();
            it.remove();
            a(key, value);
        }
    }
}
