package com.google.android.material.circularreveal.coordinatorlayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Objects;
import tencent.p155e8.CircularRevealHelper;
import tencent.p155e8.CircularRevealWidget;

/* loaded from: classes.dex */
public class CircularRevealCoordinatorLayout extends CoordinatorLayout implements CircularRevealWidget {

    /* renamed from: z */
    public final CircularRevealHelper f2186z;

    public CircularRevealCoordinatorLayout(Context context) {
        this(context, null);
    }

    @Override // tencent.p155e8.CircularRevealWidget
    /* renamed from: a */
    public void mo8893a() {
        Objects.requireNonNull(this.f2186z);
    }

    @Override // tencent.p155e8.CircularRevealHelper.AbstractC1726a
    /* renamed from: b */
    public void mo8895b(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // tencent.p155e8.CircularRevealWidget
    /* renamed from: d */
    public void mo8892d() {
        Objects.requireNonNull(this.f2186z);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        CircularRevealHelper bVar = this.f2186z;
        if (bVar != null) {
            bVar.m8903a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // tencent.p155e8.CircularRevealHelper.AbstractC1726a
    /* renamed from: e */
    public boolean mo8894e() {
        return super.isOpaque();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f2186z.f8440g;
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public int getCircularRevealScrimColor() {
        return this.f2186z.m8902b();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public CircularRevealWidget.C1731e getRevealInfo() {
        return this.f2186z.m8900d();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        CircularRevealHelper bVar = this.f2186z;
        if (bVar != null) {
            return bVar.m8899e();
        }
        return super.isOpaque();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        CircularRevealHelper bVar = this.f2186z;
        bVar.f8440g = drawable;
        bVar.f8435b.invalidate();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setCircularRevealScrimColor(int i) {
        CircularRevealHelper bVar = this.f2186z;
        bVar.f8438e.setColor(i);
        bVar.f8435b.invalidate();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setRevealInfo(CircularRevealWidget.C1731e eVar) {
        this.f2186z.m8898f(eVar);
    }

    public CircularRevealCoordinatorLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2186z = new CircularRevealHelper(this);
    }
}
