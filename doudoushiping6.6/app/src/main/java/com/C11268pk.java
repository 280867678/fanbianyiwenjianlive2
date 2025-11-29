package com;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;

/* compiled from: ۢۖۖۢۢۖۖۖۢۢۢۢۢۖۖۖۖۢۢۖۢۖۢۖۢۖۖۢۢۢ */
@TargetApi(9)
/* renamed from: com.pk */
/* loaded from: classes6.dex */
public class C11268pk implements AbstractC8521nH {

    /* renamed from: a */
    public final RectF f38558a = new RectF();

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public float mo34075a(AbstractC11194or orVar) {
        C11487sN i = m34062i(orVar);
        float f = i.f39314h;
        float f2 = f / 2.0f;
        return ((i.f39314h + i.f39307a) * 2.0f) + (Math.max(f, f2 + i.f39312f + i.f39307a) * 2.0f);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: b */
    public float mo34071b(AbstractC11194or orVar) {
        C11487sN i = m34062i(orVar);
        float f = i.f39314h;
        float f2 = (f * 1.5f) / 2.0f;
        return (((i.f39314h * 1.5f) + i.f39307a) * 2.0f) + (Math.max(f, f2 + i.f39312f + i.f39307a) * 2.0f);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: c */
    public void mo34069c(AbstractC11194or orVar) {
    }

    @Override // com.AbstractC8521nH
    /* renamed from: c */
    public void mo34068c(AbstractC11194or orVar, float f) {
        C11487sN i = m34062i(orVar);
        i.m33450a(i.f39316j, f);
        m34061j(orVar);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: d */
    public float mo34067d(AbstractC11194or orVar) {
        return m34062i(orVar).f39312f;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: e */
    public ColorStateList mo34066e(AbstractC11194or orVar) {
        return m34062i(orVar).f39317k;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: f */
    public float mo34065f(AbstractC11194or orVar) {
        return m34062i(orVar).f39316j;
    }

    @Override // com.AbstractC8521nH
    /* renamed from: g */
    public void mo34064g(AbstractC11194or orVar) {
        C11487sN i = m34062i(orVar);
        C11220pQ pQVar = (C11220pQ) orVar;
        i.f39321o = pQVar.m34221a();
        i.invalidateSelf();
        m34061j(pQVar);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: h */
    public float mo34063h(AbstractC11194or orVar) {
        return m34062i(orVar).f39314h;
    }

    /* renamed from: i */
    public final C11487sN m34062i(AbstractC11194or orVar) {
        return (C11487sN) ((C11220pQ) orVar).f38362a;
    }

    /* renamed from: j */
    public void m34061j(AbstractC11194or orVar) {
        Rect rect = new Rect();
        m34062i(orVar).getPadding(rect);
        int ceil = (int) Math.ceil(mo34075a(orVar));
        int ceil2 = (int) Math.ceil(mo34071b(orVar));
        C11220pQ pQVar = (C11220pQ) orVar;
        C11221pR pRVar = pQVar.f38363b;
        if (ceil > pRVar.f38367c) {
            C11268pk.super.setMinimumWidth(ceil);
        }
        C11221pR pRVar2 = pQVar.f38363b;
        if (ceil2 > pRVar2.f38368d) {
            C11268pk.super.setMinimumHeight(ceil2);
        }
        ((C11220pQ) orVar).m34220a(rect.left, rect.top, rect.right, rect.bottom);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public void mo34073a(AbstractC11194or orVar, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        C11487sN sNVar = new C11487sN(colorStateList, f, f2, f3);
        C11220pQ pQVar = (C11220pQ) orVar;
        sNVar.f39321o = pQVar.m34221a();
        sNVar.invalidateSelf();
        pQVar.f38362a = sNVar;
        pQVar.f38363b.setBackgroundDrawable(sNVar);
        m34061j(pQVar);
    }

    @Override // com.AbstractC8521nH
    /* renamed from: b */
    public void mo34070b(AbstractC11194or orVar, float f) {
        C11487sN i = m34062i(orVar);
        if (i == null) {
            throw null;
        } else if (f >= 0.0f) {
            float f2 = (int) (f + 0.5f);
            if (i.f39312f != f2) {
                i.f39312f = f2;
                i.f39318l = true;
                i.invalidateSelf();
            }
            m34061j(orVar);
        } else {
            throw new IllegalArgumentException("Invalid radius " + f + ". Must be >= 0");
        }
    }

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public void mo34072a(AbstractC11194or orVar, ColorStateList colorStateList) {
        C11487sN i = m34062i(orVar);
        i.m33448a(colorStateList);
        i.invalidateSelf();
    }

    @Override // com.AbstractC8521nH
    /* renamed from: a */
    public void mo34074a(AbstractC11194or orVar, float f) {
        C11487sN i = m34062i(orVar);
        i.m33450a(f, i.f39314h);
    }
}
