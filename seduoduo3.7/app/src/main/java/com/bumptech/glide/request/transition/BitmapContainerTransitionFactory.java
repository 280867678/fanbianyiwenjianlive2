package com.bumptech.glide.request.transition;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public abstract class BitmapContainerTransitionFactory<R> implements TransitionFactory<R> {

    /* renamed from: a */
    public final TransitionFactory<Drawable> f12319a;

    /* loaded from: classes.dex */
    private final class BitmapGlideAnimation implements Transition<R> {

        /* renamed from: a */
        public final Transition<Drawable> f12320a;

        public BitmapGlideAnimation(Transition<Drawable> transition) {
            this.f12320a = transition;
        }

        @Override // com.bumptech.glide.request.transition.Transition
        /* renamed from: a */
        public boolean mo32117a(R r, Transition.ViewAdapter viewAdapter) {
            return this.f12320a.mo32117a(new BitmapDrawable(viewAdapter.getView().getResources(), BitmapContainerTransitionFactory.this.mo32126a(r)), viewAdapter);
        }
    }

    /* renamed from: a */
    public abstract Bitmap mo32126a(R r);

    @Override // com.bumptech.glide.request.transition.TransitionFactory
    /* renamed from: a */
    public Transition<R> mo32119a(DataSource dataSource, boolean z) {
        return new BitmapGlideAnimation(this.f12319a.mo32119a(dataSource, z));
    }
}
