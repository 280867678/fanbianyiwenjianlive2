package com.cxw.hv_zlt.p027ui.activity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_zlt.databinding.ZltActivityActressDetailBinding;
import com.cxw.hv_zlt.net.ZltViewModel;
import com.cxw.hv_zlt.p027ui.fragment.ActressDetailFragment;
import com.google.android.exoplayer2.util.AbstractC1294cp;
import com.google.android.exoplayer2.util.AbstractC1615ls;
import com.google.android.exoplayer2.util.AbstractC1618lv;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1257bp;
import com.google.android.exoplayer2.util.C1330dp;
import com.google.android.exoplayer2.util.C1687ns;
import com.google.android.exoplayer2.util.C1768q;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_zlt.ui.activity.ActressDetailActivity */
/* loaded from: classes6.dex */
public final class ActressDetailActivity extends BaseActivity<ZltViewModel, ZltActivityActressDetailBinding> {
    public final String[] OooO0oO = {"长视频", "短视频"};
    public final AbstractC1615ls OooO0oo = C1687ns.OooO0O0(new OooO());
    public final AbstractC1615ls OooO = C1687ns.OooO0O0(new OooO0O0());
    public final AbstractC1615ls OooOO0 = C1687ns.OooO0O0(new OooO00o());
    public final AbstractC1615ls OooOO0O = C1687ns.OooO0O0(new OooOO0());

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressDetailActivity$OooO */
    /* loaded from: classes6.dex */
    public static final class OooO extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(ActressDetailActivity.this.getIntent(), "AuthorName", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressDetailActivity$OooO00o */
    /* loaded from: classes6.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO00o() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(ActressDetailActivity.this.getIntent(), "AuthorId", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressDetailActivity$OooO0O0 */
    /* loaded from: classes6.dex */
    public static final class OooO0O0 extends AbstractC1943uw implements AbstractC1618lv<String> {
        public OooO0O0() {
            super(0);
        }

        /* renamed from: OooO0O0 */
        public final String invoke() {
            String str = (String) C2048xr.OooO0O0(ActressDetailActivity.this.getIntent(), "AuthorImg", null, 2, null);
            return str != null ? str : "";
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressDetailActivity$OooO0OO */
    /* loaded from: classes6.dex */
    public static final class OooO0OO extends AbstractC1943uw implements AbstractC2015wv<View, C2122zs> {
        public OooO0OO() {
            super(1);
        }

        public final void OooO0O0(View view) {
            C1907tw.OooO0o0(view, "it");
            ActressDetailActivity.this.finish();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC2015wv
        public /* bridge */ /* synthetic */ C2122zs invoke(View view) {
            OooO0O0(view);
            return C2122zs.OooO00o;
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressDetailActivity$OooO0o */
    /* loaded from: classes6.dex */
    public static final class OooO0o implements TabLayoutMediator.TabConfigurationStrategy {
        public OooO0o() {
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(ActressDetailActivity.this.OooO0oO[i]);
        }
    }

    /* renamed from: com.cxw.hv_zlt.ui.activity.ActressDetailActivity$OooOO0 */
    /* loaded from: classes6.dex */
    public static final class OooOO0 extends AbstractC1943uw implements AbstractC1618lv<Boolean> {
        public OooOO0() {
            super(0);
        }

        public final boolean OooO0O0() {
            Boolean bool = (Boolean) C2048xr.OooO0O0(ActressDetailActivity.this.getIntent(), "ShortVideo", null, 2, null);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1618lv
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(OooO0O0());
        }
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO00o() {
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0o() {
        ZltActivityActressDetailBinding OooO0Oo = OooO0Oo();
        RequestManager with = Glide.with((FragmentActivity) this);
        with.load("Zlt" + OooOOO()).into(OooO0Oo.OooO0o0);
        TextView textView = OooO0Oo.OooO0O0;
        C1907tw.OooO0Oo(textView, "authorName");
        textView.setText(OooOOOO());
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oO() {
        ImageView imageView = OooO0Oo().OooO0OO;
        C1907tw.OooO0Oo(imageView, "binding.back");
        C1768q.OooO0O0(imageView, 0L, new OooO0OO(), 1, null);
    }

    @Override // com.cxw.comment.base.activity.BaseActivity
    public void OooO0oo(Bundle bundle) {
        ZltActivityActressDetailBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0Oo);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        TabLayout tabLayout = OooO0Oo.OooO0o;
        C1907tw.OooO0Oo(tabLayout, "tabLayout");
        Object newInstance = C1330dp.class.newInstance();
        C1907tw.OooO0O0(newInstance, "T::class.java.newInstance()");
        AbstractC1294cp cpVar = (AbstractC1294cp) newInstance;
        cpVar.OooO0OO(tabLayout);
        C1330dp dpVar = (C1330dp) cpVar;
        dpVar.OooO0oO(C1257bp.OooO0O0(36));
        dpVar.OooO(C1257bp.OooO0O0(76));
        dpVar.OooO0O0();
        ViewPager2 viewPager2 = OooO0Oo.OooO0oO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        viewPager2.setAdapter(new FragmentStateAdapter(this) { // from class: com.cxw.hv_zlt.ui.activity.ActressDetailActivity$initView$$inlined$with$lambda$1
            @Override // androidx.viewpager2.adapter.FragmentStateAdapter
            public Fragment createFragment(int i) {
                String OooOOO0;
                ActressDetailFragment.OooO00o oooO00o = ActressDetailFragment.OooOOO;
                OooOOO0 = this.OooOOO0();
                return oooO00o.OooO00o(i, OooOOO0);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public int getItemCount() {
                return this.OooO0oO.length;
            }
        });
        if (OooOOOo()) {
            ViewPager2 viewPager22 = OooO0Oo.OooO0oO;
            C1907tw.OooO0Oo(viewPager22, "vp2");
            viewPager22.setCurrentItem(1);
        }
        new TabLayoutMediator(OooO0Oo.OooO0o, OooO0Oo.OooO0oO, new OooO0o()).attach();
    }

    public final String OooOOO() {
        return (String) this.OooO.getValue();
    }

    public final String OooOOO0() {
        return (String) this.OooOO0.getValue();
    }

    public final String OooOOOO() {
        return (String) this.OooO0oo.getValue();
    }

    public final boolean OooOOOo() {
        return ((Boolean) this.OooOO0O.getValue()).booleanValue();
    }
}
