package com.bumptech.glide.load.engine.p139a;

import com.bumptech.glide.load.engine.p139a.Poolable;
import com.bumptech.glide.util.C1996l;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.engine.a.d */
/* loaded from: classes.dex */
abstract class BaseKeyPool<T extends Poolable> {

    /* renamed from: a */
    private static final int f11689a = 20;

    /* renamed from: b */
    private final Queue<T> f11690b = C1996l.m24181a(20);

    /* renamed from: b */
    abstract T mo25030b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public T m25114c() {
        T poll = this.f11690b.poll();
        return poll == null ? mo25030b() : poll;
    }

    /* renamed from: a */
    public void m25115a(T t) {
        if (this.f11690b.size() < 20) {
            this.f11690b.offer(t);
        }
    }
}
