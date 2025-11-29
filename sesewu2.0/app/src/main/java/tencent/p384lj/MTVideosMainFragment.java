package tencent.p384lj;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p768y0.Fragment;

/* renamed from: tencent.lj.m */
/* loaded from: classes.dex */
public final class MTVideosMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C3137o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MTVideosMainFragment(C3137o oVar) {
        super(oVar);
        this.this$0 = oVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return MTVideosFragment.f13452p0.m7143a(this.this$0.f13460i0.get(i).getType_id(), "");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f13460i0.size();
    }
}
