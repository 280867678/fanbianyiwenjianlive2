package com.cxw.hv_mhsp.p017ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_mhsp.databinding.MhspActivityColumnActorBinding;
import com.cxw.hv_mhsp.net.MhSpViewModel;
import com.cxw.hv_mhsp.p017ui.fragment.ColumnActorChildFragment;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_mhsp.ui.activity.ColumnActorActivity */
/* loaded from: classes5.dex */
public final class ColumnActorActivity extends BaseActivity<MhSpViewModel, MhspActivityColumnActorBinding> {
    public final String[] OooO0oO = {"A罩杯", "B罩杯", "C罩杯", "D罩杯", "E罩杯", "F罩杯", "G罩杯", "H罩杯", "I罩杯", "J罩杯", "K罩杯"};

    /* renamed from: com.cxw.hv_mhsp.ui.activity.ColumnActorActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ColumnActorActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mhsp.ui.activity.ColumnActorActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO0O0() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(ColumnActorActivity.this.OooO0oO[i]);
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
        ImageView imageView = OooO0Oo().OooO0O0;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO00o(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        MhspActivityColumnActorBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        ViewPager2 viewPager2 = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_mhsp.ui.activity.ColumnActorActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                return ColumnActorChildFragment.OooOOO.OooO00o(i);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO0oO.length;
            }
        });
        TabLayout tabLayout = OooO0Oo.OooO0Oo;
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
        new TabLayoutMediator(OooO0Oo.OooO0Oo, OooO0Oo.OooO0o0, new OooO0O0()).attach();
    }
}
