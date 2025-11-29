package com.cxw.hv_lusir.p015ui.activity;

import android.os.Bundle;
import androidx.viewpager2.widget.ViewPager2;
import com.cxw.comment.base.activity.BaseActivity;
import com.cxw.hv_lusir.adapter.LuSirVp2ActivityAdapter;
import com.cxw.hv_lusir.databinding.LusirActivitySortDetailBinding;
import com.cxw.hv_lusir.net.LuSirViewModel;
import com.google.android.exoplayer2.util.C1367ep;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C1934un;
import com.google.android.exoplayer2.util.C2048xr;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

/* renamed from: com.cxw.hv_lusir.ui.activity.SortDetailActivity */
/* loaded from: classes4.dex */
public final class SortDetailActivity extends BaseActivity<LuSirViewModel, LusirActivitySortDetailBinding> {
    public final String[] OooO0oO = {"最新", "热门"};
    public final String[] OooO0oo = {"AV", "小视频"};

    /* renamed from: com.cxw.hv_lusir.ui.activity.SortDetailActivity$OooO00o */
    /* loaded from: classes4.dex */
    public static final class OooO00o implements TabLayoutMediator.TabConfigurationStrategy {
        public final /* synthetic */ boolean OooO0O0;

        public OooO00o(boolean z) {
            this.OooO0O0 = z;
        }

        @Override // com.google.android.material.tabs.TabLayoutMediator.TabConfigurationStrategy
        public final void onConfigureTab(TabLayout.Tab tab, int i) {
            C1907tw.OooO0o0(tab, "tab");
            tab.setText(this.OooO0O0 ? SortDetailActivity.this.OooO0oo[i] : SortDetailActivity.this.OooO0oO[i]);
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
        Boolean bool = (Boolean) C2048xr.OooO0O0(getIntent(), "Type", null, 2, null);
        boolean booleanValue = bool != null ? bool.booleanValue() : false;
        LusirActivitySortDetailBinding OooO0Oo = OooO0Oo();
        C1934un oo000o = C1934un.oo000o(this);
        oo000o.Ooooooo(OooO0Oo.OooO0O0);
        oo000o.Oooooo(true);
        oo000o.Oooo00o();
        ViewPager2 viewPager2 = OooO0Oo.OooO0OO;
        C1907tw.OooO0Oo(viewPager2, "vp2");
        String str = (String) C2048xr.OooO0O0(getIntent(), "Tag", null, 2, null);
        if (str == null) {
            str = "";
        }
        viewPager2.setAdapter(new LuSirVp2ActivityAdapter(str, this.OooO0oO.length, booleanValue, this));
        TabLayout tabLayout = OooO0Oo.OooO0O0;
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
        new TabLayoutMediator(OooO0Oo.OooO0O0, OooO0Oo.OooO0OO, new OooO00o(booleanValue)).attach();
    }
}
