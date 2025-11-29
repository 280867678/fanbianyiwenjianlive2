package com.cxw.hv_lusir.p015ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_lusir.databinding.LusirFragmentAvBinding;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoFragment */
/* loaded from: classes4.dex */
public final class SmallVideoFragment extends BaseFragment<LuSirViewModel, LusirFragmentAvBinding> {
    public final String[] OooO = {"最新", "VIP", "国产", "女神"};

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SmallVideoFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(SmallVideoFragment.this.OooO[i]);
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        LusirFragmentAvBinding OooO0oO = OooO0oO();
        ViewPager2 viewPager2 = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_lusir.ui.fragment.SmallVideoFragment$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                return SmallVideoChildFragment.OooOOO.OooO00o(i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO.length;
            }
        });
        TabLayout tabLayout = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1367ep.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        C1367ep epVar = (C1367ep) newInstance;
        epVar.OooO0O0(tabLayout);
        epVar.OooO00o();
        new TabLayoutMediator(OooO0oO.OooO0O0, OooO0oO.OooO0OO, new OooO00o()).attach();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }
}
