package com.cxw.hv_mmsh.p019ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_mmsh.databinding.MmspActivityLabelBinding;
import com.cxw.hv_mmsh.net.MmSpViewModel;
import com.cxw.hv_mmsh.p019ui.fragment.LabelChildFragment;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_mmsh.ui.activity.LabelActivity */
/* loaded from: classes5.dex */
public final class LabelActivity extends BaseActivity<MmSpViewModel, MmspActivityLabelBinding> {
    public final String[] OooO0oO = {"最新", "最热"};
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO0o());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO00o());

    /* renamed from: com.cxw.hv_mmsh.ui.activity.LabelActivity$OooO */
    /* loaded from: classes5.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(LabelActivity.this.getIntent(), "Type", null, 2, null);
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

    /* renamed from: com.cxw.hv_mmsh.ui.activity.LabelActivity$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<Integer> {
        public OooO00o() {
            super(0);
        }

        public final int OooO0O0() {
            Integer num = (Integer) C2048xr.OooO0O0(LabelActivity.this.getIntent(), "ChoiceId", null, 2, null);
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

    /* renamed from: com.cxw.hv_mmsh.ui.activity.LabelActivity$OooO0O0 */
    /* loaded from: classes5.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0O0() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            LabelActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.LabelActivity$OooO0OO */
    /* loaded from: classes5.dex */
    public static final class OooO0OO implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO0OO() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(LabelActivity.this.OooO0oO[i]);
        }
    }

    /* renamed from: com.cxw.hv_mmsh.ui.activity.LabelActivity$OooO0o */
    /* loaded from: classes5.dex */
    public static final class OooO0o extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(LabelActivity.this.getIntent(), "LabelName", null, 2, null);
            return str != null ? str : "";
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
        C1768q.OooO0O0(imageView, 0L, new OooO0O0(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        MmspActivityLabelBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0OO);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TextView textView = OooO0Oo.OooO0o0;
        C1907tw.OooO0Oo(textView, "title");
        textView.setText(OooOOo());
        ViewPager2 viewPager2 = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_mmsh.ui.activity.LabelActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                int OooOOo0;
                int OooOOOO;
                String OooOOOo;
                LabelChildFragment.OooO00o oooO00o = LabelChildFragment.OooOOOo;
                OooOOo0 = this.OooOOo0();
                OooOOOO = this.OooOOOO();
                OooOOOo = this.OooOOOo();
                return oooO00o.OooO00o(i, OooOOo0, OooOOOO, OooOOOo);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO0oO.length;
            }
        });
        new TabLayoutMediator(OooO0Oo.OooO0Oo, OooO0Oo.OooO0o, new OooO0OO()).attach();
    }

    public final int OooOOOO() {
        return ((Number) this.OooOO0.getValue()).intValue();
    }

    public final String OooOOOo() {
        return (String) this.OooO0oo.getValue();
    }

    public final String OooOOo() {
        int OooOOo0 = OooOOo0();
        return OooOOo0 != 1 ? OooOOo0 != 2 ? OooOOOo() : "新片区" : "金币区";
    }

    public final int OooOOo0() {
        return ((Number) this.OooO.getValue()).intValue();
    }
}
