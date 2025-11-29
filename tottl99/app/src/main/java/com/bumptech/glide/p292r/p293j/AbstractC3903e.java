package com.bumptech.glide.p292r.p293j;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.p292r.p294k.AbstractC3917d;

/* renamed from: com.bumptech.glide.r.j.e */
/* loaded from: classes.dex */
public abstract class AbstractC3903e<Z> extends AbstractC3909j<ImageView, Z> implements AbstractC3917d.AbstractC3918a {

    /* renamed from: h */
    private Animatable f14914h;

    public AbstractC3903e(ImageView imageView) {
        super(imageView);
    }

    /* renamed from: q */
    private void m17340q(Z z) {
        if (!(z instanceof Animatable)) {
            this.f14914h = null;
            return;
        }
        Animatable animatable = (Animatable) z;
        this.f14914h = animatable;
        animatable.start();
    }

    /* renamed from: s */
    private void m17341s(Z z) {
        mo13677r(z);
        m17340q(z);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3899a, com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: a */
    public void mo12913a() {
        Animatable animatable = this.f14914h;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3899a, com.bumptech.glide.manager.AbstractC3850m
    /* renamed from: b */
    public void mo12914b() {
        Animatable animatable = this.f14914h;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: d */
    public void mo12861d(Z z, AbstractC3917d<? super Z> abstractC3917d) {
        if (abstractC3917d == null || !abstractC3917d.mo13697a(z, this)) {
            m17341s(z);
        } else {
            m17340q(z);
        }
    }

    @Override // com.bumptech.glide.p292r.p294k.AbstractC3917d.AbstractC3918a
    /* renamed from: f */
    public void mo13684f(Drawable drawable) {
        ((ImageView) this.f14919c).setImageDrawable(drawable);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3899a, com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: g */
    public void mo13675g(Drawable drawable) {
        super.mo13675g(drawable);
        m17341s(null);
        mo13684f(drawable);
    }

    @Override // com.bumptech.glide.p292r.p294k.AbstractC3917d.AbstractC3918a
    /* renamed from: h */
    public Drawable mo13685h() {
        return ((ImageView) this.f14919c).getDrawable();
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3909j, com.bumptech.glide.p292r.p293j.AbstractC3899a, com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: i */
    public void mo13676i(Drawable drawable) {
        super.mo13676i(drawable);
        m17341s(null);
        mo13684f(drawable);
    }

    @Override // com.bumptech.glide.p292r.p293j.AbstractC3909j, com.bumptech.glide.p292r.p293j.AbstractC3899a, com.bumptech.glide.p292r.p293j.AbstractC3908i
    /* renamed from: k */
    public void mo12864k(Drawable drawable) {
        super.mo12864k(drawable);
        Animatable animatable = this.f14914h;
        if (animatable != null) {
            animatable.stop();
        }
        m17341s(null);
        mo13684f(drawable);
    }

    /* renamed from: r */
    protected abstract void mo13677r(Z z);
}
