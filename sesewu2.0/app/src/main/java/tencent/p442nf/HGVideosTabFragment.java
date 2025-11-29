package tencent.p442nf;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.nf.k */
/* loaded from: classes.dex */
public final class HGVideosTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C3467m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HGVideosTabFragment(C3467m mVar) {
        super(mVar);
        this.this$0 = mVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        int id = this.this$0.f14852j0.get(i).getId();
        String name = this.this$0.f14852j0.get(i).getName();
        C5964j.m2153e(name, "name");
        HGVideosTabContentFragment jVar = new HGVideosTabContentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", id);
        bundle.putString("key_activity_param_2", name);
        jVar.m936R0(bundle);
        return jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f14852j0.size();
    }
}
