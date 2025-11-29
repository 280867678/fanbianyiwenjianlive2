package com.asha.vrlib.p102d.p105c;

import android.content.Context;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p101c.C3313b;
import com.asha.vrlib.p101c.C3316e;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3437g;

/* renamed from: com.asha.vrlib.d.c.b */
/* loaded from: classes2.dex */
public class C3356b extends AbstractC3355a {

    /* renamed from: a */
    private AbstractC3312a f9995a;

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: b */
    public void mo60769b(Context context) {
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: c */
    public boolean mo60768c(Context context) {
        return true;
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: b */
    public AbstractC3312a mo60770b() {
        return this.f9995a;
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: l_ */
    public AbstractC3300k mo60767l_() {
        return AbstractC3300k.m60967a();
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: a */
    public void mo60772a(Context context) {
        this.f9995a = new C3313b();
        C3316e.m60897a(context, this.f9995a);
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3355a
    /* renamed from: a */
    public AbstractC3430b mo60771a(C3297h hVar) {
        return new C3437g(hVar);
    }
}
