package com.bumptech.glide.p291r.p292j;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.p291r.p293k.AbstractC3935d;

/* renamed from: com.bumptech.glide.r.j.e */
/* loaded from: classes.dex */
public abstract class AbstractC3921e<Z> extends AbstractC3927j<ImageView, Z> implements AbstractC3935d.AbstractC3936a {

    /* renamed from: h */
    private Animatable f14920h;

    public AbstractC3921e(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: q */
    private void m13040q(Z z) {
        if (!(z instanceof Animatable)) {
            this.f14920h = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.f14920h = animatable;
        animatable.start();
    }

    /* renamed from: s */
    private void m13038s(Z z) {
        mo13039r(z);
        m13040q(z);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3917a, com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: a */
    public void mo13042a() {
        Animatable animatable = this.f14920h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3917a, com.bumptech.glide.manager.AbstractC3868m
    /* renamed from: b */
    public void mo13041b() {
        Animatable animatable = this.f14920h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: d */
    public void mo13033d(Z z, AbstractC3935d<? super Z> abstractC3935d) {
        if (abstractC3935d == null || !abstractC3935d.mo13005a(z, this)) {
            m13038s(z);
        } else {
            m13040q(z);
        }
    }

    @Override // com.bumptech.glide.p291r.p293k.AbstractC3935d.AbstractC3936a
    /* renamed from: f */
    public void mo13004f(Drawable drawable) {
        ((ImageView) this.f14925c).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3917a, com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: g */
    public void mo13032g(Drawable drawable) {
        super.mo13032g(drawable);
        m13038s(null);
        mo13004f(drawable);
    }

    @Override // com.bumptech.glide.p291r.p293k.AbstractC3935d.AbstractC3936a
    /* renamed from: h */
    public Drawable mo13003h() {
        return ((ImageView) this.f14925c).getDrawable();
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3927j, com.bumptech.glide.p291r.p292j.AbstractC3917a, com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: i */
    public void mo13029i(Drawable drawable) {
        super.mo13029i(drawable);
        m13038s(null);
        mo13004f(drawable);
    }

    @Override // com.bumptech.glide.p291r.p292j.AbstractC3927j, com.bumptech.glide.p291r.p292j.AbstractC3917a, com.bumptech.glide.p291r.p292j.AbstractC3926i
    /* renamed from: k */
    public void mo13027k(Drawable drawable) {
        super.mo13027k(drawable);
        Animatable animatable = this.f14920h;
        if (animatable != null) {
            animatable.stop();
        }
        m13038s(null);
        mo13004f(drawable);
    }

    /* renamed from: r */
    protected abstract void mo13039r(Z z);
}
