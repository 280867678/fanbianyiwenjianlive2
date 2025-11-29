package com.google.android.material.circularreveal.cardview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.circularreveal.AbstractC4730c;
import com.google.android.material.circularreveal.C4728b;

/* loaded from: classes.dex */
public class CircularRevealCardView extends MaterialCardView implements AbstractC4730c {

    /* renamed from: s */
    private final C4728b f18478s;

    public CircularRevealCardView(Context context) {
        this(context, null);
    }

    public CircularRevealCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18478s = new C4728b(this);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: a */
    public void mo16992a() {
        this.f18478s.mo17015a();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: b */
    public void mo16993b() {
        this.f18478s.mo17016b();
    }

    @Override // com.google.android.material.circularreveal.C4728b.AbstractC4729a
    /* renamed from: c */
    public void mo16994c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.google.android.material.circularreveal.C4728b.AbstractC4729a
    /* renamed from: d */
    public boolean mo16995d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        C4728b c4728b = this.f18478s;
        if (c4728b != null) {
            c4728b.mo17017c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    /* renamed from: getCircularRevealOverlayDrawable */
    public Drawable m32960x102e506c() {
        return this.f18478s.mo17018e();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public int getCircularRevealScrimColor() {
        return this.f18478s.mo17019f();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public AbstractC4730c.C4735e getRevealInfo() {
        return this.f18478s.mo17020h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C4728b c4728b = this.f18478s;
        return c4728b != null ? c4728b.mo17021j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: setCircularRevealOverlayDrawable */
    public void mo32958x72714ee0(Drawable drawable) {
        this.f18478s.mo17022k(drawable);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public void setCircularRevealScrimColor(int i) {
        this.f18478s.mo17023l(i);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public void setRevealInfo(AbstractC4730c.C4735e c4735e) {
        this.f18478s.mo17024m(c4735e);
    }
}
