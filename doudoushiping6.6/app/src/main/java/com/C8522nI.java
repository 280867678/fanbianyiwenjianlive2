package com;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;

/* compiled from: ۢۖۖۢۢۢۖۢۖۖۢۢۢۢۢۢۖۖۖۖۢۢۖۢۢۖۖۖۖۢ */
@TargetApi(21)
/* renamed from: com.nI */
/* loaded from: classes6.dex */
public class C8522nI implements AbstractC8521nH {
    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public float mo34075a(AbstractC11194or orVar) {
        return m42199i(orVar).f39119a * 2.0f;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public void mo33534a() {
    }

    @Override // com.AbstractC8521nH
    /* renamed from: b */
    public float mo34071b(AbstractC11194or orVar) {
        return m42199i(orVar).f39119a * 2.0f;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: c */
    public void mo34069c(AbstractC11194or orVar) {
        mo34068c(orVar, m42199i(orVar).f39123e);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: d */
    public float mo34067d(AbstractC11194or orVar) {
        return m42199i(orVar).f39119a;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: e */
    public ColorStateList mo34066e(AbstractC11194or orVar) {
        return m42199i(orVar).f39126h;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: f */
    public float mo34065f(AbstractC11194or orVar) {
        return ((C11220pQ) orVar).f38363b.getElevation();
    }

    @Override // com.AbstractC8521nH
    /* renamed from: g */
    public void mo34064g(AbstractC11194or orVar) {
        mo34068c(orVar, m42199i(orVar).f39123e);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: h */
    public float mo34063h(AbstractC11194or orVar) {
        return m42199i(orVar).f39123e;
    }

    /* renamed from: i */
    public final C11427rG m42199i(AbstractC11194or orVar) {
        return (C11427rG) ((C11220pQ) orVar).f38362a;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public void mo34073a(AbstractC11194or orVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C11427rG rGVar = new C11427rG(colorStateList, f);
        C11220pQ pQVar = (C11220pQ) orVar;
        pQVar.f38362a = rGVar;
        pQVar.f38363b.setBackgroundDrawable(rGVar);
        C11221pR pRVar = pQVar.f38363b;
        pRVar.setClipToOutline(true);
        pRVar.setElevation(f2);
        mo34068c(orVar, f3);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: b */
    public void mo34070b(AbstractC11194or orVar, float f) {
        C11427rG i = m42199i(orVar);
        if (f != i.f39119a) {
            i.f39119a = f;
            i.m33579a((Rect) null);
            i.invalidateSelf();
        }
    }

    @Override // com.AbstractC8521nH
    /* renamed from: c */
    public void mo34068c(AbstractC11194or orVar, float f) {
        C11427rG i = m42199i(orVar);
        C11220pQ pQVar = (C11220pQ) orVar;
        boolean useCompatPadding = pQVar.f38363b.getUseCompatPadding();
        boolean a = pQVar.m34221a();
        if (!(f == i.f39123e && i.f39124f == useCompatPadding && i.f39125g == a)) {
            i.f39123e = f;
            i.f39124f = useCompatPadding;
            i.f39125g = a;
            i.m33579a((Rect) null);
            i.invalidateSelf();
        }
        if (!pQVar.f38363b.getUseCompatPadding()) {
            pQVar.m34220a(0, 0, 0, 0);
            return;
        }
        float f2 = m42199i(orVar).f39123e;
        float f3 = m42199i(orVar).f39119a;
        int ceil = (int) Math.ceil(C11487sN.m33449a(f2, f3, pQVar.m34221a()));
        int ceil2 = (int) Math.ceil(C11487sN.m33447b(f2, f3, pQVar.m34221a()));
        pQVar.m34220a(ceil, ceil2, ceil, ceil2);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public void mo34072a(AbstractC11194or orVar, ColorStateList colorStateList) {
        C11427rG i = m42199i(orVar);
        i.m33581a(colorStateList);
        i.invalidateSelf();
    }

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public void mo34074a(AbstractC11194or orVar, float f) {
        ((C11220pQ) orVar).f38363b.setElevation(f);
    }
}
