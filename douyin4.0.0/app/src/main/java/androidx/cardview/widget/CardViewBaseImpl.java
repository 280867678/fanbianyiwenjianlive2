package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.cardview.widget.RoundRectDrawableWithShadow;

/* renamed from: androidx.cardview.widget.c */
/* loaded from: classes.dex */
class CardViewBaseImpl implements CardViewImpl {

    /* renamed from: a */
    final RectF f1871a = new RectF();

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: g */
    public void mo42119g(CardViewDelegate dVar) {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42131a() {
        RoundRectDrawableWithShadow.f1884a = new RoundRectDrawableWithShadow.AbstractC0305a() { // from class: androidx.cardview.widget.c.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.AbstractC0305a
            /* renamed from: a */
            public void mo42087a(Canvas canvas, RectF rectF, float f, Paint paint) {
                float f2 = 2.0f * f;
                float width = (rectF.width() - f2) - 1.0f;
                float height = (rectF.height() - f2) - 1.0f;
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    CardViewBaseImpl.this.f1871a.set(f4, f4, f3, f3);
                    int save = canvas.save();
                    canvas.translate(rectF.left + f3, rectF.top + f3);
                    canvas.drawArc(CardViewBaseImpl.this.f1871a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1871a, 180.0f, 90.0f, true, paint);
                    canvas.translate(height, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1871a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1871a, 180.0f, 90.0f, true, paint);
                    canvas.restoreToCount(save);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.top, (rectF.right - f3) + 1.0f, rectF.top + f3, paint);
                    canvas.drawRect((rectF.left + f3) - 1.0f, rectF.bottom - f3, (rectF.right - f3) + 1.0f, rectF.bottom, paint);
                }
                canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
            }
        };
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42128a(CardViewDelegate dVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        RoundRectDrawableWithShadow a = m42140a(context, colorStateList, f, f2, f3);
        a.m42100a(dVar.mo42134b());
        dVar.mo42135a(a);
        mo42120f(dVar);
    }

    /* renamed from: a */
    private RoundRectDrawableWithShadow m42140a(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new RoundRectDrawableWithShadow(context.getResources(), colorStateList, f, f2, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: f */
    public void mo42120f(CardViewDelegate dVar) {
        Rect rect = new Rect();
        m42139j(dVar).m42101a(rect);
        dVar.mo42137a((int) Math.ceil(mo42126b(dVar)), (int) Math.ceil(mo42124c(dVar)));
        dVar.mo42136a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: h */
    public void mo42118h(CardViewDelegate dVar) {
        m42139j(dVar).m42100a(dVar.mo42134b());
        mo42120f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42127a(CardViewDelegate dVar, @Nullable ColorStateList colorStateList) {
        m42139j(dVar).m42103a(colorStateList);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: i */
    public ColorStateList mo42117i(CardViewDelegate dVar) {
        return m42139j(dVar).m42089f();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42129a(CardViewDelegate dVar, float f) {
        m42139j(dVar).m42106a(f);
        mo42120f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: d */
    public float mo42122d(CardViewDelegate dVar) {
        return m42139j(dVar).m42107a();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public void mo42123c(CardViewDelegate dVar, float f) {
        m42139j(dVar).m42098b(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: e */
    public float mo42121e(CardViewDelegate dVar) {
        return m42139j(dVar).m42099b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public void mo42125b(CardViewDelegate dVar, float f) {
        m42139j(dVar).m42093c(f);
        mo42120f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public float mo42130a(CardViewDelegate dVar) {
        return m42139j(dVar).m42094c();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public float mo42126b(CardViewDelegate dVar) {
        return m42139j(dVar).m42092d();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public float mo42124c(CardViewDelegate dVar) {
        return m42139j(dVar).m42090e();
    }

    /* renamed from: j */
    private RoundRectDrawableWithShadow m42139j(CardViewDelegate dVar) {
        return (RoundRectDrawableWithShadow) dVar.mo42133c();
    }
}
