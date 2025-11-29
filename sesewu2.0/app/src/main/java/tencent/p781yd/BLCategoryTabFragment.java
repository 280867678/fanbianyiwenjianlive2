package tencent.p781yd;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.yd.g */
/* loaded from: classes.dex */
public final class BLCategoryTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C6991i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BLCategoryTabFragment(C6991i iVar) {
        super(iVar);
        this.this$0 = iVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        C6991i iVar = this.this$0;
        String str = iVar.f26472j0;
        String valueOf = String.valueOf(iVar.f26471i0.get(i).getId());
        C5964j.m2153e(str, "tagId");
        C5964j.m2153e(valueOf, "sortId");
        BLCategoryVideosFragment jVar = new BLCategoryVideosFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putString("key_activity_param_2", valueOf);
        jVar.m936R0(bundle);
        return jVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f26471i0.size();
    }
}
