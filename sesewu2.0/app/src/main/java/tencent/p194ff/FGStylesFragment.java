package tencent.p194ff;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.fiftygrey.api.model.FGStyle;
import java.util.ArrayList;
import java.util.List;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ff.j */
/* loaded from: classes.dex */
public final class FGStylesFragment extends FragmentStateAdapter {
    public final /* synthetic */ C1991m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FGStylesFragment(C1991m mVar) {
        super(mVar);
        this.this$0 = mVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        List<FGStyle> child = this.this$0.f9277l0.get(i).getChild();
        C5964j.m2153e(child, "styles");
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("key_activity_param_1", new ArrayList<>(child));
        FGStyleContentFragment iVar = new FGStyleContentFragment();
        iVar.m936R0(bundle);
        return iVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f9277l0.size();
    }
}
