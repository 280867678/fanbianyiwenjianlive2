package com.bumptech.glide.request.p156b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.b.e */
/* loaded from: classes.dex */
public class NoTransition<R> implements Transition<R> {

    /* renamed from: a */
    static final NoTransition<?> f14248a = new NoTransition<>();

    /* renamed from: b */
    private static final TransitionFactory<?> f14249b = new C2257a();

    @Override // com.bumptech.glide.request.p156b.Transition
    /* renamed from: a */
    public boolean mo27465a(Object obj, Transition.AbstractC2258a aVar) {
        return false;
    }

    /* compiled from: NoTransition.java */
    /* renamed from: com.bumptech.glide.request.b.e$a */
    /* loaded from: classes.dex */
    public static class C2257a<R> implements TransitionFactory<R> {
        @Override // com.bumptech.glide.request.p156b.TransitionFactory
        /* renamed from: a */
        public Transition<R> mo27467a(DataSource dataSource, boolean z) {
            return NoTransition.f14248a;
        }
    }

    /* renamed from: a */
    public static <R> TransitionFactory<R> m27472a() {
        return (TransitionFactory<R>) f14249b;
    }

    /* renamed from: b */
    public static <R> Transition<R> m27471b() {
        return f14248a;
    }
}
