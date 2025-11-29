package com.cxw.hv_m91porn;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_m91porn.databinding.M91pornActivityMainBinding;
import com.cxw.hv_m91porn.net.M91pornViewModel;
import com.didi.drouter.annotation.Router;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

@Router(path = "/M91Porn/MainActivity")
/* loaded from: classes7.dex */
public final class MainActivity extends BaseActivity<M91pornViewModel, M91pornActivityMainBinding> {
    public final String[] OooO0oO = {"今日排行", "91原创", "当前最热", "本月最热", "10分钟以上", "20分钟以上", "本月搜藏", "搜藏最多", "最近加精", "高清", "上月最热", "本月讨论"};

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
        M91pornActivityMainBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TabLayout tabLayout = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1367ep.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        C1367ep epVar = (C1367ep) newInstance;
        epVar.OooO0O0(tabLayout);
        epVar.OooO00o();
        ViewPager2 viewPager2 = OooO0Oo.OooO0Oo;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_m91porn.MainActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                return VideosFragment.OooOOO0.OooO00o(i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO0oO.length;
            }
        });
        new TabLayoutMediator(OooO0Oo.OooO0OO, OooO0Oo.OooO0Oo, new OooO00o()).attach();
    }
}
