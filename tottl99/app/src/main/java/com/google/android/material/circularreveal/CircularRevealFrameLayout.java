package com.google.android.material.circularreveal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.material.circularreveal.AbstractC4730c;

/* loaded from: classes.dex */
public class CircularRevealFrameLayout extends FrameLayout implements AbstractC4730c {

    /* renamed from: a */
    private final C4728b f18456a;

    public CircularRevealFrameLayout(Context context) {
        this(context, null);
    }

    public CircularRevealFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18456a = new C4728b(this);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: a */
    public void mo16992a() {
        this.f18456a.mo17015a();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: b */
    public void mo16993b() {
        this.f18456a.mo17016b();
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
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        C4728b c4728b = this.f18456a;
        if (c4728b != null) {
            c4728b.mo17017c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    /* renamed from: getCircularRevealOverlayDrawable */
    public Drawable m32964x102e506c() {
        return this.f18456a.mo17018e();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public int getCircularRevealScrimColor() {
        return this.f18456a.mo17019f();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public AbstractC4730c.C4735e getRevealInfo() {
        return this.f18456a.mo17020h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C4728b c4728b = this.f18456a;
        return c4728b != null ? c4728b.mo17021j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: setCircularRevealOverlayDrawable */
    public void mo32958x72714ee0(Drawable drawable) {
        this.f18456a.mo17022k(drawable);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public void setCircularRevealScrimColor(int i) {
        this.f18456a.mo17023l(i);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public void setRevealInfo(AbstractC4730c.C4735e c4735e) {
        this.f18456a.mo17024m(c4735e);
    }
}
