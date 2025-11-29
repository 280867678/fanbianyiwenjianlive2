package com.bumptech.glide.load.resource;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C2280k;

/* renamed from: com.bumptech.glide.load.resource.b */
/* loaded from: classes.dex */
public class SimpleResource<T> implements Resource<T> {

    /* renamed from: a */
    protected final T f13835a;

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public final int mo27700e() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo27699f() {
    }

    public SimpleResource(@NonNull T t) {
        this.f13835a = (T) C2280k.m27322a(t);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<T> mo27701c() {
        return (Class<T>) this.f13835a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: d */
    public final T mo27750d() {
        return this.f13835a;
    }
}
