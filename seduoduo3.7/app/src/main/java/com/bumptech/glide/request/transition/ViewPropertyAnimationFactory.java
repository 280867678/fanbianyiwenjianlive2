package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.ViewPropertyTransition;

/* loaded from: classes.dex */
public class ViewPropertyAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    public final ViewPropertyTransition.Animator f12333a;

    /* renamed from: b */
    public ViewPropertyTransition<R> f12334b;

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo32119a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.m32123a();
        }
        if (this.f12334b == null) {
            this.f12334b = new ViewPropertyTransition<>(this.f12333a);
        }
        return this.f12334b;
    }
}
