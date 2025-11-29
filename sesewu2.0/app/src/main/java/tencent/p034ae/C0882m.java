package tencent.p034ae;

import android.os.Bundle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.bale.api.model.BLCategory;
import java.util.ArrayList;
import java.util.List;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* compiled from: BLMainTabFragment.kt */
/* renamed from: tencent.ae.m */
/* loaded from: classes.dex */
public final class C0882m extends FragmentStateAdapter {
    public final /* synthetic */ C0884o this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0882m(C0884o oVar) {
        super(oVar);
        this.this$0 = oVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        int id = this.this$0.f5488i0.get(i).getId();
        String title = this.this$0.f5488i0.get(i).getTitle();
        List<BLCategory> list = this.this$0.f5490k0;
        C5964j.m2153e(title, "title");
        C5964j.m2153e(list, "sortCategories");
        BLMainTabContentFragment kVar = new BLMainTabContentFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", id);
        bundle.putParcelableArrayList("key_activity_param_2", new ArrayList<>(list));
        bundle.putString("key_activity_param_3", title);
        kVar.m936R0(bundle);
        return kVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f5488i0.size();
    }
}
