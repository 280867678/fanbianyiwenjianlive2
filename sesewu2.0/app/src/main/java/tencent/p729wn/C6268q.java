package tencent.p729wn;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;
import tencent.p729wn.XiangYaoDSPVideoFragment;

/* compiled from: XiangYaoDSPVideoFragment.kt */
/* renamed from: tencent.wn.q */
/* loaded from: classes.dex */
public final class C6268q extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ XiangYaoDSPVideoFragment this$0;

    public C6268q(XiangYaoDSPVideoFragment pVar) {
        this.this$0 = pVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        XiangYaoDSPVideoFragment pVar = this.this$0;
        XiangYaoDSPVideoFragment.C6267a aVar = XiangYaoDSPVideoFragment.f23861t0;
        pVar.m1759g1(i);
        int i2 = i + 1 + 3;
        XiangYaoDSPAdapter oVar = this.this$0.f23863i0;
        if (oVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i2 > oVar.f23851c.size()) {
            XiangYaoDSPVideoFragment pVar2 = this.this$0;
            pVar2.m1758h1(pVar2.f23872r0 + 1);
        }
    }
}
