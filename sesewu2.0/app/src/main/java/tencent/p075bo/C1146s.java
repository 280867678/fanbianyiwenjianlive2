package tencent.p075bo;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;

/* compiled from: XiaoHuangShuDSPVideoFragment.kt */
/* renamed from: tencent.bo.s */
/* loaded from: classes.dex */
public final class C1146s extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ XiaoHuangShuDSPVideoFragment this$0;

    public C1146s(XiaoHuangShuDSPVideoFragment rVar) {
        this.this$0 = rVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        XiaoHuangShuDSPVideoFragment rVar = this.this$0;
        rVar.f6170t0 = i;
        rVar.m9649g1();
        int i2 = i + 1 + 3;
        XiaoHuangShuDSPAdapter qVar = this.this$0.f6159i0;
        if (qVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i2 > qVar.f6147c.size()) {
            XiaoHuangShuDSPVideoFragment rVar2 = this.this$0;
            rVar2.m9648h1(rVar2.f6168r0 + 1);
        }
    }
}
