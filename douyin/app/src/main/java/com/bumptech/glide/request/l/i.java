package com.bumptech.glide.request.l;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.l.j;

/* compiled from: ViewPropertyAnimationFactory.java */
/* loaded from: classes.dex */
public class i<R> implements g<R> {

    /* renamed from: a  reason: collision with root package name */
    private final j.a f4224a;

    /* renamed from: b  reason: collision with root package name */
    private j<R> f4225b;

    public i(j.a aVar) {
        this.f4224a = aVar;
    }

    @Override // com.bumptech.glide.request.l.g
    public f<R> a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return e.a();
        }
        if (this.f4225b == null) {
            this.f4225b = new j<>(this.f4224a);
        }
        return this.f4225b;
    }
}
