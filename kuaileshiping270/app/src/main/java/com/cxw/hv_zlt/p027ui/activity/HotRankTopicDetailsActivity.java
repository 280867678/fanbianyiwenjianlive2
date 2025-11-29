package com.cxw.hv_zlt.p027ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_zlt.databinding.ZltActivityHotRankTopicDetailsBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.cxw.hv_zlt.p027ui.activity.HotRankTopicDetailChildFragment;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailsActivity */
/* loaded from: classes6.dex */
public final class HotRankTopicDetailsActivity extends BaseActivity<ZltViewModel, ZltActivityHotRankTopicDetailsBinding> {
    public final AbstractC1615ls OooO0oO = C1687ns.OooO0O0(new OooO0OO());
    public final String[] OooO0oo = {"最新", "最热"};

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailsActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO00o() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            HotRankTopicDetailsActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailsActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO0O0() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(HotRankTopicDetailsActivity.this.OooO0oo[i]);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailsActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO0OO() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(HotRankTopicDetailsActivity.this.getIntent(), "TopicId", null, 2, null);
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(OooO0O0());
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
        ZltActivityHotRankTopicDetailsBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText((CharSequence) C2048xr.OooO0O0(getIntent(), "Title", null, 2, null));
        TabLayout tabLayout = OooO0Oo.OooO0o0;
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
        ViewPager2 viewPager2 = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_zlt.ui.activity.HotRankTopicDetailsActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                int OooOOO0;
                HotRankTopicDetailChildFragment.OooO00o oooO00o = HotRankTopicDetailChildFragment.OooOOO;
                OooOOO0 = this.OooOOO0();
                return oooO00o.OooO00o(i, OooOOO0);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO0oo.length;
            }
        });
        new TabLayoutMediator(OooO0Oo.OooO0o0, OooO0Oo.OooO0oO, new OooO0O0()).attach();
    }

    public final int OooOOO0() {
        return ((Number) this.OooO0oO.getValue()).intValue();
    }
}
