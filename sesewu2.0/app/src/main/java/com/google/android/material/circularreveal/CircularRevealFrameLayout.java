package com.google.android.material.circularreveal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import java.util.Objects;
import tencent.p155e8.CircularRevealHelper;
import tencent.p155e8.CircularRevealWidget;

/* loaded from: classes.dex */
public class CircularRevealFrameLayout extends FrameLayout implements CircularRevealWidget {

    /* renamed from: a */
    public final CircularRevealHelper f2181a;

    public CircularRevealFrameLayout(Context context) {
        this(context, null);
    }

    @Override // tencent.p155e8.CircularRevealWidget
    /* renamed from: a */
    public void mo8893a() {
        Objects.requireNonNull(this.f2181a);
    }

    @Override // tencent.p155e8.CircularRevealHelper.AbstractC1726a
    /* renamed from: b */
    public void mo8895b(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // tencent.p155e8.CircularRevealWidget
    /* renamed from: d */
    public void mo8892d() {
        Objects.requireNonNull(this.f2181a);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        CircularRevealHelper bVar = this.f2181a;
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
        return this.f2181a.f8440g;
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public int getCircularRevealScrimColor() {
        return this.f2181a.m8902b();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public CircularRevealWidget.C1731e getRevealInfo() {
        return this.f2181a.m8900d();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        CircularRevealHelper bVar = this.f2181a;
        if (bVar != null) {
            return bVar.m8899e();
        }
        return super.isOpaque();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        CircularRevealHelper bVar = this.f2181a;
        bVar.f8440g = drawable;
        bVar.f8435b.invalidate();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setCircularRevealScrimColor(int i) {
        CircularRevealHelper bVar = this.f2181a;
        bVar.f8438e.setColor(i);
        bVar.f8435b.invalidate();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setRevealInfo(CircularRevealWidget.C1731e eVar) {
        this.f2181a.m8898f(eVar);
    }

    public CircularRevealFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2181a = new CircularRevealHelper(this);
    }
}
