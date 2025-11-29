package com.bumptech.glide.load.resource;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.C1995k;

/* renamed from: com.bumptech.glide.load.resource.b */
/* loaded from: classes.dex */
public class SimpleResource<T> implements Resource<T> {

    /* renamed from: a */
    protected final T f12091a;

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: e */
    public final int mo24567e() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    /* renamed from: f */
    public void mo24566f() {
    }

    public SimpleResource(@NonNull T t) {
        this.f12091a = (T) C1995k.m24189a(t);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: c */
    public Class<T> mo24568c() {
        return (Class<T>) this.f12091a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    @NonNull
    /* renamed from: d */
    public final T mo24617d() {
        return this.f12091a;
    }
}
