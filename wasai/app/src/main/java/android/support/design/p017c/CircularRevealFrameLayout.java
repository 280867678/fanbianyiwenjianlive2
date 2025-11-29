package android.support.design.p017c;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.design.p017c.CircularRevealWidget;
import android.widget.FrameLayout;

/* renamed from: android.support.design.c.b */
/* loaded from: classes.dex */
public class CircularRevealFrameLayout extends FrameLayout implements CircularRevealWidget {

    /* renamed from: a */
    private final CircularRevealHelper f907a;

    @Override // android.support.design.p017c.CircularRevealWidget
    /* renamed from: a */
    public void mo25530a() {
        this.f907a.m25548a();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    /* renamed from: b */
    public void mo25529b() {
        this.f907a.m25543b();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public CircularRevealWidget.C0124d getRevealInfo() {
        return this.f907a.m25540c();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public void setRevealInfo(CircularRevealWidget.C0124d dVar) {
        this.f907a.m25544a(dVar);
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public int getCircularRevealScrimColor() {
        return this.f907a.m25539d();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public void setCircularRevealScrimColor(int i) {
        this.f907a.m25547a(i);
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f907a.m25538e();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f907a.m25545a(drawable);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
        CircularRevealHelper cVar = this.f907a;
        if (cVar != null) {
            cVar.m25546a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // android.support.design.p017c.CircularRevealHelper.AbstractC0119a
    /* renamed from: a */
    public void mo25532a(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public boolean isOpaque() {
        CircularRevealHelper cVar = this.f907a;
        if (cVar != null) {
            return cVar.m25537f();
        }
        return super.isOpaque();
    }

    @Override // android.support.design.p017c.CircularRevealHelper.AbstractC0119a
    /* renamed from: c */
    public boolean mo25531c() {
        return super.isOpaque();
    }
}
