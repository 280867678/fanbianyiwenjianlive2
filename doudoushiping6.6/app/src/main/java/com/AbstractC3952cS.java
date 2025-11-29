package com;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import arm.kf;
import arm.mf;

/* compiled from: ۢۢۖۢۖۢۢۖۖۖۢۖۖۢۖۢۖۢۢۢۢۖۖۖۖۢۖۢۢۢ */
/* renamed from: com.cS */
/* loaded from: classes6.dex */
public abstract class AbstractC3952cS<Z> extends kf<ImageView, Z> {

    /* renamed from: d */
    public Animatable f11634d;

    public AbstractC3952cS(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: a */
    public void m57213a() {
        Animatable animatable = this.f11634d;
        if (animatable != null) {
            animatable.start();
        }
    }

    /* renamed from: a */
    public void m57212a(Drawable drawable) {
        this.f11633b.m44084a();
        Animatable animatable = this.f11634d;
        if (animatable != null) {
            animatable.stop();
        }
        m57207b((AbstractC3952cS<Z>) null);
        ((ImageView) this.f11632a).setImageDrawable(drawable);
    }

    /* renamed from: a */
    public abstract void m57211a(Z z);

    /* renamed from: a */
    public void m57210a(Z z, mf<? super Z> mfVar) {
        m57207b((AbstractC3952cS<Z>) z);
    }

    /* renamed from: b */
    public void m57209b() {
        Animatable animatable = this.f11634d;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: b */
    public void m57208b(Drawable drawable) {
        m57207b((AbstractC3952cS<Z>) null);
        ((ImageView) this.f11632a).setImageDrawable(drawable);
    }

    /* renamed from: c */
    public void m57206c(Drawable drawable) {
        m57207b((AbstractC3952cS<Z>) null);
        ((ImageView) this.f11632a).setImageDrawable(drawable);
    }

    /* renamed from: b */
    public final void m57207b(Z z) {
        m57211a((AbstractC3952cS<Z>) z);
        if (z instanceof Animatable) {
            Animatable animatable = (Animatable) z;
            this.f11634d = animatable;
            animatable.start();
            return;
        }
        this.f11634d = null;
    }
}
