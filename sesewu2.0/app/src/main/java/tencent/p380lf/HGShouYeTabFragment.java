package tencent.p380lf;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.lf.l */
/* loaded from: classes.dex */
public final class HGShouYeTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C3102n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HGShouYeTabFragment(C3102n nVar) {
        super(nVar);
        this.this$0 = nVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        int id = this.this$0.f13313j0.get(i).getId();
        String name = this.this$0.f13313j0.get(i).getName();
        C5964j.m2153e(name, "category");
        HGShouYeTabContentFragment kVar = new HGShouYeTabContentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", id);
        bundle.putString("key_activity_param_2", name);
        kVar.m936R0(bundle);
        return kVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f13313j0.size();
    }
}
