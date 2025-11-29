package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.AbstractC4730c;
import com.google.android.material.circularreveal.C4728b;

/* renamed from: com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout */
/* loaded from: classes.dex */
public class C7856x1428106e extends CoordinatorLayout implements AbstractC4730c {

    /* renamed from: z */
    private final C4728b f18479z;

    public C7856x1428106e(Context context) {
        this(context, null);
    }

    public C7856x1428106e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18479z = new C4728b(this);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: a */
    public void mo16992a() {
        this.f18479z.mo17015a();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: b */
    public void mo16993b() {
        this.f18479z.mo17016b();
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
        C4728b c4728b = this.f18479z;
        if (c4728b != null) {
            c4728b.mo17017c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    /* renamed from: getCircularRevealOverlayDrawable */
    public Drawable m32959x102e506c() {
        return this.f18479z.mo17018e();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public int getCircularRevealScrimColor() {
        return this.f18479z.mo17019f();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public AbstractC4730c.C4735e getRevealInfo() {
        return this.f18479z.mo17020h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C4728b c4728b = this.f18479z;
        return c4728b != null ? c4728b.mo17021j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    /* renamed from: setCircularRevealOverlayDrawable */
    public void mo32958x72714ee0(Drawable drawable) {
        this.f18479z.mo17022k(drawable);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public void setCircularRevealScrimColor(int i) {
        this.f18479z.mo17023l(i);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4730c
    public void setRevealInfo(AbstractC4730c.C4735e c4735e) {
        this.f18479z.mo17024m(c4735e);
    }
}
