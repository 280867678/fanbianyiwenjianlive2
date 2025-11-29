package com.bumptech.glide.util;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class LruCache<T, Y> {

    /* renamed from: a */
    public final Map<T, Entry<Y>> f12364a = new LinkedHashMap(100, 0.75f, true);

    /* renamed from: b */
    public final long f12365b;

    /* renamed from: c */
    public long f12366c;

    /* renamed from: d */
    public long f12367d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Entry<Y> {

        /* renamed from: a */
        public final Y f12368a;

        /* renamed from: b */
        public final int f12369b;

        public Entry(Y y, int i) {
            this.f12368a = y;
            this.f12369b = i;
        }
    }

    public LruCache(long j) {
        this.f12365b = j;
        this.f12366c = j;
    }

    @Nullable
    /* renamed from: a */
    public synchronized Y m32092a(@NonNull T t) {
        Entry<Y> entry;
        entry = this.f12364a.get(t);
        return entry != null ? entry.f12368a : null;
    }

    /* renamed from: a */
    public void mo32091a(@NonNull T t, @Nullable Y y) {
    }

    /* renamed from: b */
    public int mo32089b(@Nullable Y y) {
        return 1;
    }

    /* renamed from: b */
    public synchronized long m32090b() {
        return this.f12367d;
    }

    /* renamed from: c */
    public synchronized long m32087c() {
        return this.f12366c;
    }

    /* renamed from: d */
    public final void m32085d() {
        m32093a(this.f12366c);
    }

    @Nullable
    /* renamed from: b */
    public synchronized Y m32088b(@NonNull T t, @Nullable Y y) {
        int b = mo32089b(y);
        long j = b;
        Y y2 = null;
        if (j >= this.f12366c) {
            mo32091a(t, y);
            return null;
        }
        if (y != null) {
            this.f12367d += j;
        }
        Entry<Y> put = this.f12364a.put(t, y == null ? null : new Entry<>(y, b));
        if (put != null) {
            this.f12367d -= put.f12369b;
            if (!put.f12368a.equals(y)) {
                mo32091a(t, put.f12368a);
            }
        }
        m32085d();
        if (put != null) {
            y2 = put.f12368a;
        }
        return y2;
    }

    @Nullable
    /* renamed from: c */
    public synchronized Y m32086c(@NonNull T t) {
        Entry<Y> remove = this.f12364a.remove(t);
        if (remove == null) {
            return null;
        }
        this.f12367d -= remove.f12369b;
        return remove.f12368a;
    }

    /* renamed from: a */
    public void m32094a() {
        m32093a(0L);
    }

    /* renamed from: a */
    public synchronized void m32093a(long j) {
        while (this.f12367d > j) {
            Iterator<Map.Entry<T, Entry<Y>>> it = this.f12364a.entrySet().iterator();
            Map.Entry<T, Entry<Y>> next = it.next();
            Entry<Y> value = next.getValue();
            this.f12367d -= value.f12369b;
            T key = next.getKey();
            it.remove();
            mo32091a(key, value.f12368a);
        }
    }
}
