package tencent.p100ch;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;

/* renamed from: tencent.ch.m */
/* loaded from: classes.dex */
public final class LaiLiaoDSPVideoFragment extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ C1378n this$0;

    public LaiLiaoDSPVideoFragment(C1378n nVar) {
        this.this$0 = nVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        C1378n nVar = this.this$0;
        int i2 = C1378n.f6864t0;
        nVar.m9370g1(i);
        int i3 = i + 1 + 3;
        LaiLiaoDSPAdapter lVar = this.this$0.f6866i0;
        if (lVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i3 > lVar.f6855c.size()) {
            C1378n nVar2 = this.this$0;
            nVar2.m9369h1(nVar2.f6875r0 + 1);
        }
    }
}
