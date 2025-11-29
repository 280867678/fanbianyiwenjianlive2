package tencent.p352ki;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p259hi.ManManLuComicsFragment;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ki.d */
/* loaded from: classes.dex */
public final class ManManLuMainTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2928f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManManLuMainTabFragment(C2928f fVar) {
        super(fVar);
        this.this$0 = fVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        C2928f fVar = this.this$0;
        int i2 = fVar.f12854k0;
        Object obj = fVar.f12853j0.get(i).second;
        C5964j.m2154d(obj, "channels[position].second");
        return ManManLuComicsFragment.m8248p1(i2, "REQUEST_DATA_ACTION_FROM_SHOU_YE", (String) obj);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f12853j0.size();
    }
}
