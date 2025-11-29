package com.hex.wanshiwu.v2.main;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.hex.wanshiwu.v2.repository.SPRepo;

/* renamed from: com.hex.wanshiwu.v2.main.NavTabFragmentPagerAdapter */
/* loaded from: classes2.dex */
public class NavTabFragmentPagerAdapter extends FragmentStateAdapter {

    /* renamed from: k */
    public boolean f29222k = SPRepo.m9034S().m9030W();

    public NavTabFragmentPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f29222k ? NavTab.m14479f() : NavTab.m14479f() - 1;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    @NonNull
    /* renamed from: f */
    public Fragment mo9246f(int i) {
        if (this.f29222k || i != 2) {
            return NavTab.m14481a(i).mo14477e();
        }
        return NavTab.m14481a(3).mo14477e();
    }
}
