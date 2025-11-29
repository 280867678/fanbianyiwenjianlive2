package com.google.android.material.circularreveal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.google.android.material.circularreveal.AbstractC4825c;

/* loaded from: classes.dex */
public class CircularRevealFrameLayout extends FrameLayout implements AbstractC4825c {

    /* renamed from: a */
    private final C4823b f18642a;

    public CircularRevealFrameLayout(Context context) {
        this(context, null);
    }

    public CircularRevealFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18642a = new C4823b(this);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    /* renamed from: a */
    public void mo10724a() {
        this.f18642a.m10749a();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    /* renamed from: b */
    public void mo10723b() {
        this.f18642a.m10748b();
    }

    @Override // com.google.android.material.circularreveal.C4823b.AbstractC4824a
    /* renamed from: c */
    public void mo10722c(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.google.android.material.circularreveal.C4823b.AbstractC4824a
    /* renamed from: d */
    public boolean mo10721d() {
        return super.isOpaque();
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        C4823b c4823b = this.f18642a;
        if (c4823b != null) {
            c4823b.m10747c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    /* renamed from: getCircularRevealOverlayDrawable */
    public Drawable m10755x102e506c() {
        return this.f18642a.m10745e();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public int getCircularRevealScrimColor() {
        return this.f18642a.m10744f();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public AbstractC4825c.C4830e getRevealInfo() {
        return this.f18642a.m10742h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C4823b c4823b = this.f18642a;
        return c4823b != null ? c4823b.m10740j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    /* renamed from: setCircularRevealOverlayDrawable */
    public void mo10719x72714ee0(Drawable drawable) {
        this.f18642a.m10739k(drawable);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public void setCircularRevealScrimColor(int i) {
        this.f18642a.m10738l(i);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4825c
    public void setRevealInfo(AbstractC4825c.C4830e c4830e) {
        this.f18642a.m10737m(c4830e);
    }
}
