package tencent.p389lo;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p420mo.XiongMaoAVRecommendFragment;
import tencent.p482oo.XiongMaoAVVideosFragment;
import tencent.p513po.XiongMaoAVZhuanTiFragment;
import tencent.p768y0.Fragment;

/* renamed from: tencent.lo.i */
/* loaded from: classes.dex */
public final class XiongMaoMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C3181k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XiongMaoMainTabFragment(C3181k kVar) {
        super(kVar);
        this.this$0 = kVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        int ordinal = this.this$0.f13535j0.get(i).f13524a.ordinal();
        if (ordinal == 0) {
            return new XiongMaoAVRecommendFragment();
        }
        if (ordinal == 1) {
            return XiongMaoAVVideosFragment.m5299p1("");
        }
        if (ordinal != 2) {
            return XiongMaoAVVideosFragment.m5299p1(this.this$0.f13535j0.get(i).f13526c);
        }
        return new XiongMaoAVZhuanTiFragment();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f13535j0.size();
    }
}
