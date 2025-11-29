package com.bumptech.glide.load.engine.bitmap_recycle;

import com.bumptech.glide.load.engine.bitmap_recycle.Poolable;
import com.bumptech.glide.util.Util;
import java.util.Queue;

/* loaded from: classes.dex */
public abstract class BaseKeyPool<T extends Poolable> {

    /* renamed from: a */
    public final Queue<T> f11689a = Util.m32073a(20);

    /* renamed from: a */
    public abstract T mo32747a();

    /* renamed from: a */
    public void m32813a(T t) {
        if (this.f11689a.size() < 20) {
            this.f11689a.offer(t);
        }
    }

    /* renamed from: b */
    public T m32812b() {
        T poll = this.f11689a.poll();
        return poll == null ? mo32747a() : poll;
    }
}
