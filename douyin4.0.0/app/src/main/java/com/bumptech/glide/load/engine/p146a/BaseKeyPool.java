package com.bumptech.glide.load.engine.p146a;

import com.bumptech.glide.load.engine.p146a.Poolable;
import com.bumptech.glide.util.C2281l;
import java.util.Queue;

/* renamed from: com.bumptech.glide.load.engine.a.d */
/* loaded from: classes.dex */
abstract class BaseKeyPool<T extends Poolable> {

    /* renamed from: a */
    private static final int f13433a = 20;

    /* renamed from: b */
    private final Queue<T> f13434b = C2281l.m27314a(20);

    /* renamed from: b */
    abstract T mo28163b();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public T m28247c() {
        T poll = this.f13434b.poll();
        return poll == null ? mo28163b() : poll;
    }

    /* renamed from: a */
    public void m28248a(T t) {
        if (this.f13434b.size() < 20) {
            this.f13434b.offer(t);
        }
    }
}
