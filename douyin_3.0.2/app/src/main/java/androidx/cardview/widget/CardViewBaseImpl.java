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
    final RectF f1879a = new RectF();

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: g */
    public void mo37197g(CardViewDelegate dVar) {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo37209a() {
        RoundRectDrawableWithShadow.f1892a = new RoundRectDrawableWithShadow.AbstractC0300a() { // from class: androidx.cardview.widget.c.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.AbstractC0300a
            /* renamed from: a */
            public void mo37165a(Canvas canvas, RectF rectF, float f, Paint paint) {
                float f2 = 2.0f * f;
                float width = (rectF.width() - f2) - 1.0f;
                float height = (rectF.height() - f2) - 1.0f;
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    CardViewBaseImpl.this.f1879a.set(f4, f4, f3, f3);
                    int save = canvas.save();
                    canvas.translate(rectF.left + f3, rectF.top + f3);
                    canvas.drawArc(CardViewBaseImpl.this.f1879a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1879a, 180.0f, 90.0f, true, paint);
                    canvas.translate(height, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1879a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1879a, 180.0f, 90.0f, true, paint);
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
    public void mo37206a(CardViewDelegate dVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        RoundRectDrawableWithShadow a = m37218a(context, colorStateList, f, f2, f3);
        a.m37178a(dVar.mo37212b());
        dVar.mo37213a(a);
        mo37198f(dVar);
    }

    /* renamed from: a */
    private RoundRectDrawableWithShadow m37218a(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new RoundRectDrawableWithShadow(context.getResources(), colorStateList, f, f2, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: f */
    public void mo37198f(CardViewDelegate dVar) {
        Rect rect = new Rect();
        m37217j(dVar).m37179a(rect);
        dVar.mo37215a((int) Math.ceil(mo37204b(dVar)), (int) Math.ceil(mo37202c(dVar)));
        dVar.mo37214a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: h */
    public void mo37196h(CardViewDelegate dVar) {
        m37217j(dVar).m37178a(dVar.mo37212b());
        mo37198f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo37205a(CardViewDelegate dVar, @Nullable ColorStateList colorStateList) {
        m37217j(dVar).m37181a(colorStateList);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: i */
    public ColorStateList mo37195i(CardViewDelegate dVar) {
        return m37217j(dVar).m37167f();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo37207a(CardViewDelegate dVar, float f) {
        m37217j(dVar).m37184a(f);
        mo37198f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: d */
    public float mo37200d(CardViewDelegate dVar) {
        return m37217j(dVar).m37185a();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public void mo37201c(CardViewDelegate dVar, float f) {
        m37217j(dVar).m37176b(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: e */
    public float mo37199e(CardViewDelegate dVar) {
        return m37217j(dVar).m37177b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public void mo37203b(CardViewDelegate dVar, float f) {
        m37217j(dVar).m37171c(f);
        mo37198f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public float mo37208a(CardViewDelegate dVar) {
        return m37217j(dVar).m37172c();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public float mo37204b(CardViewDelegate dVar) {
        return m37217j(dVar).m37170d();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public float mo37202c(CardViewDelegate dVar) {
        return m37217j(dVar).m37168e();
    }

    /* renamed from: j */
    private RoundRectDrawableWithShadow m37217j(CardViewDelegate dVar) {
        return (RoundRectDrawableWithShadow) dVar.mo37211c();
    }
}
