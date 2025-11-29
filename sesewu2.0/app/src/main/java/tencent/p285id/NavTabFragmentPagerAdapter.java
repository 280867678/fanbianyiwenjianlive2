package tencent.p285id;

import androidx.viewpager2.adapter.FragmentStateAdapter;
import tencent.p768y0.ActivityC6903p;
import tencent.p768y0.Fragment;

/* renamed from: tencent.id.v */
/* loaded from: classes.dex */
public class NavTabFragmentPagerAdapter extends FragmentStateAdapter {
    public NavTabFragmentPagerAdapter(ActivityC6903p pVar) {
        super(pVar);
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        return ((NavTab) NavTab.f10839d.m9377a(i)).mo8117f();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return NavTab.f10839d.f6799a.size();
    }
}
