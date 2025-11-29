package com.asha.vrlib.p102d.p105c;

import android.content.Context;
import com.asha.vrlib.AbstractC3307c;
import com.asha.vrlib.C3285b;
import com.asha.vrlib.common.MDDirection;
import com.asha.vrlib.p099b.AbstractC3300k;
import com.asha.vrlib.p099b.C3297h;
import com.asha.vrlib.p101c.AbstractC3312a;
import com.asha.vrlib.p101c.C3316e;
import com.asha.vrlib.p101c.C3321h;
import com.asha.vrlib.plugins.AbstractC3430b;
import com.asha.vrlib.plugins.C3437g;

/* renamed from: com.asha.vrlib.d.c.j */
/* loaded from: classes2.dex */
public class C3371j extends AbstractC3355a {

    /* renamed from: a */
    private MDDirection f10032a;

    /* renamed from: b */
    private AbstractC3312a f10033b;

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: b */
    public void mo60769b(Context context) {
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: c */
    public boolean mo60768c(Context context) {
        return true;
    }

    /* renamed from: com.asha.vrlib.d.c.j$a */
    /* loaded from: classes2.dex */
    private static class C3373a extends AbstractC3307c {
        private C3373a() {
        }

        @Override // com.asha.vrlib.AbstractC3307c
        /* renamed from: a */
        public C3285b mo36971a(int i) {
            return C3285b.m61089m().m61080a();
        }
    }

    public C3371j(MDDirection mDDirection) {
        this.f10032a = mDDirection;
    }

    @Override // com.asha.vrlib.p102d.AbstractC3330a
    /* renamed from: a */
    public void mo60772a(Context context) {
        this.f10033b = new C3321h(this.f10032a);
        C3316e.m60897a(context, this.f10033b);
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: b */
    public AbstractC3312a mo60770b() {
        return this.f10033b;
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3359e
    /* renamed from: l_ */
    public AbstractC3300k mo60767l_() {
        return AbstractC3300k.m60967a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.asha.vrlib.p102d.p105c.AbstractC3355a
    /* renamed from: a */
    public AbstractC3307c mo60773a() {
        return new C3373a();
    }

    @Override // com.asha.vrlib.p102d.p105c.AbstractC3355a
    /* renamed from: a */
    public AbstractC3430b mo60771a(C3297h hVar) {
        return new C3437g(hVar);
    }
}
