package com.bumptech.glide.p296r.p297j;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.p296r.p298k.AbstractC4008d;

/* renamed from: com.bumptech.glide.r.j.e */
/* loaded from: classes.dex */
public abstract class AbstractC3994e<Z> extends AbstractC4000j<ImageView, Z> implements AbstractC4008d.AbstractC4009a {

    /* renamed from: h */
    private Animatable f15093h;

    public AbstractC3994e(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: q */
    private void m13951q(Z z) {
        if (!(z instanceof Animatable)) {
            this.f15093h = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.f15093h = animatable;
        animatable.start();
    }

    /* renamed from: s */
    private void m13949s(Z z) {
        mo13950r(z);
        m13951q(z);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3990a, com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: a */
    public void mo13953a() {
        Animatable animatable = this.f15093h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3990a, com.bumptech.glide.manager.AbstractC3941m
    /* renamed from: b */
    public void mo13952b() {
        Animatable animatable = this.f15093h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: d */
    public void mo13944d(Z z, AbstractC4008d<? super Z> abstractC4008d) {
        if (abstractC4008d == null || !abstractC4008d.mo13916a(z, this)) {
            m13949s(z);
        } else {
            m13951q(z);
        }
    }

    @Override // com.bumptech.glide.p296r.p298k.AbstractC4008d.AbstractC4009a
    /* renamed from: f */
    public void mo13915f(Drawable drawable) {
        ((ImageView) this.f15098c).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC3990a, com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: g */
    public void mo13943g(Drawable drawable) {
        super.mo13943g(drawable);
        m13949s(null);
        mo13915f(drawable);
    }

    @Override // com.bumptech.glide.p296r.p298k.AbstractC4008d.AbstractC4009a
    /* renamed from: h */
    public Drawable mo13914h() {
        return ((ImageView) this.f15098c).getDrawable();
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC4000j, com.bumptech.glide.p296r.p297j.AbstractC3990a, com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: i */
    public void mo13940i(Drawable drawable) {
        super.mo13940i(drawable);
        m13949s(null);
        mo13915f(drawable);
    }

    @Override // com.bumptech.glide.p296r.p297j.AbstractC4000j, com.bumptech.glide.p296r.p297j.AbstractC3990a, com.bumptech.glide.p296r.p297j.AbstractC3999i
    /* renamed from: k */
    public void mo13938k(Drawable drawable) {
        super.mo13938k(drawable);
        Animatable animatable = this.f15093h;
        if (animatable != null) {
            animatable.stop();
        }
        m13949s(null);
        mo13915f(drawable);
    }

    /* renamed from: r */
    protected abstract void mo13950r(Z z);
}
