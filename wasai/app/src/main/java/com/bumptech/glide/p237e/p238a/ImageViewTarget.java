package com.bumptech.glide.p237e.p238a;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;

/* renamed from: com.bumptech.glide.e.a.d */
/* loaded from: classes.dex */
public abstract class ImageViewTarget<Z> extends ViewTarget<ImageView, Z> implements AbstractC2705d.AbstractC2706a {

    /* renamed from: b */
    private Animatable f13537b;

    /* renamed from: a */
    protected abstract void mo11357a(Z z);

    public ImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Override // com.bumptech.glide.p237e.p239b.AbstractC2705d.AbstractC2706a
    /* renamed from: b */
    public Drawable mo11326b() {
        return ((ImageView) this.f13542a).getDrawable();
    }

    @Override // com.bumptech.glide.p237e.p239b.AbstractC2705d.AbstractC2706a
    /* renamed from: e */
    public void mo11325e(Drawable drawable) {
        ((ImageView) this.f13542a).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.p237e.p238a.ViewTarget, com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
    /* renamed from: b */
    public void mo11318b(Drawable drawable) {
        super.mo11318b(drawable);
        m11356b((ImageViewTarget<Z>) null);
        mo11325e(drawable);
    }

    @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
    /* renamed from: c */
    public void mo3929c(Drawable drawable) {
        super.mo3929c(drawable);
        m11356b((ImageViewTarget<Z>) null);
        mo11325e(drawable);
    }

    @Override // com.bumptech.glide.p237e.p238a.ViewTarget, com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public void mo11322a(Drawable drawable) {
        super.mo11322a(drawable);
        Animatable animatable = this.f13537b;
        if (animatable != null) {
            animatable.stop();
        }
        m11356b((ImageViewTarget<Z>) null);
        mo11325e(drawable);
    }

    @Override // com.bumptech.glide.p237e.p238a.Target
    /* renamed from: a */
    public void mo3930a(Z z, AbstractC2705d<? super Z> dVar) {
        if (dVar == null || !dVar.mo11327a(z, this)) {
            m11356b((ImageViewTarget<Z>) z);
        } else {
            m11355c((ImageViewTarget<Z>) z);
        }
    }

    @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: c */
    public void mo10409c() {
        Animatable animatable = this.f13537b;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.manager.LifecycleListener
    /* renamed from: d */
    public void mo10408d() {
        Animatable animatable = this.f13537b;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: b */
    private void m11356b(Z z) {
        mo11357a((ImageViewTarget<Z>) z);
        m11355c((ImageViewTarget<Z>) z);
    }

    /* renamed from: c */
    private void m11355c(Z z) {
        if (z instanceof Animatable) {
            this.f13537b = (Animatable) z;
            this.f13537b.start();
            return;
        }
        this.f13537b = null;
    }
}
