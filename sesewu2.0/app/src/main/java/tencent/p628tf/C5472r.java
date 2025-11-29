package tencent.p628tf;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;
import tencent.p222gc.BottomNavigationTab;
import tencent.p768y0.Fragment;

/* compiled from: HXTuiJianMainFragment.kt */
/* renamed from: tencent.tf.r */
/* loaded from: classes.dex */
public final class C5472r extends FragmentStateAdapter {

    /* renamed from: a */
    public final /* synthetic */ List<BottomNavigationTab> f20657a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5472r(C5474t tVar, List<? extends BottomNavigationTab> list) {
        super(tVar);
        this.f20657a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return this.f20657a.get(i).mo94a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f20657a.size();
    }
}
