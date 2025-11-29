package com.bumptech.glide.load.p281q;

import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.load.q.b */
/* loaded from: classes.dex */
public class C3737b<T> implements AbstractC3640v<T> {

    /* renamed from: a */
    protected final T f14530a;

    public C3737b(T t) {
        this.f14530a = (T) C3938j.m17439d(t);
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    /* renamed from: c */
    public Class<T> mo6930c() {
        return (Class<T>) this.f14530a.getClass();
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public final T get() {
        return this.f14530a;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public final int getSize() {
        return 1;
    }

    @Override // com.bumptech.glide.load.p275o.AbstractC3640v
    public void recycle() {
    }
}
