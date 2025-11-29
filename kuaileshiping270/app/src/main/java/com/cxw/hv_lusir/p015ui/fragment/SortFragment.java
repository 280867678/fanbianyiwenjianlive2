package com.cxw.hv_lusir.p015ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lusir.databinding.LusirFragmentAvBinding;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1546jt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.List;

/* renamed from: com.cxw.hv_lusir.ui.fragment.SortFragment */
/* loaded from: classes4.dex */
public final class SortFragment extends BaseFragment<LuSirViewModel, LusirFragmentAvBinding> {
    public final String[] OooO = {"女优列表", "AV分类", "视频分类"};
    public final List<Fragment> OooOO0 = C1546jt.OooO0oo(new AuthorSortFragment(), new AvSortFragment(), new VideoSortFragment());

    /* renamed from: com.cxw.hv_lusir.ui.fragment.SortFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(SortFragment.this.OooO[i]);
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
        CustomViewExtKt.OooO0o0(viewPager2, this, this.OooOO0, false, 4, null);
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
