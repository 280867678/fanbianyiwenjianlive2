package com.bumptech.glide.request.p148a;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.p149b.Transition;

/* renamed from: com.bumptech.glide.request.a.j */
/* loaded from: classes.dex */
public abstract class ImageViewTarget<Z> extends ViewTarget<ImageView, Z> implements Transition.AbstractC1973a {
    @Nullable

    /* renamed from: b */
    private Animatable f12458b;

    /* renamed from: a */
    protected abstract void mo24373a(@Nullable Z z);

    public ImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Deprecated
    public ImageViewTarget(ImageView imageView, boolean z) {
        super(imageView, z);
    }

    @Override // com.bumptech.glide.request.p149b.Transition.AbstractC1973a
    @Nullable
    /* renamed from: e */
    public Drawable mo24337e() {
        return ((ImageView) this.f12474a).getDrawable();
    }

    @Override // com.bumptech.glide.request.p149b.Transition.AbstractC1973a
    /* renamed from: e */
    public void mo24336e(Drawable drawable) {
        ((ImageView) this.f12474a).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.request.p148a.ViewTarget, com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo24329a(@Nullable Drawable drawable) {
        super.mo24329a(drawable);
        m24381b((ImageViewTarget<Z>) null);
        mo24336e(drawable);
    }

    @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
    /* renamed from: b */
    public void mo24158b(@Nullable Drawable drawable) {
        super.mo24158b(drawable);
        m24381b((ImageViewTarget<Z>) null);
        mo24336e(drawable);
    }

    @Override // com.bumptech.glide.request.p148a.ViewTarget, com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.request.p148a.Target
    /* renamed from: c */
    public void mo24322c(@Nullable Drawable drawable) {
        super.mo24322c(drawable);
        Animatable animatable = this.f12458b;
        if (animatable != null) {
            animatable.stop();
        }
        m24381b((ImageViewTarget<Z>) null);
        mo24336e(drawable);
    }

    @Override // com.bumptech.glide.request.p148a.Target
    /* renamed from: a */
    public void mo7619a(@NonNull Z z, @Nullable Transition<? super Z> fVar) {
        if (fVar == null || !fVar.mo24332a(z, this)) {
            m24381b((ImageViewTarget<Z>) z);
        } else {
            m24380c((ImageViewTarget<Z>) z);
        }
    }

    @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: b */
    public void mo24325b() {
        Animatable animatable = this.f12458b;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.request.p148a.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo24323c() {
        Animatable animatable = this.f12458b;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: b */
    private void m24381b(@Nullable Z z) {
        mo24373a((ImageViewTarget<Z>) z);
        m24380c((ImageViewTarget<Z>) z);
    }

    /* renamed from: c */
    private void m24380c(@Nullable Z z) {
        if (z instanceof Animatable) {
            this.f12458b = (Animatable) z;
            this.f12458b.start();
            return;
        }
        this.f12458b = null;
    }
}
