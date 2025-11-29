package tencent.p540qk;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;

/* compiled from: ReGouDSPVideoFragment.kt */
/* renamed from: tencent.qk.q */
/* loaded from: classes.dex */
public final class C4677q extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ ReGouDSPVideoFragment this$0;

    public C4677q(ReGouDSPVideoFragment pVar) {
        this.this$0 = pVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        ReGouDSPVideoFragment pVar = this.this$0;
        pVar.f18262t0 = i;
        pVar.m4497g1();
        int i2 = i + 1 + 3;
        ReGouDSPAdapter oVar = this.this$0.f18251i0;
        if (oVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i2 > oVar.f18239c.size()) {
            ReGouDSPVideoFragment pVar2 = this.this$0;
            pVar2.m4496h1(pVar2.f18260r0 + 1);
        }
    }
}
