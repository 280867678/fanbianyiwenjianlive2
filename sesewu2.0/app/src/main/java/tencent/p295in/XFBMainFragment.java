package tencent.p295in;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p357kn.XFBVideoFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.in.d */
/* loaded from: classes.dex */
public final class XFBMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2476f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XFBMainFragment(C2476f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String str = this.this$0.f10948i0.get(i).f20631b;
        int i2 = this.this$0.f10950k0;
        C5964j.m2153e(str, "path");
        XFBVideoFragment gVar = new XFBVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", str);
        bundle.putInt("key_activity_param_platform", i2);
        gVar.m936R0(bundle);
        return gVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f10948i0.size();
    }
}
