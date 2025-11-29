package com.bumptech.glide.load.p280q;

import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.p295t.C3956j;

/* renamed from: com.bumptech.glide.load.q.b */
/* loaded from: classes.dex */
public class C3755b<T> implements AbstractC3658v<T> {

    /* renamed from: a */
    protected final T f14536a;

    public C3755b(T t) {
        this.f14536a = (T) C3956j.m12961d(t);
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    /* renamed from: c */
    public Class<T> mo13369c() {
        return (Class<T>) this.f14536a.getClass();
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public final T get() {
        return this.f14536a;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.p274o.AbstractC3658v
    public void recycle() {
    }
}
