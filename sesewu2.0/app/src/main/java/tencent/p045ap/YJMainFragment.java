package tencent.p045ap;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p076bp.YJVideoFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ap.g */
/* loaded from: classes.dex */
public final class YJMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C0961i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YJMainFragment(C0961i iVar) {
        super(iVar);
        this.this$0 = iVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String cid = this.this$0.f5631m0.get(i).getCid();
        C0961i iVar = this.this$0;
        int i2 = iVar.f5629k0;
        String name = iVar.f5631m0.get(i).getName();
        C5964j.m2153e(cid, "cid");
        C5964j.m2153e(name, "collectionName");
        YJVideoFragment gVar = new YJVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", cid);
        bundle.putInt("key_activity_param_platform", i2);
        bundle.putString("key_activity_param_3", name);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f5631m0.size();
    }
}
