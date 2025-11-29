package tencent.p097ce;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ce.i */
/* loaded from: classes.dex */
public final class BLTuiJianTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1352k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BLTuiJianTabFragment(C1352k kVar) {
        super(kVar);
        this.this$0 = kVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String c = this.this$0.f6811i0.get(i).m6700c();
        String d = this.this$0.f6811i0.get(i).m6699d();
        C5964j.m2153e(c, "title");
        C5964j.m2153e(d, "path");
        BLTuiJianVideosFragment lVar = new BLTuiJianVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putString("VIDEOS_PATH_KEY", d);
        bundle.putString("VIDEOS_CATEGORY_TITLE_KEY", c);
        lVar.m936R0(bundle);
        return lVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f6811i0.size();
    }
}
