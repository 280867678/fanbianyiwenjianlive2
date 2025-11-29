package tencent.p475oh;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p475oh.LSJVideosFragment;
import tencent.p768y0.Fragment;

/* renamed from: tencent.oh.k */
/* loaded from: classes.dex */
public final class LSJVideoMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C4146m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LSJVideoMainTabFragment(C4146m mVar) {
        super(mVar);
        this.this$0 = mVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        LSJVideosFragment.C4147a aVar = LSJVideosFragment.f16443q0;
        C4146m mVar = this.this$0;
        return aVar.m5322a("LSJ_CATEGORY_DETAIL_TYPE", mVar.f16439k0, mVar.f16437i0.get(i).m6699d().intValue());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f16437i0.size();
    }
}
