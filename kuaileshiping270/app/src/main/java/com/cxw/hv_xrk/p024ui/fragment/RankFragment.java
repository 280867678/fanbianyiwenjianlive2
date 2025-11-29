package com.cxw.hv_xrk.p024ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.hv_xrk.databinding.XrkFragmentRankBinding;
import com.cxw.hv_xrk.net.XrkViewModel;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_xrk.ui.fragment.RankFragment */
/* loaded from: classes5.dex */
public final class RankFragment extends BaseFragment<XrkViewModel, XrkFragmentRankBinding> {
    public String[] OooO = {"最新", "播放", "点赞"};

    /* renamed from: com.cxw.hv_xrk.ui.fragment.RankFragment$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(RankFragment.this.OooO[i]);
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        XrkFragmentRankBinding OooO0oO = OooO0oO();
        ViewPager2 viewPager2 = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_xrk.ui.fragment.RankFragment$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                return RankChildFragment.OooOOO0.OooO00o(i);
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
