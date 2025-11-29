package com.bumptech.glide.request.transition;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public class NoTransition<R> implements Transition<R> {

    /* renamed from: a */
    public static final NoTransition<?> f12327a = new NoTransition<>();

    /* renamed from: b */
    public static final TransitionFactory<?> f12328b = new NoAnimationFactory();

    /* loaded from: classes.dex */
    public static class NoAnimationFactory<R> implements TransitionFactory<R> {
        @Override // com.bumptech.glide.request.transition.TransitionFactory
        /* renamed from: a */
        public Transition<R> mo32119a(DataSource dataSource, boolean z) {
            return NoTransition.f12327a;
        }
    }

    /* renamed from: a */
    public static <R> Transition<R> m32123a() {
        return f12327a;
    }

    /* renamed from: b */
    public static <R> TransitionFactory<R> m32122b() {
        return (TransitionFactory<R>) f12328b;
    }

    @Override // com.bumptech.glide.request.transition.Transition
    /* renamed from: a */
    public boolean mo32117a(Object obj, Transition.ViewAdapter viewAdapter) {
        return false;
    }
}
