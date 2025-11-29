package com.bumptech.glide.load.p275o.p276a0;

import com.bumptech.glide.load.p275o.p276a0.AbstractC3554m;
import com.bumptech.glide.p296t.C3939k;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.o.a0.d */
/* loaded from: classes.dex */
abstract class AbstractC3540d<T extends AbstractC3554m> {

    /* renamed from: a */
    private final Queue<T> f14108a = C3939k.m17446f(20);

    /* renamed from: a */
    abstract T mo13039a();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public T mo13042b() {
        T poll = this.f14108a.poll();
        return poll == null ? mo13039a() : poll;
    }

    /* renamed from: c */
    public void mo13043c(T t) {
        if (this.f14108a.size() < 20) {
            this.f14108a.offer(t);
        }
    }
}
