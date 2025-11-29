package tencent.p286ie;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p317je.CLVideoFragment;
import tencent.p317je.CLVideoWithCategoryFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ie.d */
/* loaded from: classes.dex */
public final class CLMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2417f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CLMainTabFragment(C2417f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (C5964j.m2157a(this.this$0.f10848j0.get(i), "%E7%83%AD%E9%97%A8") || C5964j.m2157a(this.this$0.f10848j0.get(i), "%E6%8E%A8%E8%8D%90")) {
            String str = this.this$0.f10848j0.get(i);
            C5964j.m2154d(str, "navInfoData[position]");
            return CLVideoFragment.m7709p1(str, "");
        }
        String str2 = this.this$0.f10848j0.get(i);
        C5964j.m2154d(str2, "navInfoData[position]");
        String str3 = str2;
        C5964j.m2153e(str3, "navInfo");
        CLVideoWithCategoryFragment tVar = new CLVideoWithCategoryFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str3);
        tVar.m936R0(bundle);
        return tVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f10848j0.size();
    }
}
