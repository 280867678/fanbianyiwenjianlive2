package android.support.design.p017c.p018a;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.support.design.p017c.CircularRevealHelper;
import android.support.design.p017c.CircularRevealWidget;
import android.support.p036v7.widget.CardView;

/* renamed from: android.support.design.c.a.a */
/* loaded from: classes.dex */
public class CircularRevealCardView extends CardView implements CircularRevealWidget {

    /* renamed from: e */
    private final CircularRevealHelper f906e;

    @Override // android.support.design.p017c.CircularRevealWidget
    /* renamed from: a */
    public void mo25530a() {
        this.f906e.m25548a();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    /* renamed from: b */
    public void mo25529b() {
        this.f906e.m25543b();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public void setRevealInfo(CircularRevealWidget.C0124d dVar) {
        this.f906e.m25544a(dVar);
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public CircularRevealWidget.C0124d getRevealInfo() {
        return this.f906e.m25540c();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public void setCircularRevealScrimColor(int i) {
        this.f906e.m25547a(i);
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public int getCircularRevealScrimColor() {
        return this.f906e.m25539d();
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f906e.m25538e();
    }

    @Override // android.support.design.p017c.CircularRevealWidget
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f906e.m25545a(drawable);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        CircularRevealHelper cVar = this.f906e;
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
        CircularRevealHelper cVar = this.f906e;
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
