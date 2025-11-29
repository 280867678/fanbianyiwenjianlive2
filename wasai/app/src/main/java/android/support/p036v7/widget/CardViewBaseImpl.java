package android.support.p036v7.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.support.p036v7.widget.RoundRectDrawableWithShadow;

/* renamed from: android.support.v7.widget.ad */
/* loaded from: classes.dex */
class CardViewBaseImpl implements CardViewImpl {

    /* renamed from: a */
    final RectF f3790a = new RectF();

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: g */
    public void mo22369g(CardViewDelegate aeVar) {
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22380a() {
        RoundRectDrawableWithShadow.f4039a = new RoundRectDrawableWithShadow.AbstractC0760a() { // from class: android.support.v7.widget.ad.1
            @Override // android.support.p036v7.widget.RoundRectDrawableWithShadow.AbstractC0760a
            /* renamed from: a */
            public void mo22098a(Canvas canvas, RectF rectF, float f, Paint paint) {
                float f2 = 2.0f * f;
                float width = (rectF.width() - f2) - 1.0f;
                float height = (rectF.height() - f2) - 1.0f;
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    CardViewBaseImpl.this.f3790a.set(f4, f4, f3, f3);
                    int save = canvas.save();
                    canvas.translate(rectF.left + f3, rectF.top + f3);
                    canvas.drawArc(CardViewBaseImpl.this.f3790a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f3790a, 180.0f, 90.0f, true, paint);
                    canvas.translate(height, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f3790a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f3790a, 180.0f, 90.0f, true, paint);
                    canvas.restoreToCount(save);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.top, (rectF.right - f3) + 1.0f, rectF.top + f3, paint);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.bottom - f3, (rectF.right - f3) + 1.0f, rectF.bottom, paint);
                }
                canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
            }
        };
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22377a(CardViewDelegate aeVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        RoundRectDrawableWithShadow a = m22390a(context, colorStateList, f, f2, f3);
        a.m22111a(aeVar.mo22383b());
        aeVar.mo22384a(a);
        m22389f(aeVar);
    }

    /* renamed from: a */
    private RoundRectDrawableWithShadow m22390a(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new RoundRectDrawableWithShadow(context.getResources(), colorStateList, f, f2, f3);
    }

    /* renamed from: f */
    public void m22389f(CardViewDelegate aeVar) {
        Rect rect = new Rect();
        m22388j(aeVar).m22112a(rect);
        aeVar.mo22386a((int) Math.ceil(mo22375b(aeVar)), (int) Math.ceil(mo22373c(aeVar)));
        aeVar.mo22385a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: h */
    public void mo22368h(CardViewDelegate aeVar) {
        m22388j(aeVar).m22111a(aeVar.mo22383b());
        m22389f(aeVar);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22376a(CardViewDelegate aeVar, ColorStateList colorStateList) {
        m22388j(aeVar).m22114a(colorStateList);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: i */
    public ColorStateList mo22367i(CardViewDelegate aeVar) {
        return m22388j(aeVar).m22100f();
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public void mo22378a(CardViewDelegate aeVar, float f) {
        m22388j(aeVar).m22117a(f);
        m22389f(aeVar);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: d */
    public float mo22371d(CardViewDelegate aeVar) {
        return m22388j(aeVar).m22118a();
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: c */
    public void mo22372c(CardViewDelegate aeVar, float f) {
        m22388j(aeVar).m22109b(f);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: e */
    public float mo22370e(CardViewDelegate aeVar) {
        return m22388j(aeVar).m22110b();
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: b */
    public void mo22374b(CardViewDelegate aeVar, float f) {
        m22388j(aeVar).m22104c(f);
        m22389f(aeVar);
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: a */
    public float mo22379a(CardViewDelegate aeVar) {
        return m22388j(aeVar).m22105c();
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: b */
    public float mo22375b(CardViewDelegate aeVar) {
        return m22388j(aeVar).m22103d();
    }

    @Override // android.support.p036v7.widget.CardViewImpl
    /* renamed from: c */
    public float mo22373c(CardViewDelegate aeVar) {
        return m22388j(aeVar).m22101e();
    }

    /* renamed from: j */
    private RoundRectDrawableWithShadow m22388j(CardViewDelegate aeVar) {
        return (RoundRectDrawableWithShadow) aeVar.mo22382c();
    }
}
