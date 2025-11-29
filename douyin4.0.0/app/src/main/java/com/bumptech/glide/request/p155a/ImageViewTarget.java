package com.bumptech.glide.request.p155a;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.p156b.Transition;

/* renamed from: com.bumptech.glide.request.a.j */
/* loaded from: classes.dex */
public abstract class ImageViewTarget<Z> extends ViewTarget<ImageView, Z> implements Transition.AbstractC2258a {
    @Nullable

    /* renamed from: b */
    private Animatable f14202b;

    /* renamed from: a */
    protected abstract void mo27506a(@Nullable Z z);

    public ImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public ImageViewTarget(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    @Override // com.bumptech.glide.request.p156b.Transition.AbstractC2258a
    @Nullable
    /* renamed from: e */
    public Drawable mo27470e() {
        return ((ImageView) this.f14218a).getDrawable();
    }

    @Override // com.bumptech.glide.request.p156b.Transition.AbstractC2258a
    /* renamed from: e */
    public void mo27469e(Drawable drawable) {
        ((ImageView) this.f14218a).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.p155a.ViewTarget, com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo27462a(@Nullable Drawable drawable) {
        super.mo27462a(drawable);
        m27514b((ImageViewTarget<Z>) null);
        mo27469e(drawable);
    }

    @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
    /* renamed from: b */
    public void mo7037b(@Nullable Drawable drawable) {
        super.mo7037b(drawable);
        m27514b((ImageViewTarget<Z>) null);
        mo27469e(drawable);
    }

    @Override // com.bumptech.glide.request.p155a.ViewTarget, com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.request.p155a.Target
    /* renamed from: c */
    public void mo27455c(@Nullable Drawable drawable) {
        super.mo27455c(drawable);
        Animatable animatable = this.f14202b;
        if (animatable != null) {
            animatable.stop();
        }
        m27514b((ImageViewTarget<Z>) null);
        mo27469e(drawable);
    }

    @Override // com.bumptech.glide.request.p155a.Target
    /* renamed from: a */
    public void mo7038a(@NonNull Z z, @Nullable Transition<? super Z> fVar) {
        if (fVar == null || !fVar.mo27465a(z, this)) {
            m27514b((ImageViewTarget<Z>) z);
        } else {
            m27513c((ImageViewTarget<Z>) z);
        }
    }

    @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo27458b() {
        Animatable animatable = this.f14202b;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.request.p155a.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo27456c() {
        Animatable animatable = this.f14202b;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: b */
    private void m27514b(@Nullable Z z) {
        mo27506a((ImageViewTarget<Z>) z);
        m27513c((ImageViewTarget<Z>) z);
    }

    /* renamed from: c */
    private void m27513c(@Nullable Z z) {
        if (z instanceof Animatable) {
            this.f14202b = (Animatable) z;
            this.f14202b.start();
            return;
        }
        this.f14202b = null;
    }
}
