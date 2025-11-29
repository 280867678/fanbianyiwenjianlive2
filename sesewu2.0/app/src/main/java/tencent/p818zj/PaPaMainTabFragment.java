package tencent.p818zj;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.papa51.api.model.PaPaNav;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zj.l */
/* loaded from: classes.dex */
public final class PaPaMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C7249n this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaPaMainTabFragment(C7249n nVar) {
        super(nVar);
        this.this$0 = nVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        PaPaNav paPaNav = this.this$0.f27536i0.get(i);
        C5964j.m2153e(paPaNav, "papaNav");
        PaPaMainTabContentFragment kVar = new PaPaMainTabContentFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_activity_param_1", paPaNav);
        kVar.m936R0(bundle);
        return kVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f27536i0.size();
    }
}
