package com.cxw.hv_lsj.p014ui.fragment;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_lsj.databinding.LsjFragmentChannelBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1546jt;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;

/* renamed from: com.cxw.hv_lsj.ui.fragment.ChannelFragment */
/* loaded from: classes4.dex */
public final class ChannelFragment extends BaseFragment<LsjViewModel, LsjFragmentChannelBinding> {
    public final ArrayList<Fragment> OooO = C1546jt.OooO0Oo(new TheaterFragment(), new GifFragment());
    public final String[] OooOO0 = {"放映厅", "中字GIF"};

    /* renamed from: com.cxw.hv_lsj.ui.fragment.ChannelFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(ChannelFragment.this.OooOO0[i]);
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        LsjFragmentChannelBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO().OooO0O0);
        o00oO0o.Oooo00o();
        TabLayout tabLayout = OooO0oO.OooO0O0;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1367ep.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        C1367ep epVar = (C1367ep) newInstance;
        epVar.OooO0O0(tabLayout);
        epVar.OooO0oo(false);
        epVar.OooOO0(true);
        epVar.OooO(14.0f);
        epVar.OooOO0O(16.0f);
        epVar.OooO00o();
        ViewPager2 viewPager2 = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        CustomViewExtKt.OooO0o0(viewPager2, this, this.OooO, false, 4, null);
        new TabLayoutMediator(OooO0oO.OooO0O0, OooO0oO.OooO0OO, new OooO00o()).attach();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
    }
}
