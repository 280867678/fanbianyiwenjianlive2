package tencent.p756xj;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;
import tencent.p756xj.PaPa51DSPVideoFragment;

/* compiled from: PaPa51DSPVideoFragment.kt */
/* renamed from: tencent.xj.i */
/* loaded from: classes.dex */
public final class C6795i extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ PaPa51DSPVideoFragment this$0;

    public C6795i(PaPa51DSPVideoFragment hVar) {
        this.this$0 = hVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        PaPa51DSPVideoFragment hVar = this.this$0;
        PaPa51DSPVideoFragment.C6794a aVar = PaPa51DSPVideoFragment.f25484s0;
        hVar.m1230g1(i);
        int i2 = i + 1 + 3;
        PaPa51DSPAdapter gVar = this.this$0.f25487j0;
        if (gVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i2 > gVar.f25474b.size()) {
            PaPa51DSPVideoFragment hVar2 = this.this$0;
            hVar2.m1229h1(hVar2.f25494q0 + 1);
        }
    }
}
