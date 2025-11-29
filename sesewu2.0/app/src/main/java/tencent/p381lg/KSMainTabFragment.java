package tencent.p381lg;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.p012ks.api.model.response.KSTab;
import java.util.ArrayList;
import tencent.p505pg.KSVideoFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.lg.d */
/* loaded from: classes.dex */
public final class KSMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C3107f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KSMainTabFragment(C3107f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        ArrayList<KSTab> arrayList = this.this$0.f13322j0;
        if (arrayList != null) {
            KSTab kSTab = arrayList.get(i);
            C5964j.m2154d(kSTab, "navInfoData[position]");
            KSTab kSTab2 = kSTab;
            int i2 = this.this$0.f13323k0;
            C5964j.m2153e(kSTab2, "navInfo");
            KSVideoFragment fVar = new KSVideoFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("key_activity_param_1", kSTab2);
            bundle.putInt("key_activity_param_2", i2);
            fVar.m936R0(bundle);
            return fVar;
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        ArrayList<KSTab> arrayList = this.this$0.f13322j0;
        if (arrayList != null) {
            return arrayList.size();
        }
        C5964j.m2147k("navInfoData");
        throw null;
    }
}
