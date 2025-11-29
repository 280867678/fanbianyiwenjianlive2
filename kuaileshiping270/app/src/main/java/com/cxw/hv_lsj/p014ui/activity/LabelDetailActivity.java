package com.cxw.hv_lsj.p014ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_lsj.databinding.LsjActivityTagDetailBinding;
import com.cxw.hv_lsj.net.LsjViewModel;
import com.cxw.hv_lsj.p014ui.fragment.TagClassifyFragment;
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

/* renamed from: com.cxw.hv_lsj.ui.activity.LabelDetailActivity */
/* loaded from: classes4.dex */
public final class LabelDetailActivity extends BaseActivity<LsjViewModel, LsjActivityTagDetailBinding> {
    public final String[] OooO0oO = {"最新", "最热"};
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO0O0());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO00o());

    /* renamed from: com.cxw.hv_lsj.ui.activity.LabelDetailActivity$OooO */
    /* loaded from: classes4.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(LabelDetailActivity.this.getIntent(), "LabelName", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.LabelDetailActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO00o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(LabelDetailActivity.this.getIntent(), "ChoiceId", null, 2, null);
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

    /* renamed from: com.cxw.hv_lsj.ui.activity.LabelDetailActivity$OooO0O0 */
    /* loaded from: classes4.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<Boolean> {
        public OooO0O0() {
            super(0);
        }

        public final boolean OooO0O0() {
            Boolean bool = (Boolean) C2048xr.OooO0O0(LabelDetailActivity.this.getIntent(), "HasPost", null, 2, null);
            if (bool != null) {
                return bool.booleanValue();
            }
            return true;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(OooO0O0());
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.LabelDetailActivity$OooO0OO */
    /* loaded from: classes4.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            LabelDetailActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_lsj.ui.activity.LabelDetailActivity$OooO0o */
    /* loaded from: classes4.dex */
    public static final class OooO0o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO0o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(LabelDetailActivity.this.OooO0oO[i]);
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
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        LsjActivityTagDetailBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(textView, "tagName");
        textView.setText(OooOOo0());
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
        ViewPager2 viewPager2 = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_lsj.ui.activity.LabelDetailActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                String OooOOo0;
                boolean OooOOOo;
                int OooOOOO;
                TagClassifyFragment.OooO00o oooO00o = TagClassifyFragment.OooOOo0;
                OooOOo0 = this.OooOOo0();
                OooOOOo = this.OooOOOo();
                OooOOOO = this.OooOOOO();
                return oooO00o.OooO00o(i, OooOOo0, OooOOOo, OooOOOO);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO0oO.length;
            }
        });
        new TabLayoutMediator(OooO0Oo.OooO0Oo, OooO0Oo.OooO0o, new OooO0o()).attach();
    }

    public final int OooOOOO() {
        return ((Number) this.OooOO0.getValue()).intValue();
    }

    public final boolean OooOOOo() {
        return ((Boolean) this.OooO.getValue()).booleanValue();
    }

    public final String OooOOo0() {
        return (String) this.OooO0oo.getValue();
    }
}
