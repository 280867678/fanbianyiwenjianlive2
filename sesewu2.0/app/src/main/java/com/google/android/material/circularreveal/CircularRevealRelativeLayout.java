package com.google.android.material.circularreveal;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.RelativeLayout;
import java.util.Objects;
import tencent.p155e8.CircularRevealHelper;
import tencent.p155e8.CircularRevealWidget;

/* loaded from: classes.dex */
public class CircularRevealRelativeLayout extends RelativeLayout implements CircularRevealWidget {

    /* renamed from: a */
    public final CircularRevealHelper f2184a;

    public CircularRevealRelativeLayout(Context context) {
        this(context, null);
    }

    @Override // tencent.p155e8.CircularRevealWidget
    /* renamed from: a */
    public void mo8893a() {
        Objects.requireNonNull(this.f2184a);
    }

    @Override // tencent.p155e8.CircularRevealHelper.AbstractC1726a
    /* renamed from: b */
    public void mo8895b(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // tencent.p155e8.CircularRevealWidget
    /* renamed from: d */
    public void mo8892d() {
        Objects.requireNonNull(this.f2184a);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        CircularRevealHelper bVar = this.f2184a;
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
        return this.f2184a.f8440g;
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public int getCircularRevealScrimColor() {
        return this.f2184a.m8902b();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public CircularRevealWidget.C1731e getRevealInfo() {
        return this.f2184a.m8900d();
    }

    @Override // android.view.View
    public boolean isOpaque() {
        CircularRevealHelper bVar = this.f2184a;
        if (bVar != null) {
            return bVar.m8899e();
        }
        return super.isOpaque();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        CircularRevealHelper bVar = this.f2184a;
        bVar.f8440g = drawable;
        bVar.f8435b.invalidate();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setCircularRevealScrimColor(int i) {
        CircularRevealHelper bVar = this.f2184a;
        bVar.f8438e.setColor(i);
        bVar.f8435b.invalidate();
    }

    @Override // tencent.p155e8.CircularRevealWidget
    public void setRevealInfo(CircularRevealWidget.C1731e eVar) {
        this.f2184a.m8898f(eVar);
    }

    public CircularRevealRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2184a = new CircularRevealHelper(this);
    }
}
