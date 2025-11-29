package androidx.cardview.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* renamed from: androidx.cardview.widget.b */
/* loaded from: classes.dex */
class CardViewApi21Impl implements CardViewImpl {
    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42131a() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42128a(CardViewDelegate dVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        dVar.mo42135a(new RoundRectDrawable(colorStateList, f));
        View d = dVar.mo42132d();
        d.setClipToOutline(true);
        d.setElevation(f2);
        mo42125b(dVar, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42129a(CardViewDelegate dVar, float f) {
        m42141j(dVar).m42115a(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public void mo42125b(CardViewDelegate dVar, float f) {
        m42141j(dVar).m42114a(f, dVar.mo42138a(), dVar.mo42134b());
        mo42120f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public float mo42130a(CardViewDelegate dVar) {
        return m42141j(dVar).m42116a();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public float mo42126b(CardViewDelegate dVar) {
        return mo42122d(dVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public float mo42124c(CardViewDelegate dVar) {
        return mo42122d(dVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: d */
    public float mo42122d(CardViewDelegate dVar) {
        return m42141j(dVar).m42110b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public void mo42123c(CardViewDelegate dVar, float f) {
        dVar.mo42132d().setElevation(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: e */
    public float mo42121e(CardViewDelegate dVar) {
        return dVar.mo42132d().getElevation();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: f */
    public void mo42120f(CardViewDelegate dVar) {
        if (!dVar.mo42138a()) {
            dVar.mo42136a(0, 0, 0, 0);
            return;
        }
        float a = mo42130a(dVar);
        float d = mo42122d(dVar);
        int ceil = (int) Math.ceil(RoundRectDrawableWithShadow.m42097b(a, d, dVar.mo42134b()));
        int ceil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m42104a(a, d, dVar.mo42134b()));
        dVar.mo42136a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: g */
    public void mo42119g(CardViewDelegate dVar) {
        mo42125b(dVar, mo42130a(dVar));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: h */
    public void mo42118h(CardViewDelegate dVar) {
        mo42125b(dVar, mo42130a(dVar));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo42127a(CardViewDelegate dVar, @Nullable ColorStateList colorStateList) {
        m42141j(dVar).m42113a(colorStateList);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: i */
    public ColorStateList mo42117i(CardViewDelegate dVar) {
        return m42141j(dVar).m42108c();
    }

    /* renamed from: j */
    private RoundRectDrawable m42141j(CardViewDelegate dVar) {
        return (RoundRectDrawable) dVar.mo42133c();
    }
}
