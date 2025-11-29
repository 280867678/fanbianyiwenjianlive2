package com.asha.vrlib.p102d.p105c;

import com.asha.vrlib.common.MDDirection;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3435f;

/* renamed from: com.asha.vrlib.d.c.f */
/* loaded from: classes2.dex */
public class C3360f extends C3370i {

    /* renamed from: a */
    private float f10000a;

    /* renamed from: b */
    private MDDirection f10001b;

    public C3360f(float f, MDDirection mDDirection) {
        this.f10000a = f;
        this.f10001b = mDDirection;
    }

    @Override // com.asha.vrlib.p102d.p105c.C3370i, com.asha.vrlib.p102d.p105c.AbstractC3355a
    /* renamed from: a */
    public AbstractC3430b mo60771a(C3297h hVar) {
        return new C3435f(hVar, this.f10000a, this.f10001b);
    }
}
