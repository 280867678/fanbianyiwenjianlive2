package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.annotation.Nullable;

/* loaded from: classes.dex */
public class CardViewApi21Impl implements CardViewImpl {
    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41531a() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41528a(CardViewDelegate cardViewDelegate, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        cardViewDelegate.mo41535a(new RoundRectDrawable(colorStateList, f));
        View d = cardViewDelegate.mo41532d();
        d.setClipToOutline(true);
        d.setElevation(f2);
        mo41523c(cardViewDelegate, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public float mo41526b(CardViewDelegate cardViewDelegate) {
        return m41541j(cardViewDelegate).m41510b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public void mo41523c(CardViewDelegate cardViewDelegate, float f) {
        m41541j(cardViewDelegate).m41514a(f, cardViewDelegate.mo41538a(), cardViewDelegate.mo41533c());
        mo41518h(cardViewDelegate);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: d */
    public float mo41522d(CardViewDelegate cardViewDelegate) {
        return mo41530a(cardViewDelegate) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: e */
    public void mo41521e(CardViewDelegate cardViewDelegate) {
        mo41523c(cardViewDelegate, mo41526b(cardViewDelegate));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: f */
    public float mo41520f(CardViewDelegate cardViewDelegate) {
        return cardViewDelegate.mo41532d().getElevation();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: g */
    public void mo41519g(CardViewDelegate cardViewDelegate) {
        mo41523c(cardViewDelegate, mo41526b(cardViewDelegate));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: h */
    public void mo41518h(CardViewDelegate cardViewDelegate) {
        if (!cardViewDelegate.mo41538a()) {
            cardViewDelegate.mo41536a(0, 0, 0, 0);
            return;
        }
        float b = mo41526b(cardViewDelegate);
        float a = mo41530a(cardViewDelegate);
        int ceil = (int) Math.ceil(RoundRectDrawableWithShadow.m41504a(b, a, cardViewDelegate.mo41533c()));
        int ceil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m41497b(b, a, cardViewDelegate.mo41533c()));
        cardViewDelegate.mo41536a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: i */
    public float mo41517i(CardViewDelegate cardViewDelegate) {
        return mo41530a(cardViewDelegate) * 2.0f;
    }

    /* renamed from: j */
    public final RoundRectDrawable m41541j(CardViewDelegate cardViewDelegate) {
        return (RoundRectDrawable) cardViewDelegate.mo41534b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public void mo41525b(CardViewDelegate cardViewDelegate, float f) {
        cardViewDelegate.mo41532d().setElevation(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public ColorStateList mo41524c(CardViewDelegate cardViewDelegate) {
        return m41541j(cardViewDelegate).m41516a();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41529a(CardViewDelegate cardViewDelegate, float f) {
        m41541j(cardViewDelegate).m41515a(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public float mo41530a(CardViewDelegate cardViewDelegate) {
        return m41541j(cardViewDelegate).m41508c();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo41527a(CardViewDelegate cardViewDelegate, @Nullable ColorStateList colorStateList) {
        m41541j(cardViewDelegate).m41509b(colorStateList);
    }
}
