package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.circularreveal.AbstractC4752c;
import com.google.android.material.circularreveal.C4750b;

/* renamed from: com.google.android.material.circularreveal.coordinatorlayout.CircularRevealCoordinatorLayout */
/* loaded from: classes.dex */
public class C4758x1428106e extends CoordinatorLayout implements AbstractC4752c {

    /* renamed from: z */
    private final C4750b f18492z;

    public C4758x1428106e(Context context) {
        this(context, null);
    }

    public C4758x1428106e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f18492z = new C4750b(this);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    /* renamed from: a */
    public void mo9814a() {
        this.f18492z.m9839a();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    /* renamed from: b */
    public void mo9813b() {
        this.f18492z.m9838b();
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
    public void draw(Canvas canvas) {
        C4750b c4750b = this.f18492z;
        if (c4750b != null) {
            c4750b.m9837c(canvas);
        } else {
            super.draw(canvas);
        }
    }

    /* renamed from: getCircularRevealOverlayDrawable */
    public Drawable m9810x102e506c() {
        return this.f18492z.m9835e();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public int getCircularRevealScrimColor() {
        return this.f18492z.m9834f();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public AbstractC4752c.C4757e getRevealInfo() {
        return this.f18492z.m9832h();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        C4750b c4750b = this.f18492z;
        return c4750b != null ? c4750b.m9830j() : super.isOpaque();
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    /* renamed from: setCircularRevealOverlayDrawable */
    public void mo9809x72714ee0(Drawable drawable) {
        this.f18492z.m9829k(drawable);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public void setCircularRevealScrimColor(int i) {
        this.f18492z.m9828l(i);
    }

    @Override // com.google.android.material.circularreveal.AbstractC4752c
    public void setRevealInfo(AbstractC4752c.C4757e c4757e) {
        this.f18492z.m9827m(c4757e);
    }
}
