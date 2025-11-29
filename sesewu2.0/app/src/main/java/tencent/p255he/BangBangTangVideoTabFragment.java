package tencent.p255he;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.bangbangtang.api.model.response.BangBangTangTabConfig;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.he.h */
/* loaded from: classes.dex */
public final class BangBangTangVideoTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2272j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BangBangTangVideoTabFragment(C2272j jVar) {
        super(jVar);
        this.this$0 = jVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        BangBangTangTabConfig bangBangTangTabConfig = this.this$0.f10262j0.get(i);
        C5964j.m2153e(bangBangTangTabConfig, "navInfo");
        BangBangTangVideoFragment gVar = new BangBangTangVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_activity_param_1", bangBangTangTabConfig);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f10262j0.size();
    }
}
