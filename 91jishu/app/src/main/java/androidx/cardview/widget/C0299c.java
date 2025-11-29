package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.cardview.widget.C0304g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.cardview.widget.c */
/* loaded from: classes.dex */
public class C0299c implements AbstractC0302e {

    /* renamed from: a */
    final RectF f1353a = new RectF();

    /* renamed from: androidx.cardview.widget.c$a */
    /* loaded from: classes.dex */
    class C0300a implements C0304g.AbstractC0305a {
        C0300a() {
            C0299c.this = r1;
        }

        @Override // androidx.cardview.widget.C0304g.AbstractC0305a
        /* renamed from: a */
        public void mo25380a(Canvas canvas, RectF rectF, float f, Paint paint) {
            float f2 = 2.0f * f;
            float width = (rectF.width() - f2) - 1.0f;
            float height = (rectF.height() - f2) - 1.0f;
            if (f >= 1.0f) {
                float f3 = f + 0.5f;
                float f4 = -f3;
                C0299c.this.f1353a.set(f4, f4, f3, f3);
                int save = canvas.save();
                canvas.translate(rectF.left + f3, rectF.top + f3);
                canvas.drawArc(C0299c.this.f1353a, 180.0f, 90.0f, true, paint);
                canvas.translate(width, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C0299c.this.f1353a, 180.0f, 90.0f, true, paint);
                canvas.translate(height, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C0299c.this.f1353a, 180.0f, 90.0f, true, paint);
                canvas.translate(width, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C0299c.this.f1353a, 180.0f, 90.0f, true, paint);
                canvas.restoreToCount(save);
                float f5 = rectF.top;
                canvas.drawRect((rectF.left + f3) - 1.0f, f5, (rectF.right - f3) + 1.0f, f5 + f3, paint);
                float f6 = rectF.bottom;
                canvas.drawRect((rectF.left + f3) - 1.0f, f6 - f3, (rectF.right - f3) + 1.0f, f6, paint);
            }
            canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
        }
    }

    /* renamed from: p */
    private C0304g m25433p(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new C0304g(context.getResources(), colorStateList, f, f2, f3);
    }

    /* renamed from: q */
    private C0304g m25432q(AbstractC0301d abstractC0301d) {
        return (C0304g) abstractC0301d.mo25426f();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: a */
    public void mo25424a(AbstractC0301d abstractC0301d, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C0304g m25433p = m25433p(context, colorStateList, f, f2, f3);
        m25433p.m25388m(abstractC0301d.mo25428d());
        abstractC0301d.mo25429c(m25433p);
        mo25416i(abstractC0301d);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: b */
    public void mo25423b(AbstractC0301d abstractC0301d, float f) {
        m25432q(abstractC0301d).m25385p(f);
        mo25416i(abstractC0301d);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: c */
    public float mo25422c(AbstractC0301d abstractC0301d) {
        return m25432q(abstractC0301d).m25389l();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: d */
    public float mo25421d(AbstractC0301d abstractC0301d) {
        return m25432q(abstractC0301d).m25394g();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: e */
    public void mo25420e(AbstractC0301d abstractC0301d) {
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: f */
    public void mo25419f(AbstractC0301d abstractC0301d, float f) {
        m25432q(abstractC0301d).m25383r(f);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: g */
    public float mo25418g(AbstractC0301d abstractC0301d) {
        return m25432q(abstractC0301d).m25392i();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: h */
    public ColorStateList mo25417h(AbstractC0301d abstractC0301d) {
        return m25432q(abstractC0301d).m25395f();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: i */
    public void mo25416i(AbstractC0301d abstractC0301d) {
        Rect rect = new Rect();
        m25432q(abstractC0301d).m25393h(rect);
        abstractC0301d.mo25430b((int) Math.ceil(mo25413l(abstractC0301d)), (int) Math.ceil(mo25414k(abstractC0301d)));
        abstractC0301d.mo25431a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: j */
    public void mo25415j() {
        C0304g.f1367b = new C0300a();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: k */
    public float mo25414k(AbstractC0301d abstractC0301d) {
        return m25432q(abstractC0301d).m25391j();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: l */
    public float mo25413l(AbstractC0301d abstractC0301d) {
        return m25432q(abstractC0301d).m25390k();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: m */
    public void mo25412m(AbstractC0301d abstractC0301d) {
        m25432q(abstractC0301d).m25388m(abstractC0301d.mo25428d());
        mo25416i(abstractC0301d);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: n */
    public void mo25411n(AbstractC0301d abstractC0301d, ColorStateList colorStateList) {
        m25432q(abstractC0301d).m25386o(colorStateList);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: o */
    public void mo25410o(AbstractC0301d abstractC0301d, float f) {
        m25432q(abstractC0301d).m25384q(f);
        mo25416i(abstractC0301d);
    }
}
