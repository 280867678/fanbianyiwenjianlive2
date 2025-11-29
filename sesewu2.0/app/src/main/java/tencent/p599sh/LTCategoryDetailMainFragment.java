package tencent.p599sh;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.sh.w */
/* loaded from: classes.dex */
public final class LTCategoryDetailMainFragment extends FragmentStateAdapter {
    public final /* synthetic */ C5331y this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LTCategoryDetailMainFragment(C5331y yVar) {
        super(yVar);
        this.this$0 = yVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (i == 0) {
            C5331y yVar = this.this$0;
            String str = yVar.f20321l0;
            if (str != null) {
                return LTCategoryDetailVideosFragment.m3504p1(str, yVar.f20320k0, "time", yVar.f20323n0);
            }
            C5964j.m2147k("categoryId");
            throw null;
        }
        C5331y yVar2 = this.this$0;
        String str2 = yVar2.f20321l0;
        if (str2 != null) {
            return LTCategoryDetailVideosFragment.m3504p1(str2, yVar2.f20320k0, "views", yVar2.f20323n0);
        }
        C5964j.m2147k("categoryId");
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f20319j0.size();
    }
}
