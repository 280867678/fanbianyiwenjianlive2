package tencent.p511pm;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p418mm.TomCategoryWrapper;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.pm.l */
/* loaded from: classes.dex */
public final class TomVideosTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C4366n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TomVideosTabFragment(C4366n nVar) {
        super(nVar);
        this.this$0 = nVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        TomCategoryWrapper aVar = this.this$0.f17291j0.get(i);
        C5964j.m2153e(aVar, "data");
        TomVideosFragment kVar = new TomVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_activity_param_1", aVar);
        kVar.m936R0(bundle);
        return kVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f17291j0.size();
    }
}
