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
    public void mo37209a() {
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo37206a(CardViewDelegate dVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        dVar.mo37213a(new RoundRectDrawable(colorStateList, f));
        View d = dVar.mo37210d();
        d.setClipToOutline(true);
        d.setElevation(f2);
        mo37203b(dVar, f3);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo37207a(CardViewDelegate dVar, float f) {
        m37219j(dVar).m37193a(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public void mo37203b(CardViewDelegate dVar, float f) {
        m37219j(dVar).m37192a(f, dVar.mo37216a(), dVar.mo37212b());
        mo37198f(dVar);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public float mo37208a(CardViewDelegate dVar) {
        return m37219j(dVar).m37194a();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: b */
    public float mo37204b(CardViewDelegate dVar) {
        return mo37200d(dVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public float mo37202c(CardViewDelegate dVar) {
        return mo37200d(dVar) * 2.0f;
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: d */
    public float mo37200d(CardViewDelegate dVar) {
        return m37219j(dVar).m37188b();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: c */
    public void mo37201c(CardViewDelegate dVar, float f) {
        dVar.mo37210d().setElevation(f);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: e */
    public float mo37199e(CardViewDelegate dVar) {
        return dVar.mo37210d().getElevation();
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: f */
    public void mo37198f(CardViewDelegate dVar) {
        if (!dVar.mo37216a()) {
            dVar.mo37214a(0, 0, 0, 0);
            return;
        }
        float a = mo37208a(dVar);
        float d = mo37200d(dVar);
        int ceil = (int) Math.ceil(RoundRectDrawableWithShadow.m37175b(a, d, dVar.mo37212b()));
        int ceil2 = (int) Math.ceil(RoundRectDrawableWithShadow.m37182a(a, d, dVar.mo37212b()));
        dVar.mo37214a(ceil, ceil2, ceil, ceil2);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: g */
    public void mo37197g(CardViewDelegate dVar) {
        mo37203b(dVar, mo37208a(dVar));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: h */
    public void mo37196h(CardViewDelegate dVar) {
        mo37203b(dVar, mo37208a(dVar));
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: a */
    public void mo37205a(CardViewDelegate dVar, @Nullable ColorStateList colorStateList) {
        m37219j(dVar).m37191a(colorStateList);
    }

    @Override // androidx.cardview.widget.CardViewImpl
    /* renamed from: i */
    public ColorStateList mo37195i(CardViewDelegate dVar) {
        return m37219j(dVar).m37186c();
    }

    /* renamed from: j */
    private RoundRectDrawable m37219j(CardViewDelegate dVar) {
        return (RoundRectDrawable) dVar.mo37211c();
    }
}
