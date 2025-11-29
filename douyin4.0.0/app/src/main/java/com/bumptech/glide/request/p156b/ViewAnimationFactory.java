package com.bumptech.glide.request.p156b;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p156b.ViewTransition;

/* renamed from: com.bumptech.glide.request.b.h */
/* loaded from: classes.dex */
public class ViewAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    private final ViewTransition.AbstractC2262a f14250a;

    /* renamed from: b */
    private Transition<R> f14251b;

    public ViewAnimationFactory(Animation animation) {
        this(new C2259a(animation));
    }

    public ViewAnimationFactory(int i) {
        this(new C2260b(i));
    }

    ViewAnimationFactory(ViewTransition.AbstractC2262a aVar) {
        this.f14250a = aVar;
    }

    @Override // com.bumptech.glide.request.p156b.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo27467a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.m27471b();
        }
        if (this.f14251b == null) {
            this.f14251b = new ViewTransition(this.f14250a);
        }
        return this.f14251b;
    }

    /* compiled from: ViewAnimationFactory.java */
    /* renamed from: com.bumptech.glide.request.b.h$a */
    /* loaded from: classes.dex */
    private static class C2259a implements ViewTransition.AbstractC2262a {

        /* renamed from: a */
        private final Animation f14252a;

        C2259a(Animation animation) {
            this.f14252a = animation;
        }

        @Override // com.bumptech.glide.request.p156b.ViewTransition.AbstractC2262a
        /* renamed from: a */
        public Animation mo27464a(Context context) {
            return this.f14252a;
        }
    }

    /* compiled from: ViewAnimationFactory.java */
    /* renamed from: com.bumptech.glide.request.b.h$b */
    /* loaded from: classes.dex */
    private static class C2260b implements ViewTransition.AbstractC2262a {

        /* renamed from: a */
        private final int f14253a;

        C2260b(int i) {
            this.f14253a = i;
        }

        @Override // com.bumptech.glide.request.p156b.ViewTransition.AbstractC2262a
        /* renamed from: a */
        public Animation mo27464a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f14253a);
        }
    }
}
