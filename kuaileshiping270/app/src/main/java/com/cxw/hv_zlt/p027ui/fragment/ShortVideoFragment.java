package com.cxw.hv_zlt.p027ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_zlt.databinding.ZltFragmentShortVideoBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1546jt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;

/* renamed from: com.cxw.hv_zlt.ui.fragment.ShortVideoFragment */
/* loaded from: classes6.dex */
public final class ShortVideoFragment extends BaseFragment<ZltViewModel, ZltFragmentShortVideoBinding> {
    public final String[] OooO = {"热榜", "推荐"};
    public final ArrayList<Fragment> OooOO0 = C1546jt.OooO0Oo(new HotRankFragment(), new RecShortVideosFragment());

    /* renamed from: com.cxw.hv_zlt.ui.fragment.ShortVideoFragment$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(ShortVideoFragment.this.OooO[i]);
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        ZltFragmentShortVideoBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO.OooO0O0);
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
        TabLayout tabLayout = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1367ep.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        C1367ep epVar = (C1367ep) newInstance;
        epVar.OooO0O0(tabLayout);
        epVar.OooO00o();
        ViewPager2 viewPager2 = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_zlt.ui.fragment.ShortVideoFragment$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                ArrayList arrayList;
                arrayList = this.OooOO0;
                Object obj = arrayList.get(i);
                C1907tw.OooO0Oo(obj, "mFragments[position]");
                return (Fragment) obj;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO.length;
            }
        });
        new TabLayoutMediator(OooO0oO.OooO0O0, OooO0oO.OooO0OO, new OooO00o()).attach();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }
}
