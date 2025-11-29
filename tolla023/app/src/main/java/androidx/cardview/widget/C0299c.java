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
        public void mo26415a(Canvas canvas, RectF rectF, float f, Paint paint) {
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
    private C0304g m26468p(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new C0304g(context.getResources(), colorStateList, f, f2, f3);
    }

    /* renamed from: q */
    private C0304g m26467q(AbstractC0301d abstractC0301d) {
        return (C0304g) abstractC0301d.mo26461f();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: a */
    public void mo26459a(AbstractC0301d abstractC0301d, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C0304g m26468p = m26468p(context, colorStateList, f, f2, f3);
        m26468p.m26423m(abstractC0301d.mo26463d());
        abstractC0301d.mo26464c(m26468p);
        mo26451i(abstractC0301d);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: b */
    public void mo26458b(AbstractC0301d abstractC0301d, float f) {
        m26467q(abstractC0301d).m26420p(f);
        mo26451i(abstractC0301d);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: c */
    public float mo26457c(AbstractC0301d abstractC0301d) {
        return m26467q(abstractC0301d).m26424l();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: d */
    public float mo26456d(AbstractC0301d abstractC0301d) {
        return m26467q(abstractC0301d).m26429g();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: e */
    public void mo26455e(AbstractC0301d abstractC0301d) {
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: f */
    public void mo26454f(AbstractC0301d abstractC0301d, float f) {
        m26467q(abstractC0301d).m26418r(f);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: g */
    public float mo26453g(AbstractC0301d abstractC0301d) {
        return m26467q(abstractC0301d).m26427i();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: h */
    public ColorStateList mo26452h(AbstractC0301d abstractC0301d) {
        return m26467q(abstractC0301d).m26430f();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: i */
    public void mo26451i(AbstractC0301d abstractC0301d) {
        Rect rect = new Rect();
        m26467q(abstractC0301d).m26428h(rect);
        abstractC0301d.mo26465b((int) Math.ceil(mo26448l(abstractC0301d)), (int) Math.ceil(mo26449k(abstractC0301d)));
        abstractC0301d.mo26466a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: j */
    public void mo26450j() {
        C0304g.f1367b = new C0300a();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: k */
    public float mo26449k(AbstractC0301d abstractC0301d) {
        return m26467q(abstractC0301d).m26426j();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: l */
    public float mo26448l(AbstractC0301d abstractC0301d) {
        return m26467q(abstractC0301d).m26425k();
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: m */
    public void mo26447m(AbstractC0301d abstractC0301d) {
        m26467q(abstractC0301d).m26423m(abstractC0301d.mo26463d());
        mo26451i(abstractC0301d);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: n */
    public void mo26446n(AbstractC0301d abstractC0301d, ColorStateList colorStateList) {
        m26467q(abstractC0301d).m26421o(colorStateList);
    }

    @Override // androidx.cardview.widget.AbstractC0302e
    /* renamed from: o */
    public void mo26445o(AbstractC0301d abstractC0301d, float f) {
        m26467q(abstractC0301d).m26419q(f);
        mo26451i(abstractC0301d);
    }
}
