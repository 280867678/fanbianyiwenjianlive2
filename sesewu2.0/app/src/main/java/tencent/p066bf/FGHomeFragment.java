package tencent.p066bf;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p768y0.Fragment;

/* renamed from: tencent.bf.m */
/* loaded from: classes.dex */
public final class FGHomeFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1083o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FGHomeFragment(C1083o oVar) {
        super(oVar);
        this.this$0 = oVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return FGVideosListFragment.m9666p1(this.this$0.f6050i0.get(i).f20631b, this.this$0.f6050i0.get(i).f20630a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f6050i0.size();
    }
}
