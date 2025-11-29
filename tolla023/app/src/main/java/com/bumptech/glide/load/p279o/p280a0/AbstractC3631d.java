package com.bumptech.glide.load.p279o.p280a0;

import com.bumptech.glide.load.p279o.p280a0.AbstractC3645m;
import com.bumptech.glide.p300t.C4030k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.o.a0.d */
/* loaded from: classes.dex */
abstract class AbstractC3631d<T extends AbstractC3645m> {

    /* renamed from: a */
    private final Queue<T> f14287a = C4030k.m13865f(20);

    /* renamed from: a */
    abstract T mo14752a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public T m14820b() {
        T poll = this.f14287a.poll();
        return poll == null ? mo14752a() : poll;
    }

    /* renamed from: c */
    public void m14819c(T t) {
        if (this.f14287a.size() < 20) {
            this.f14287a.offer(t);
        }
    }
}
