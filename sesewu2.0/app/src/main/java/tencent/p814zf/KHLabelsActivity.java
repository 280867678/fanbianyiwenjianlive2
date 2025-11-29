package tencent.p814zf;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.zf.m */
/* loaded from: classes.dex */
public final class KHLabelsActivity extends FragmentStateAdapter {
    public final /* synthetic */ com.qq.ssw.v2.nidongde.p010kh.label.KHLabelsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KHLabelsActivity(com.qq.ssw.v2.nidongde.p010kh.label.KHLabelsActivity kHLabelsActivity) {
        super(kHLabelsActivity);
        this.this$0 = kHLabelsActivity;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        String labelClassifyId = this.this$0.f2783v.get(i).getLabelClassifyId();
        C5964j.m2153e(labelClassifyId, "labelClassifyId");
        Bundle bundle = new Bundle();
        bundle.putString("key_activity_param_1", labelClassifyId);
        KHLabelContentFragment lVar = new KHLabelContentFragment();
        lVar.m936R0(bundle);
        return lVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f2783v.size();
    }
}
