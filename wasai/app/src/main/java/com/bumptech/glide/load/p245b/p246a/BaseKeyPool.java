package com.bumptech.glide.load.p245b.p246a;

import com.bumptech.glide.load.p245b.p246a.Poolable;
import com.bumptech.glide.p241g.C2726k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.b.a.d */
/* loaded from: classes.dex */
abstract class BaseKeyPool<T extends Poolable> {

    /* renamed from: a */
    private final Queue<T> f13780a = C2726k.m11206a(20);

    /* renamed from: b */
    abstract T mo10988b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public T m11059c() {
        T poll = this.f13780a.poll();
        return poll == null ? mo10988b() : poll;
    }

    /* renamed from: a */
    public void m11060a(T t) {
        if (this.f13780a.size() < 20) {
            this.f13780a.offer(t);
        }
    }
}
