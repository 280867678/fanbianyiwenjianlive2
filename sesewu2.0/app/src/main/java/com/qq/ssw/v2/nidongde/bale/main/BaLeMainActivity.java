package com.qq.ssw.v2.nidongde.bale.main;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.qq.ssw6.R;
import java.util.LinkedHashMap;
import java.util.List;
import tencent.p034ae.C0884o;
import tencent.p097ce.C1352k;
import tencent.p127dc.C1519c;
import tencent.p191fc.AbstractActivityC1949d;
import tencent.p222gc.BottomNavigationTab;
import tencent.p486os.C4211b;
import tencent.p703vs.C5964j;
import tencent.p750xd.BLApi;
import tencent.p768y0.Fragment;

/* compiled from: BaLeMainActivity.kt */
/* renamed from: com.qq.ssw.v2.nidongde.bale.main.BaLeMainActivity */
/* loaded from: classes.dex */
public final class BaLeMainActivity extends AbstractActivityC1949d {

    /* compiled from: BaLeMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.bale.main.BaLeMainActivity$a */
    /* loaded from: classes.dex */
    public static final class C0476a extends BottomNavigationTab {
        public C0476a() {
            super(R.string.bl_nav_tab_index_title, R.drawable.bl_tab_index_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C0884o();
        }
    }

    /* compiled from: BaLeMainActivity.kt */
    /* renamed from: com.qq.ssw.v2.nidongde.bale.main.BaLeMainActivity$b */
    /* loaded from: classes.dex */
    public static final class C0477b extends BottomNavigationTab {
        public C0477b() {
            super(R.string.bl_nav_tab_tuijian_title, R.drawable.bl_tab_tuijian_selector);
        }

        @Override // tencent.p222gc.BottomNavigationTab
        /* renamed from: a */
        public Fragment mo94a() {
            return new C1352k();
        }
    }

    public BaLeMainActivity() {
        new LinkedHashMap();
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: A */
    public List<BottomNavigationTab> mo8590A(BottomNavigationView bottomNavigationView) {
        C5964j.m2153e(bottomNavigationView, "bnv");
        bottomNavigationView.setBackgroundColor(getResources().getColor(R.color.bl_toolbar));
        bottomNavigationView.setItemTextColor(getResources().getColorStateList(R.color.bl_bottom_tab_text_color_selector));
        bottomNavigationView.setItemBackground(getResources().getDrawable(R.drawable.bl_bottom_navigation_item_bg, null));
        return C4211b.m5270a(new C0476a(), new C0477b());
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: B */
    public void mo8589B() {
        getWindow().setStatusBarColor(getColor(R.color.bl_bg));
    }

    @Override // tencent.p191fc.AbstractActivityC1949d
    /* renamed from: C */
    public void mo8588C() {
        BLApi.C6762a aVar = BLApi.f25411a;
        String str = C1519c.f7532b;
        C5964j.m2154d(str, "API_URL");
        aVar.m1238a(str);
    }
}
