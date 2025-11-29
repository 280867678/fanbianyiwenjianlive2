package com.cxw.hv_khsp.p012ui.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.fragment.BaseFragment;
import com.cxw.comment.ext.util.CustomViewExtKt;
import com.cxw.hv_khsp.databinding.KhspFragmentHomeBinding;
import com.cxw.hv_khsp.net.KhSpViewModel;
import com.cxw.hv_khsp.p012ui.activity.SearchActivity;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1546jt;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1795qs;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.cxw.hv_khsp.ui.fragment.HomeFragment */
/* loaded from: classes4.dex */
public final class HomeFragment extends BaseFragment<KhSpViewModel, KhspFragmentHomeBinding> {
    public final ArrayList<Fragment> OooO = C1546jt.OooO0Oo(new ChoiceFragment(), new DailyPushFragment(), new ColumnFragment());
    public final String[] OooOO0 = {"精选", "日推", "专栏"};

    /* renamed from: com.cxw.hv_khsp.ui.fragment.HomeFragment$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(HomeFragment.this.OooOO0[i]);
        }
    }

    /* renamed from: com.cxw.hv_khsp.ui.fragment.HomeFragment$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            C1795qs[] qsVarArr = new C1795qs[0];
            FragmentActivity activity = HomeFragment.this.getActivity();
            if (activity != null) {
                Intent intent = new Intent(activity, SearchActivity.class);
                C2048xr.OooO0OO(intent, (C1795qs[]) Arrays.copyOf(qsVarArr, 0));
                activity.startActivity(intent);
            }
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooO0Oo() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0O(Bundle bundle) {
        KhspFragmentHomeBinding OooO0oO = OooO0oO();
        C1934un o00oO0o = C1934un.o00oO0o(this);
        o00oO0o.Ooooooo(OooO0oO.OooO0O0);
        o00oO0o.Oooooo(true);
        o00oO0o.Oooo00o();
        TabLayout tabLayout = OooO0oO.OooO0OO;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1367ep.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        C1367ep epVar = (C1367ep) newInstance;
        epVar.OooO0O0(tabLayout);
        epVar.OooO00o();
        ViewPager2 viewPager2 = OooO0oO.OooO0Oo;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        CustomViewExtKt.OooO0o0(viewPager2, this, this.OooO, false, 4, null);
        new TabLayoutMediator(OooO0oO.OooO0OO, OooO0oO.OooO0Oo, new OooO00o()).attach();
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOO0o() {
    }

    @Override // com.cxw.comment.base.fragment.BaseFragment
    public void OooOOO0() {
        LinearLayout linearLayout = OooO0oO().OooO0O0;
        C1907tw.OooO0Oo(linearLayout, "binding.bar");
        C1768q.OooO0O0(linearLayout, 0L, new OooO0O0(), 1, null);
    }
}
