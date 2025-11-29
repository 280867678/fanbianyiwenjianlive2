package tencent.p786yi;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;
import tencent.p817zi.MieHuoGuanVideoFragment;

/* renamed from: tencent.yi.g */
/* loaded from: classes.dex */
public final class MieHuoGuanMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C7023i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MieHuoGuanMainFragment(C7023i iVar) {
        super(iVar);
        this.this$0 = iVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String str = this.this$0.f26549j0.get(i).f20631b;
        int i2 = this.this$0.f26551l0;
        C5964j.m2153e(str, "params");
        MieHuoGuanVideoFragment gVar = new MieHuoGuanVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putInt("key_activity_param_platform", i2);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f26549j0.size();
    }
}
