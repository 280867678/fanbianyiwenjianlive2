package com.bumptech.glide.load.p252d;

import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.p241g.C2725j;

/* renamed from: com.bumptech.glide.load.d.a */
/* loaded from: classes.dex */
public class SimpleResource<T> implements Resource<T> {

    /* renamed from: a */
    protected final T f14192a;

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: e */
    public final int mo10528e() {
        return 1;
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: f */
    public void mo10527f() {
    }

    public SimpleResource(T t) {
        this.f14192a = (T) C2725j.m11214a(t);
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: c */
    public Class<T> mo10529c() {
        return (Class<T>) this.f14192a.getClass();
    }

    @Override // com.bumptech.glide.load.p245b.Resource
    /* renamed from: d */
    public final T mo10575d() {
        return this.f14192a;
    }
}
