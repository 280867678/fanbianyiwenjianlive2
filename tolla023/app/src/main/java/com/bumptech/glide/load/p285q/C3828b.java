package com.bumptech.glide.load.p285q;

import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.p300t.C4029j;

/* renamed from: com.bumptech.glide.load.q.b */
/* loaded from: classes.dex */
public class C3828b<T> implements AbstractC3731v<T> {

    /* renamed from: a */
    protected final T f14709a;

    public C3828b(T t) {
        this.f14709a = (T) C4029j.m13872d(t);
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    /* renamed from: c */
    public Class<T> mo14280c() {
        return (Class<T>) this.f14709a.getClass();
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public final T get() {
        return this.f14709a;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.p279o.AbstractC3731v
    public void recycle() {
    }
}
