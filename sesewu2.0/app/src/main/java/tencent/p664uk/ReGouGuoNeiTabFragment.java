package tencent.p664uk;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.ArrayList;
import tencent.p703vs.C5964j;
import tencent.p726wk.ReGouTuiJianFragment;
import tencent.p757xk.ReGouVideoListFragment;
import tencent.p768y0.Fragment;

/* renamed from: tencent.uk.d */
/* loaded from: classes.dex */
public final class ReGouGuoNeiTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C5623f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReGouGuoNeiTabFragment(C5623f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        ArrayList<String> arrayList = this.this$0.f21508j0;
        if (arrayList == null) {
            C5964j.m2147k("navInfoData");
            throw null;
        } else if (C5964j.m2157a(arrayList.get(i), "%E6%8E%A8%E8%8D%90")) {
            return new ReGouTuiJianFragment();
        } else {
            ArrayList<String> arrayList2 = this.this$0.f21508j0;
            if (arrayList2 != null) {
                String str = arrayList2.get(i);
                C5964j.m2154d(str, "navInfoData[position]");
                String str2 = str;
                C5964j.m2153e(str2, "navInfo");
                ReGouVideoListFragment iVar = new ReGouVideoListFragment();
                Bundle bundle = new Bundle();
                bundle.putString("key_activity_param_1", str2);
                iVar.m936R0(bundle);
                return iVar;
            }
            C5964j.m2147k("navInfoData");
            throw null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        ArrayList<String> arrayList = this.this$0.f21508j0;
        if (arrayList != null) {
            return arrayList.size();
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
