package com.bumptech.glide.load.p274o.p275a0;

import com.bumptech.glide.load.p274o.p275a0.AbstractC3572m;
import com.bumptech.glide.p295t.C3957k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.o.a0.d */
/* loaded from: classes.dex */
abstract class AbstractC3558d<T extends AbstractC3572m> {

    /* renamed from: a */
    private final Queue<T> f14114a = C3957k.m12954f(20);

    /* renamed from: a */
    abstract T mo13841a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public T m13909b() {
        T poll = this.f14114a.poll();
        return poll == null ? mo13841a() : poll;
    }

    /* renamed from: c */
    public void m13908c(T t) {
        if (this.f14114a.size() < 20) {
            this.f14114a.offer(t);
        }
    }
}
