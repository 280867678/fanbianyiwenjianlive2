package tencent.p446nj;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p768y0.Fragment;

/* renamed from: tencent.nj.o */
/* loaded from: classes.dex */
public final class NingMengHomeFragment extends FragmentStateAdapter {
    public final /* synthetic */ C3501q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NingMengHomeFragment(C3501q qVar) {
        super(qVar);
        this.this$0 = qVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return NingMengVideosListFragment.m6724p1(Integer.parseInt(this.this$0.f14905i0.get(i).f20631b), this.this$0.f14905i0.get(i).f20630a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f14905i0.size();
    }
}
