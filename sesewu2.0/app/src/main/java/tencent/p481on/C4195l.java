package tencent.p481on;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;
import tencent.p222gc.BottomNavigationTab;
import tencent.p768y0.Fragment;

/* compiled from: XJHotMainFragment.kt */
/* renamed from: tencent.on.l */
/* loaded from: classes.dex */
public final class C4195l extends FragmentStateAdapter {

    /* renamed from: a */
    public final /* synthetic */ List<BottomNavigationTab> f16520a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C4195l(C4197n nVar, List<? extends BottomNavigationTab> list) {
        super(nVar);
        this.f16520a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return this.f16520a.get(i).mo94a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f16520a.size();
    }
}
