package com.bumptech.glide.request.p149b;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.p149b.ViewTransition;

/* renamed from: com.bumptech.glide.request.b.h */
/* loaded from: classes.dex */
public class ViewAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    private final ViewTransition.AbstractC1977a f12506a;

    /* renamed from: b */
    private Transition<R> f12507b;

    public ViewAnimationFactory(Animation animation) {
        this(new C1974a(animation));
    }

    public ViewAnimationFactory(int i) {
        this(new C1975b(i));
    }

    ViewAnimationFactory(ViewTransition.AbstractC1977a aVar) {
        this.f12506a = aVar;
    }

    @Override // com.bumptech.glide.request.p149b.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo24334a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.m24338b();
        }
        if (this.f12507b == null) {
            this.f12507b = new ViewTransition(this.f12506a);
        }
        return this.f12507b;
    }

    /* compiled from: ViewAnimationFactory.java */
    /* renamed from: com.bumptech.glide.request.b.h$a */
    /* loaded from: classes.dex */
    private static class C1974a implements ViewTransition.AbstractC1977a {

        /* renamed from: a */
        private final Animation f12508a;

        C1974a(Animation animation) {
            this.f12508a = animation;
        }

        @Override // com.bumptech.glide.request.p149b.ViewTransition.AbstractC1977a
        /* renamed from: a */
        public Animation mo24331a(Context context) {
            return this.f12508a;
        }
    }

    /* compiled from: ViewAnimationFactory.java */
    /* renamed from: com.bumptech.glide.request.b.h$b */
    /* loaded from: classes.dex */
    private static class C1975b implements ViewTransition.AbstractC1977a {

        /* renamed from: a */
        private final int f12509a;

        C1975b(int i) {
            this.f12509a = i;
        }

        @Override // com.bumptech.glide.request.p149b.ViewTransition.AbstractC1977a
        /* renamed from: a */
        public Animation mo24331a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f12509a);
        }
    }
}
