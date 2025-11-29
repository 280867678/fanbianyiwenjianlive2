package tencent.p544qo;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p544qo.XiongMaoDSPVideoFragment;
import tencent.p703vs.C5964j;

/* compiled from: XiongMaoDSPVideoFragment.kt */
/* renamed from: tencent.qo.r */
/* loaded from: classes.dex */
public final class C4711r extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ XiongMaoDSPVideoFragment this$0;

    public C4711r(XiongMaoDSPVideoFragment qVar) {
        this.this$0 = qVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        XiongMaoDSPVideoFragment qVar = this.this$0;
        XiongMaoDSPVideoFragment.C4710a aVar = XiongMaoDSPVideoFragment.f18394t0;
        qVar.m4483g1(i);
        int i2 = i + 1 + 3;
        XiongMaoDSPAdapter pVar = this.this$0.f18396i0;
        if (pVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i2 > pVar.f18385c.size()) {
            XiongMaoDSPVideoFragment qVar2 = this.this$0;
            qVar2.m4482h1(qVar2.f18405r0 + 1);
        }
    }
}
