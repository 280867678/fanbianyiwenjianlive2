package com.bumptech.glide.request.p149b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p149b.ViewPropertyTransition;

/* renamed from: com.bumptech.glide.request.b.i */
/* loaded from: classes.dex */
public class ViewPropertyAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    private final ViewPropertyTransition.AbstractC1976a f12510a;

    /* renamed from: b */
    private ViewPropertyTransition<R> f12511b;

    public ViewPropertyAnimationFactory(ViewPropertyTransition.AbstractC1976a aVar) {
        this.f12510a = aVar;
    }

    @Override // com.bumptech.glide.request.p149b.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo24334a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.m24338b();
        }
        if (this.f12511b == null) {
            this.f12511b = new ViewPropertyTransition<>(this.f12510a);
        }
        return this.f12511b;
    }
}
