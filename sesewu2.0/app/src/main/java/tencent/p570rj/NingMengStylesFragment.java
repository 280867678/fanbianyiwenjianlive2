package tencent.p570rj;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.ningmeng.api.model.response.NingMengLabel;
import java.util.ArrayList;
import java.util.List;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.rj.j */
/* loaded from: classes.dex */
public final class NingMengStylesFragment extends FragmentStateAdapter {
    public final /* synthetic */ C5187m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NingMengStylesFragment(C5187m mVar) {
        super(mVar);
        this.this$0 = mVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        List<NingMengLabel> vlList = this.this$0.f19969l0.get(i).getVlList();
        C5964j.m2153e(vlList, "styles");
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_activity_param_1", new ArrayList<>(vlList));
        NingMengStyleContentFragment iVar = new NingMengStyleContentFragment();
        iVar.m936R0(bundle);
        return iVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f19969l0.size();
    }
}
