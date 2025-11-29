package tencent.p355kl;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p448nl.SGVideoFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.kl.f */
/* loaded from: classes.dex */
public final class SGMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2963h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SGMainFragment(C2963h hVar) {
        super(hVar);
        this.this$0 = hVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String str = this.this$0.f12912j0.get(i).f20631b;
        int i2 = this.this$0.f12914l0;
        C5964j.m2153e(str, "sortId");
        SGVideoFragment fVar = new SGVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putInt("key_activity_param_platform", i2);
        fVar.m936R0(bundle);
        return fVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f12912j0.size();
    }
}
