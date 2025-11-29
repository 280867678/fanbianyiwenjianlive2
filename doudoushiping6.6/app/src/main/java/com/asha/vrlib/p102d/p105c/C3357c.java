package com.asha.vrlib.p102d.p105c;

import android.content.Context;
import android.graphics.RectF;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p101c.C3314c;
import com.asha.vrlib.p101c.C3316e;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3437g;

/* renamed from: com.asha.vrlib.d.c.c */
/* loaded from: classes2.dex */
public class C3357c extends AbstractC3355a {

    /* renamed from: a */
    AbstractC3312a f9996a;

    /* renamed from: b */
    private float f9997b;

    /* renamed from: c */
    private boolean f9998c;

    /* renamed from: d */
    private RectF f9999d;

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: b */
    public void mo60769b(Context context) {
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: c */
    public boolean mo60768c(Context context) {
        return true;
    }

    public C3357c(RectF rectF, float f, boolean z) {
        this.f9999d = rectF;
        this.f9997b = f;
        this.f9998c = z;
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: a */
    public void mo60772a(Context context) {
        this.f9996a = new C3314c(this.f9999d, this.f9997b, this.f9998c);
        C3316e.m60897a(context, this.f9996a);
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: b */
    public AbstractC3312a mo60770b() {
        return this.f9996a;
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: l_ */
    public AbstractC3300k mo60767l_() {
        return AbstractC3300k.m60967a();
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3355a
    /* renamed from: a */
    public AbstractC3430b mo60771a(C3297h hVar) {
        return new C3437g(hVar);
    }
}
