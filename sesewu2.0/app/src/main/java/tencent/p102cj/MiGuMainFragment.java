package tencent.p102cj;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.migu.api.model.MiGuCategory;
import tencent.p198fj.MiGuVideoListFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.cj.d */
/* loaded from: classes.dex */
public final class MiGuMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1385f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiGuMainFragment(C1385f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        MiGuCategory miGuCategory = this.this$0.f6954j0.get(i);
        C5964j.m2153e(miGuCategory, "data");
        MiGuVideoListFragment gVar = new MiGuVideoListFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_activity_param_1", miGuCategory);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f6954j0.size();
    }
}
