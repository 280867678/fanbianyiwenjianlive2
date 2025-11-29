package com.bumptech.glide.request.p156b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p156b.ViewPropertyTransition;

/* renamed from: com.bumptech.glide.request.b.i */
/* loaded from: classes.dex */
public class ViewPropertyAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    private final ViewPropertyTransition.AbstractC2261a f14254a;

    /* renamed from: b */
    private ViewPropertyTransition<R> f14255b;

    public ViewPropertyAnimationFactory(ViewPropertyTransition.AbstractC2261a aVar) {
        this.f14254a = aVar;
    }

    @Override // com.bumptech.glide.request.p156b.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo27467a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.m27471b();
        }
        if (this.f14255b == null) {
            this.f14255b = new ViewPropertyTransition<>(this.f14254a);
        }
        return this.f14255b;
    }
}
