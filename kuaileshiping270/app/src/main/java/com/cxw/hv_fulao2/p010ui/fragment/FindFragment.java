package com.cxw.hv_fulao2.p010ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_fulao2.databinding.Fl2NavVp2LayoutBinding;
import com.cxw.hv_fulao2.net.Fl2ViewModel;
import com.google.android.exoplayer2.util.C1546jt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;

/* renamed from: com.cxw.hv_fulao2.ui.fragment.FindFragment */
/* loaded from: classes4.dex */
public final class FindFragment extends BaseFragment<Fl2ViewModel, Fl2NavVp2LayoutBinding> {
    public final String[] OooO = {"排行榜单", "视频分类", "频道总览"};
    public final ArrayList<Fragment> OooOO0 = C1546jt.OooO0Oo(new RankFragment(), new VideoCategoryFragment(), new AllChannelFragment());

    /* renamed from: com.cxw.hv_fulao2.ui.fragment.FindFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(FindFragment.this.OooO[i]);
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        Fl2NavVp2LayoutBinding OooO0oO = OooO0oO();
        ViewPager2 viewPager2 = OooO0oO.OooO0o;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        CustomViewExtKt.OooO0o0(viewPager2, this, this.OooOO0, false, 4, null);
        new TabLayoutMediator(OooO0oO.OooO0Oo, OooO0oO.OooO0o, new OooO00o()).attach();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }
}
