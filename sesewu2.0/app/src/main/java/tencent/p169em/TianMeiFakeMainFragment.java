package tencent.p169em;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p137dm.TianMeiFenLeiFragment;
import tencent.p232gm.TianMeiShiPinFragment;
import tencent.p294im.TianMeiZhuanTiFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.em.d */
/* loaded from: classes.dex */
public final class TianMeiFakeMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1776f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TianMeiFakeMainFragment(C1776f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String str = this.this$0.f8543i0.get(i);
        if (C5964j.m2157a(str, "%E6%8E%A8%E8%8D%90")) {
            TianMeiShiPinFragment eVar = new TianMeiShiPinFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", "");
            eVar.m936R0(bundle);
            return eVar;
        } else if (C5964j.m2157a(str, "%E7%B2%BE%E9%80%89")) {
            TianMeiZhuanTiFragment fVar = new TianMeiZhuanTiFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putString("LT_VIDEOS_PATH_KEY", "");
            fVar.m936R0(bundle2);
            return fVar;
        } else {
            TianMeiFenLeiFragment fVar2 = new TianMeiFenLeiFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putString("LT_VIDEOS_PATH_KEY", "");
            fVar2.m936R0(bundle3);
            return fVar2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f8543i0.size();
    }
}
