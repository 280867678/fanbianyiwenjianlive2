package tencent.p510pl;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;
import tencent.p455ns.Tuples;
import tencent.p572rl.ShanQueVideoFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.pl.d */
/* loaded from: classes.dex */
public final class ShanQueMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C4355f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShanQueMainTabFragment(C4355f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        ArrayList<Tuples<String, String>> arrayList = this.this$0.f17270j0;
        if (arrayList != null) {
            return ShanQueVideoFragment.m3744p1("SHAN_QUE_DATE_FROM_DASHBOARD", arrayList.get(i).m6699d());
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        ArrayList<Tuples<String, String>> arrayList = this.this$0.f17270j0;
        if (arrayList != null) {
            return arrayList.size();
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
