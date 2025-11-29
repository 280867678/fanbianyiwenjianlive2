package com.bumptech.glide.request.p149b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.b.e */
/* loaded from: classes.dex */
public class NoTransition<R> implements Transition<R> {

    /* renamed from: a */
    static final NoTransition<?> f12504a = new NoTransition<>();

    /* renamed from: b */
    private static final TransitionFactory<?> f12505b = new C1972a();

    @Override // com.bumptech.glide.request.p149b.Transition
    /* renamed from: a */
    public boolean mo24332a(Object obj, Transition.AbstractC1973a aVar) {
        return false;
    }

    /* compiled from: NoTransition.java */
    /* renamed from: com.bumptech.glide.request.b.e$a */
    /* loaded from: classes.dex */
    public static class C1972a<R> implements TransitionFactory<R> {
        @Override // com.bumptech.glide.request.p149b.TransitionFactory
        /* renamed from: a */
        public Transition<R> mo24334a(DataSource dataSource, boolean z) {
            return NoTransition.f12504a;
        }
    }

    /* renamed from: a */
    public static <R> TransitionFactory<R> m24339a() {
        return (TransitionFactory<R>) f12505b;
    }

    /* renamed from: b */
    public static <R> Transition<R> m24338b() {
        return f12504a;
    }
}
