package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.cardview.widget.C0293g;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.cardview.widget.c */
/* loaded from: classes.dex */
public class C0288c implements AbstractC0291e {

    /* renamed from: a */
    final RectF f1353a = new RectF();

    /* renamed from: androidx.cardview.widget.c$a */
    /* loaded from: classes.dex */
    class C0289a implements C0293g.AbstractC0294a {
        C0289a() {
            C0288c.this = r1;
        }

        @Override // androidx.cardview.widget.C0293g.AbstractC0294a
        /* renamed from: a */
        public void mo1981a(Canvas canvas, RectF rectF, float f, Paint paint) {
            float f2 = 2.0f * f;
            float width = (rectF.width() - f2) - 1.0f;
            float height = (rectF.height() - f2) - 1.0f;
            if (f >= 1.0f) {
                float f3 = f + 0.5f;
                float f4 = -f3;
                C0288c.this.f1353a.set(f4, f4, f3, f3);
                int save = canvas.save();
                canvas.translate(rectF.left + f3, rectF.top + f3);
                canvas.drawArc(C0288c.this.f1353a, 180.0f, 90.0f, true, paint);
                canvas.translate(width, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C0288c.this.f1353a, 180.0f, 90.0f, true, paint);
                canvas.translate(height, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C0288c.this.f1353a, 180.0f, 90.0f, true, paint);
                canvas.translate(width, 0.0f);
                canvas.rotate(90.0f);
                canvas.drawArc(C0288c.this.f1353a, 180.0f, 90.0f, true, paint);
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
    private C0293g m1539p(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new C0293g(context.getResources(), colorStateList, f, f2, f3);
    }

    /* renamed from: q */
    private C0293g m1540q(AbstractC0290d abstractC0290d) {
        return (C0293g) abstractC0290d.mo1978f();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: a */
    public void mo1982a(AbstractC0290d abstractC0290d, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C0293g m1539p = m1539p(context, colorStateList, f, f2, f3);
        m1539p.mo2023m(abstractC0290d.mo1976d());
        abstractC0290d.mo1975c(m1539p);
        mo1990i(abstractC0290d);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: b */
    public void mo1983b(AbstractC0290d abstractC0290d, float f) {
        m1540q(abstractC0290d).mo2027p(f);
        mo1990i(abstractC0290d);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: c */
    public float mo1984c(AbstractC0290d abstractC0290d) {
        return m1540q(abstractC0290d).mo2022l();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: d */
    public float mo1985d(AbstractC0290d abstractC0290d) {
        return m1540q(abstractC0290d).mo2014g();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: e */
    public void mo1986e(AbstractC0290d abstractC0290d) {
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: f */
    public void mo1987f(AbstractC0290d abstractC0290d, float f) {
        m1540q(abstractC0290d).mo2029r(f);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: g */
    public float mo1988g(AbstractC0290d abstractC0290d) {
        return m1540q(abstractC0290d).mo2018i();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: h */
    public ColorStateList mo1989h(AbstractC0290d abstractC0290d) {
        return m1540q(abstractC0290d).mo2013f();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: i */
    public void mo1990i(AbstractC0290d abstractC0290d) {
        Rect rect = new Rect();
        m1540q(abstractC0290d).mo2017h(rect);
        abstractC0290d.mo1974b((int) Math.ceil(mo1992l(abstractC0290d)), (int) Math.ceil(mo1991k(abstractC0290d)));
        abstractC0290d.mo1973a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: j */
    public void mo1980j() {
        C0293g.f1367b = new C0289a();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: k */
    public float mo1991k(AbstractC0290d abstractC0290d) {
        return m1540q(abstractC0290d).mo2020j();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: l */
    public float mo1992l(AbstractC0290d abstractC0290d) {
        return m1540q(abstractC0290d).mo2021k();
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: m */
    public void mo1993m(AbstractC0290d abstractC0290d) {
        m1540q(abstractC0290d).mo2023m(abstractC0290d.mo1976d());
        mo1990i(abstractC0290d);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: n */
    public void mo1994n(AbstractC0290d abstractC0290d, ColorStateList colorStateList) {
        m1540q(abstractC0290d).mo2024o(colorStateList);
    }

    @Override // androidx.cardview.widget.AbstractC0291e
    /* renamed from: o */
    public void mo1995o(AbstractC0290d abstractC0290d, float f) {
        m1540q(abstractC0290d).mo2028q(f);
        mo1990i(abstractC0290d);
    }
}
