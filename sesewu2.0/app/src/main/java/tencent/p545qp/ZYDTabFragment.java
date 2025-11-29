package tencent.p545qp;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p514pp.ZYDCategoryFragment;
import tencent.p638tp.ZYDVideosFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.qp.d */
/* loaded from: classes.dex */
public final class ZYDTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C4716f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZYDTabFragment(C4716f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (this.this$0.f18413i0.get(i).m6699d().booleanValue()) {
            String c = this.this$0.f18413i0.get(i).m6700c();
            C5964j.m2153e(c, "path");
            ZYDCategoryFragment fVar = new ZYDCategoryFragment();
            Bundle bundle = new Bundle();
            bundle.putString("LT_VIDEOS_PATH_KEY", c);
            fVar.m936R0(bundle);
            return fVar;
        }
        String c2 = this.this$0.f18413i0.get(i).m6700c();
        C5964j.m2153e(c2, "path");
        ZYDVideosFragment jVar = new ZYDVideosFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putString("LT_VIDEOS_PATH_KEY", c2);
        jVar.m936R0(bundle2);
        return jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f18413i0.size();
    }
}
