package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import androidx.cardview.widget.RoundRectDrawableWithShadow;

/* loaded from: classes.dex */
public class CardViewBaseImpl implements CardViewImpl {

    /* renamed from: a */
    public final RectF f1492a = new RectF();

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41531a() {
        RoundRectDrawableWithShadow.f1505b = new RoundRectDrawableWithShadow.RoundRectHelper() { // from class: androidx.cardview.widget.CardViewBaseImpl.1
            @Override // androidx.cardview.widget.RoundRectDrawableWithShadow.RoundRectHelper
            /* renamed from: a */
            public void mo41487a(Canvas canvas, RectF rectF, float f, Paint paint) {
                float f2 = 2.0f * f;
                float width = (rectF.width() - f2) - 1.0f;
                float height = (rectF.height() - f2) - 1.0f;
                if (f >= 1.0f) {
                    float f3 = f + 0.5f;
                    float f4 = -f3;
                    CardViewBaseImpl.this.f1492a.set(f4, f4, f3, f3);
                    int save = canvas.save();
                    canvas.translate(rectF.left + f3, rectF.top + f3);
                    canvas.drawArc(CardViewBaseImpl.this.f1492a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1492a, 180.0f, 90.0f, true, paint);
                    canvas.translate(height, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1492a, 180.0f, 90.0f, true, paint);
                    canvas.translate(width, 0.0f);
                    canvas.rotate(90.0f);
                    canvas.drawArc(CardViewBaseImpl.this.f1492a, 180.0f, 90.0f, true, paint);
                    canvas.restoreToCount(save);
                    float f5 = rectF.top;
                    canvas.drawRect((rectF.left + f3) - 1.0f, f5, (rectF.right - f3) + 1.0f, f5 + f3, paint);
                    float f6 = rectF.bottom;
                    canvas.drawRect((rectF.left + f3) - 1.0f, f6 - f3, (rectF.right - f3) + 1.0f, f6, paint);
                }
                canvas.drawRect(rectF.left, rectF.top + f, rectF.right, rectF.bottom - f, paint);
            }
        };
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public void mo41525b(CardViewDelegate cardViewDelegate, float f) {
        m41539j(cardViewDelegate).m41493c(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public ColorStateList mo41524c(CardViewDelegate cardViewDelegate) {
        return m41539j(cardViewDelegate).m41499b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: d */
    public float mo41522d(CardViewDelegate cardViewDelegate) {
        return m41539j(cardViewDelegate).m41490e();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: e */
    public void mo41521e(CardViewDelegate cardViewDelegate) {
        m41539j(cardViewDelegate).m41500a(cardViewDelegate.mo41533c());
        mo41518h(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: f */
    public float mo41520f(CardViewDelegate cardViewDelegate) {
        return m41539j(cardViewDelegate).m41488g();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: g */
    public void mo41519g(CardViewDelegate cardViewDelegate) {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: h */
    public void mo41518h(CardViewDelegate cardViewDelegate) {
        Rect rect = new Rect();
        m41539j(cardViewDelegate).m41495b(rect);
        cardViewDelegate.mo41537a((int) Math.ceil(mo41517i(cardViewDelegate)), (int) Math.ceil(mo41522d(cardViewDelegate)));
        cardViewDelegate.mo41536a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: i */
    public float mo41517i(CardViewDelegate cardViewDelegate) {
        return m41539j(cardViewDelegate).m41489f();
    }

    /* renamed from: j */
    public final RoundRectDrawableWithShadow m41539j(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawableWithShadow) cardViewDelegate.mo41534b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41528a(CardViewDelegate cardViewDelegate, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        RoundRectDrawableWithShadow a = m41540a(context, colorStateList, f, f2, f3);
        a.m41500a(cardViewDelegate.mo41533c());
        cardViewDelegate.mo41535a(a);
        mo41518h(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public float mo41526b(CardViewDelegate cardViewDelegate) {
        return m41539j(cardViewDelegate).m41492d();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public void mo41523c(CardViewDelegate cardViewDelegate, float f) {
        m41539j(cardViewDelegate).m41498b(f);
        mo41518h(cardViewDelegate);
    }

    /* renamed from: a */
    public final RoundRectDrawableWithShadow m41540a(Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        return new RoundRectDrawableWithShadow(context.getResources(), colorStateList, f, f2, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41527a(CardViewDelegate cardViewDelegate, @Nullable ColorStateList colorStateList) {
        m41539j(cardViewDelegate).m41496b(colorStateList);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41529a(CardViewDelegate cardViewDelegate, float f) {
        m41539j(cardViewDelegate).m41506a(f);
        mo41518h(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public float mo41530a(CardViewDelegate cardViewDelegate) {
        return m41539j(cardViewDelegate).m41494c();
    }
}
