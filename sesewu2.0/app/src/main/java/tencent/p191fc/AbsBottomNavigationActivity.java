package tencent.p191fc;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import java.util.List;
import tencent.p222gc.BottomNavigationTab;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.Fragment;

/* renamed from: tencent.fc.b */
/* loaded from: classes.dex */
public class AbsBottomNavigationActivity extends FragmentStateAdapter {

    /* renamed from: a */
    public final /* synthetic */ List f9190a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsBottomNavigationActivity(AbstractActivityC1949d dVar, ActivityC6903p pVar, List list) {
        super(pVar);
        this.f9190a = list;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return ((BottomNavigationTab) this.f9190a.get(i)).mo94a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.f9190a.size();
    }
}
