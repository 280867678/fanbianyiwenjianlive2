package tencent.p631ti;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;

/* compiled from: MaoMiDSPVideoFragment.kt */
/* renamed from: tencent.ti.l */
/* loaded from: classes.dex */
public final class C5509l extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ MaoMiDSPVideoFragment this$0;

    public C5509l(MaoMiDSPVideoFragment kVar) {
        this.this$0 = kVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        MaoMiDSPVideoFragment kVar = this.this$0;
        kVar.f20822t0 = i;
        kVar.m3303g1();
        int i2 = i + 1 + 3;
        MaoMiDSPAdapter jVar = this.this$0.f20811i0;
        if (jVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i2 > jVar.f20799c.size()) {
            MaoMiDSPVideoFragment kVar2 = this.this$0;
            kVar2.m3302h1(kVar2.f20820r0 + 1);
        }
    }
}
