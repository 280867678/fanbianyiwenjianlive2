package com.bumptech.glide.request.transition;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.ViewTransition;

/* loaded from: classes.dex */
public class ViewAnimationFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    public final ViewTransition.ViewTransitionAnimationFactory f12329a;

    /* renamed from: b */
    public Transition<R> f12330b;

    /* loaded from: classes.dex */
    private static class ConcreteViewTransitionAnimationFactory implements ViewTransition.ViewTransitionAnimationFactory {

        /* renamed from: a */
        public final Animation f12331a;

        @Override // com.bumptech.glide.request.transition.ViewTransition.ViewTransitionAnimationFactory
        /* renamed from: a */
        public Animation mo32116a(Context context) {
            return this.f12331a;
        }
    }

    /* loaded from: classes.dex */
    private static class ResourceViewTransitionAnimationFactory implements ViewTransition.ViewTransitionAnimationFactory {

        /* renamed from: a */
        public final int f12332a;

        @Override // com.bumptech.glide.request.transition.ViewTransition.ViewTransitionAnimationFactory
        /* renamed from: a */
        public Animation mo32116a(Context context) {
            return AnimationUtils.loadAnimation(context, this.f12332a);
        }
    }

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo32119a(DataSource dataSource, boolean z) {
        if (dataSource == DataSource.MEMORY_CACHE || !z) {
            return NoTransition.m32123a();
        }
        if (this.f12330b == null) {
            this.f12330b = new ViewTransition(this.f12329a);
        }
        return this.f12330b;
    }
}
