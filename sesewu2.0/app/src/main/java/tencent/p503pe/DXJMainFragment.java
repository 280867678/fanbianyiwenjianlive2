package tencent.p503pe;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p565re.DXJVideoFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.pe.g */
/* loaded from: classes.dex */
public final class DXJMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C4319i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DXJMainFragment(C4319i iVar) {
        super(iVar);
        this.this$0 = iVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String valueOf = String.valueOf(this.this$0.f17207m0.get(i).getId());
        C4319i iVar = this.this$0;
        int i2 = iVar.f17205k0;
        String title = iVar.f17207m0.get(i).getTitle();
        C5964j.m2153e(valueOf, "cid");
        C5964j.m2153e(title, "collectionName");
        DXJVideoFragment gVar = new DXJVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", valueOf);
        bundle.putInt("key_activity_param_platform", i2);
        bundle.putString("key_activity_param_3", title);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f17207m0.size();
    }
}
