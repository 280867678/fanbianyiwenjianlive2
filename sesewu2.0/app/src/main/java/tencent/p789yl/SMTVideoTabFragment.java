package tencent.p789yl;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import tencent.p634tl.SMTVideoWithCategoryFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.yl.j */
/* loaded from: classes.dex */
public final class SMTVideoTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C7057l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SMTVideoTabFragment(C7057l lVar) {
        super(lVar);
        this.this$0 = lVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (!C5964j.m2157a(this.this$0.f26603j0.get(i).getType(), "feature") && !C5964j.m2157a(this.this$0.f26603j0.get(i).getType(), "vip")) {
            return SMTVideoFragment.m516p1(this.this$0.f26603j0.get(i), this.this$0.f26604k0);
        }
        KSTab kSTab = this.this$0.f26603j0.get(i);
        C5964j.m2153e(kSTab, "navInfo");
        SMTVideoWithCategoryFragment iVar = new SMTVideoWithCategoryFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_activity_param_1", kSTab);
        iVar.m936R0(bundle);
        return iVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f26603j0.size();
    }
}
