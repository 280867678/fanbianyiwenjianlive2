package tencent.p257hg;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p257hg.KSDSPVideoFragment;
import tencent.p703vs.C5964j;

/* compiled from: KSDSPVideoFragment.kt */
/* renamed from: tencent.hg.s */
/* loaded from: classes.dex */
public final class C2293s extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ KSDSPVideoFragment this$0;

    public C2293s(KSDSPVideoFragment rVar) {
        this.this$0 = rVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        KSDSPVideoFragment rVar = this.this$0;
        KSDSPVideoFragment.C2292a aVar = KSDSPVideoFragment.f10300t0;
        rVar.m8266g1(i);
        int i2 = i + 1 + 3;
        KSDSPAdapter qVar = this.this$0.f10302i0;
        if (qVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i2 > qVar.f10290c.size()) {
            KSDSPVideoFragment rVar2 = this.this$0;
            rVar2.m8265h1(rVar2.f10311r0 + 1);
        }
    }
}
