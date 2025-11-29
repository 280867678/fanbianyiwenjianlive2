package com.cxw.hv_yxfm.p026ui;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_yxfm.databinding.YxfmActivityMainBinding;
import com.cxw.hv_yxfm.net.YxFmViewModel;
import com.cxw.hv_yxfm.p026ui.fragment.YxFmBaseListFragment;
import com.cxw.hv_yxfm.p026ui.fragment.YxFmRankListFragment;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

@Router(path = "/yxFm/MainActivity")
/* renamed from: com.cxw.hv_yxfm.ui.MainActivity */
/* loaded from: classes7.dex */
public final class MainActivity extends BaseActivity<YxFmViewModel, YxfmActivityMainBinding> {
    public final String[] OooO0oO = {"排行", "长篇", "短篇", "骚麦", "其他"};

    /* renamed from: com.cxw.hv_yxfm.ui.MainActivity$OooO00o */
    /* loaded from: classes7.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO00o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(MainActivity.this.OooO0oO[i]);
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        YxfmActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Oooooo(true);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooo00o();
        TabLayout tabLayout = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1367ep.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        C1367ep epVar = (C1367ep) newInstance;
        epVar.OooO0O0(tabLayout);
        epVar.OooO0oo(false);
        epVar.OooOO0(true);
        epVar.OooO(18.0f);
        epVar.OooOO0O(20.0f);
        epVar.OooO00o();
        ViewPager2 viewPager2 = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_yxfm.ui.MainActivity$initView$$inlined$apply$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                if (i == 0) {
                    return YxFmRankListFragment.OooOO0.OooO00o();
                }
                return YxFmBaseListFragment.OooOOOO.OooO00o(i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO0oO.length;
            }
        });
        new TabLayoutMediator(OooO0Oo.OooO0O0, OooO0Oo.OooO0OO, new OooO00o()).attach();
    }
}
