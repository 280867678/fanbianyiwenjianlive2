package tencent.p023a3;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import tencent.p054b3.Transition;

/* renamed from: tencent.a3.e */
/* loaded from: classes.dex */
public abstract class ImageViewTarget<Z> extends ViewTarget<ImageView, Z> {

    /* renamed from: c */
    public Animatable f5324c;

    public ImageViewTarget(ImageView imageView) {
        super(imageView);
    }

    @Override // tencent.p023a3.Target
    /* renamed from: b */
    public void mo3137b(Z z, Transition<? super Z> bVar) {
        m9924m(z);
    }

    @Override // tencent.p023a3.BaseTarget, tencent.p023a3.Target
    /* renamed from: c */
    public void mo9923c(Drawable drawable) {
        m9924m(null);
        ((ImageView) this.f5325a).setImageDrawable(drawable);
    }

    @Override // tencent.p023a3.BaseTarget, tencent.p708w2.LifecycleListener
    /* renamed from: d */
    public void mo1905d() {
        Animatable animatable = this.f5324c;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // tencent.p023a3.ViewTarget, tencent.p023a3.Target
    /* renamed from: e */
    public void mo9921e(Drawable drawable) {
        m9924m(null);
        ((ImageView) this.f5325a).setImageDrawable(drawable);
    }

    @Override // tencent.p023a3.ViewTarget, tencent.p023a3.Target
    /* renamed from: g */
    public void mo3136g(Drawable drawable) {
        this.f5326b.m9917a();
        Animatable animatable = this.f5324c;
        if (animatable != null) {
            animatable.stop();
        }
        m9924m(null);
        ((ImageView) this.f5325a).setImageDrawable(drawable);
    }

    @Override // tencent.p023a3.BaseTarget, tencent.p708w2.LifecycleListener
    /* renamed from: i */
    public void mo1904i() {
        Animatable animatable = this.f5324c;
        if (animatable != null) {
            animatable.start();
        }
    }

    /* renamed from: l */
    public abstract void mo9925l(Z z);

    /* renamed from: m */
    public final void m9924m(Z z) {
        mo9925l(z);
        if (z instanceof Animatable) {
            Animatable animatable = (Animatable) z;
            this.f5324c = animatable;
            animatable.start();
            return;
        }
        this.f5324c = null;
    }
}
