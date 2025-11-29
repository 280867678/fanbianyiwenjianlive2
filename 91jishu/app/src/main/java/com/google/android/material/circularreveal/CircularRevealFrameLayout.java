package com.google.android.material.circularreveal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.material.circularreveal.AbstractC4752c;

/* loaded from: classes.dex */
public class CircularRevealFrameLayout extends FrameLayout implements AbstractC4752c {

    /* renamed from: a */
    private final C4750b f18469a;

    public CircularRevealFrameLayout(Context context) {
        this(context, null);
    }

    public CircularRevealFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18469a = new C4750b(this);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    /* renamed from: a */
    public void mo9814a() {
        this.f18469a.m9839a();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    /* renamed from: b */
    public void mo9813b() {
        this.f18469a.m9838b();
    }

    @Override // com.google.android.material.circularreveal.C4750b.AbstractC4751a
    /* renamed from: c */
    public void mo9812c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.google.android.material.circularreveal.C4750b.AbstractC4751a
    /* renamed from: d */
    public boolean mo9811d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        C4750b c4750b = this.f18469a;
        if (c4750b != null) {
            c4750b.m9837c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    /* renamed from: getCircularRevealOverlayDrawable */
    public Drawable m9845x102e506c() {
        return this.f18469a.m9835e();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public int getCircularRevealScrimColor() {
        return this.f18469a.m9834f();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public AbstractC4752c.C4757e getRevealInfo() {
        return this.f18469a.m9832h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C4750b c4750b = this.f18469a;
        return c4750b != null ? c4750b.m9830j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    /* renamed from: setCircularRevealOverlayDrawable */
    public void mo9809x72714ee0(Drawable drawable) {
        this.f18469a.m9829k(drawable);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public void setCircularRevealScrimColor(int i) {
        this.f18469a.m9828l(i);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public void setRevealInfo(AbstractC4752c.C4757e c4757e) {
        this.f18469a.m9827m(c4757e);
    }
}
