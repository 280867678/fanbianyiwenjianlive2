package com.bumptech.glide.request.target;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.transition.Transition;

/* loaded from: classes.dex */
public abstract class ImageViewTarget<Z> extends ViewTarget<ImageView, Z> implements Transition.ViewAdapter {
    @Nullable

    /* renamed from: i */
    public Animatable f12295i;

    public ImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32150a(@Nullable Drawable drawable) {
        super.mo32150a(drawable);
        m32158d((ImageViewTarget<Z>) null);
        mo32120d(drawable);
    }

    @Override // com.bumptech.glide.request.target.ViewTarget, com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    /* renamed from: b */
    public void mo32146b(@Nullable Drawable drawable) {
        super.mo32146b(drawable);
        Animatable animatable = this.f12295i;
        if (animatable != null) {
            animatable.stop();
        }
        m32158d((ImageViewTarget<Z>) null);
        mo32120d(drawable);
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
    /* renamed from: c */
    public void mo32049c(@Nullable Drawable drawable) {
        super.mo32049c(drawable);
        m32158d((ImageViewTarget<Z>) null);
        mo32120d(drawable);
    }

    /* renamed from: c */
    public abstract void mo32152c(@Nullable Z z);

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    @Nullable
    /* renamed from: d */
    public Drawable mo32121d() {
        return ((ImageView) this.f12308d).getDrawable();
    }

    @Override // com.bumptech.glide.request.transition.Transition.ViewAdapter
    /* renamed from: d */
    public void mo32120d(Drawable drawable) {
        ((ImageView) this.f12308d).setImageDrawable(drawable);
    }

    /* renamed from: d */
    public final void m32158d(@Nullable Z z) {
        mo32152c((ImageViewTarget<Z>) z);
        m32159b((ImageViewTarget<Z>) z);
    }

    @Override // com.bumptech.glide.request.target.Target
    /* renamed from: a */
    public void mo32050a(@NonNull Z z, @Nullable Transition<? super Z> transition) {
        if (transition == null || !transition.mo32117a(z, this)) {
            m32158d((ImageViewTarget<Z>) z);
        } else {
            m32159b((ImageViewTarget<Z>) z);
        }
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo32160b() {
        Animatable animatable = this.f12295i;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: a */
    public void mo32161a() {
        Animatable animatable = this.f12295i;
        if (animatable != null) {
            animatable.start();
        }
    }

    /* renamed from: b */
    public final void m32159b(@Nullable Z z) {
        if (z instanceof Animatable) {
            this.f12295i = (Animatable) z;
            this.f12295i.start();
            return;
        }
        this.f12295i = null;
    }
}
