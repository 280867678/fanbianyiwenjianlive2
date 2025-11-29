package com.bumptech.glide.p237e.p239b;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;

/* renamed from: com.bumptech.glide.e.b.c */
/* loaded from: classes.dex */
public class NoTransition<R> implements AbstractC2705d<R> {

    /* renamed from: a */
    static final NoTransition<?> f13563a = new NoTransition<>();

    /* renamed from: b */
    private static final TransitionFactory<?> f13564b = new C2704a();

    @Override // com.bumptech.glide.p237e.p239b.AbstractC2705d
    /* renamed from: a */
    public boolean mo11327a(Object obj, AbstractC2705d.AbstractC2706a aVar) {
        return false;
    }

    /* compiled from: NoTransition.java */
    /* renamed from: com.bumptech.glide.e.b.c$a */
    /* loaded from: classes.dex */
    public static class C2704a<R> implements TransitionFactory<R> {
        @Override // com.bumptech.glide.p237e.p239b.TransitionFactory
        /* renamed from: a */
        public AbstractC2705d<R> mo11324a(DataSource aVar, boolean z) {
            return NoTransition.f13563a;
        }
    }

    /* renamed from: a */
    public static <R> TransitionFactory<R> m11329a() {
        return (TransitionFactory<R>) f13564b;
    }

    /* renamed from: b */
    public static <R> AbstractC2705d<R> m11328b() {
        return f13563a;
    }
}
