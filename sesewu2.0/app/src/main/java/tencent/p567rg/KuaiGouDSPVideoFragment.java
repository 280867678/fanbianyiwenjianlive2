package tencent.p567rg;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;

/* renamed from: tencent.rg.h */
/* loaded from: classes.dex */
public final class KuaiGouDSPVideoFragment extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ C5163i this$0;

    public KuaiGouDSPVideoFragment(C5163i iVar) {
        this.this$0 = iVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        C5163i iVar = this.this$0;
        int i2 = C5163i.f19906r0;
        iVar.m3753g1(i);
        int i3 = i + 1 + 3;
        KuaiGouDSPAdapter gVar = this.this$0.f19908i0;
        if (gVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i3 > gVar.f19897b.size()) {
            C5163i iVar2 = this.this$0;
            iVar2.m3752h1(iVar2.f19915p0 + 1);
        }
    }
}
