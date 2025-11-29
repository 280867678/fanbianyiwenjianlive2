package tencent.p042am;

import androidx.viewpager2.widget.ViewPager2;
import tencent.p703vs.C5964j;

/* renamed from: tencent.am.h */
/* loaded from: classes.dex */
public final class TianMeiFakeDSPVideoFragment extends ViewPager2.OnPageChangeCallback {
    public final /* synthetic */ C0937i this$0;

    public TianMeiFakeDSPVideoFragment(C0937i iVar) {
        this.this$0 = iVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageSelected(int i) {
        C0937i iVar = this.this$0;
        int i2 = C0937i.f5581r0;
        iVar.m9862g1(i);
        int i3 = i + 1 + 3;
        TianMeiFakeDSPAdapter gVar = this.this$0.f5583i0;
        if (gVar == null) {
            C5964j.m2147k("dspAdapter");
            throw null;
        } else if (i3 > gVar.f5572b.size()) {
            C0937i iVar2 = this.this$0;
            iVar2.m9861h1(iVar2.f5590p0 + 1);
        }
    }
}
