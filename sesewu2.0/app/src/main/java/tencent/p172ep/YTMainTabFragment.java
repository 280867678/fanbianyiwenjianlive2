package tencent.p172ep;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p235gp.YTVideosFragment;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ep.d */
/* loaded from: classes.dex */
public final class YTMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1791f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YTMainTabFragment(C1791f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        int id = this.this$0.f8571j0.get(i).getId();
        YTVideosFragment gVar = new YTVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("LT_VIDEOS_PATH_KEY", id);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f8571j0.size();
    }
}
