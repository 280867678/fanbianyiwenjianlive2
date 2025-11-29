package tencent.p599sh;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p444nh.LSJUtil;
import tencent.p768y0.Fragment;

/* compiled from: LTAVCategoryMainFragment.kt */
/* renamed from: tencent.sh.u */
/* loaded from: classes.dex */
public final class C5328u extends FragmentStateAdapter {
    public final /* synthetic */ LTAVCategoryMainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5328u(LTAVCategoryMainFragment tVar) {
        super(tVar);
        this.this$0 = tVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (LSJUtil.m6737w()) {
            int i2 = this.this$0.f20315k0;
            LTAVActorListFragment sVar = new LTAVActorListFragment();
            Bundle bundle = new Bundle();
            bundle.putInt("key_activity_param_platform", i2);
            bundle.putInt("key_activity_param_1", i + 1);
            sVar.m936R0(bundle);
            return sVar;
        } else if (i == 0) {
            int i3 = this.this$0.f20315k0;
            LTAVActorListFragment sVar2 = new LTAVActorListFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("key_activity_param_platform", i3);
            bundle2.putInt("key_activity_param_1", i);
            sVar2.m936R0(bundle2);
            return sVar2;
        } else {
            int i4 = this.this$0.f20315k0;
            LTCategoryListFragment b0Var = new LTCategoryListFragment();
            Bundle bundle3 = new Bundle();
            bundle3.putInt("key_activity_param_platform", i4);
            b0Var.m936R0(bundle3);
            return b0Var;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f20314j0.size();
    }
}
