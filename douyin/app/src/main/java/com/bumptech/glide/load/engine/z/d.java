package com.bumptech.glide.load.engine.z;

import com.bumptech.glide.load.engine.z.m;
import com.bumptech.glide.util.l;
import java.util.Queue;

/* compiled from: BaseKeyPool.java */
/* loaded from: classes.dex */
abstract class d<T extends m> {

    /* renamed from: b  reason: collision with root package name */
    private static final int f3871b = 20;

    /* renamed from: a  reason: collision with root package name */
    private final Queue<T> f3872a = l.a(20);

    abstract T a();

    public void a(T t) {
        if (this.f3872a.size() < 20) {
            this.f3872a.offer(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public T b() {
        T poll = this.f3872a.poll();
        return poll == null ? a() : poll;
    }
}
