package tencent.p725wj;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p583s1.outline;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.wj.h */
/* loaded from: classes.dex */
public final class PaPaCategoryTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C6224j this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaPaCategoryTabFragment(C6224j jVar) {
        super(jVar);
        this.this$0 = jVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String pa_id = this.this$0.f23776i0.get(i).getPa_id();
        C6224j jVar = this.this$0;
        String str = jVar.f23778k0;
        String pa_name = jVar.f23776i0.get(i).getPa_name();
        C5964j.m2153e(pa_id, "pa_id");
        C5964j.m2153e(str, "vc_id");
        C5964j.m2153e(pa_name, "collectionName");
        PaPaCategoryVideosFragment kVar = new PaPaCategoryVideosFragment();
        Bundle f = outline.m3629f("key_activity_param_1", pa_id, "key_activity_param_2", str);
        f.putString("key_activity_param_3", pa_name);
        kVar.m936R0(f);
        return kVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f23776i0.size();
    }
}
